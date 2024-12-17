package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.GroupTemplate;
import org.beetl.core.cache.ContextBuffer;
import org.beetl.core.statement.BlockStatement;
import org.beetl.core.statement.Statement;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

public class DebugContext extends Context {
	DebugLock debugLock = new DebugLock(this);

	Map<Integer, Map<Statement,String>> debugInfo = new HashMap<>();
	Map<Statement,Integer> blockRange = new HashMap<>();
	Map<Statement,BlockEnvContext> blockStatementMap = new HashMap<>();

	Stack<Statement> blockRunningStack= new Stack<>();

	private DebugLockListener debugLockListener = null;

	public void clearVars(Statement statement){
		Integer start = getBlockRange().get(statement);
		if(start==null){
			throw new IllegalStateException(statement.token.toString());
		}
		//脚本运行时候，无需清理，类似内存被回收，但内容不需要清理，但debug为了方便的了解那些变量被赋值了，
		//每次进入block，都先清理一次
		for(int i=start;i<vars.length;i++){
			vars[i] = NOT_EXIST_OBJECT;
		}
	}

	public Map<String,Object> currentVars(){
		Map<String,Object> map = new TreeMap<>();
		Statement currentStatement  = currentBlock();
		for(int i=0;i<vars.length-1;i++){ //最后一个是return预留
			if(vars[i]==NOT_EXIST_OBJECT){
				break;
			}
			fillVarName(currentStatement,i,map);
		}
		return map;
	}

	protected void fillVarName(Statement currentBlock,int index,Map map){
		Object value = vars[index];
		Map<Statement,String> possibleNameMapByScope = debugInfo.get(index);
		String name = null;
		Statement statement = currentBlock;
		if(possibleNameMapByScope.size()==1){
			name =  possibleNameMapByScope.values().stream().findFirst().get();

		}else{
			do{
				name=possibleNameMapByScope.get(statement);
				if(name!=null){
					break;
				}
				BlockEnvContext blockEnvContext = blockStatementMap.get(statement);
				if(blockEnvContext.getParent()==null){
					break;
				}
				//寻找上一级
				blockEnvContext = blockEnvContext.getParent();
				if(blockEnvContext==null){
					//最外层
					statement = null;
				}else{
					statement = blockEnvContext.getBlockRef();
				}

			}while(true);
		}



		if(name==null){
			//不可能发生
			throw new IllegalStateException("未能找到变量名称 "+index+" block:"+currentBlock.token.line);
		}
		map.put(name,value);

	}



	protected DebugContext(GroupTemplate gt,DebugProgramMetaData debugProgramMetaData) {
		super(gt);

		debugInfo = debugProgramMetaData.debugInfo;
		blockRange = debugProgramMetaData.blockRange;
		blockStatementMap = debugProgramMetaData.blockStatementMap;
	}

	protected DebugContext(GroupTemplate gt, DebugProgramMetaData debugProgramMetaData, ContextBuffer buffer) {
		super(gt,buffer);

		debugInfo = debugProgramMetaData.debugInfo;
		blockRange = debugProgramMetaData.blockRange;
		blockStatementMap = debugProgramMetaData.blockStatementMap;
	}

	public DebugLock getDebugLock() {
		return debugLock;
	}

	public void setDebugLock(DebugLock debugLock) {
		this.debugLock = debugLock;
	}

	public void pushBlock(Statement blockStatement){
		blockRunningStack.push(blockStatement);
	}
	public Statement popBlock(){
		return blockRunningStack.pop();
	}

	public Statement currentBlock(){
		if(blockRunningStack.isEmpty()){
			return null;
		}
		return blockRunningStack.peek();
	}

	public Map<Integer, Map<Statement, String>> getDebugInfo() {
		return debugInfo;
	}

	public void setDebugInfo(Map<Integer, Map<Statement, String>> debugInfo) {
		this.debugInfo = debugInfo;
	}

	public Map<Statement, Integer> getBlockRange() {
		return blockRange;
	}

	public void setBlockRange(Map<Statement, Integer> blockRange) {
		this.blockRange = blockRange;
	}

	public Map<Statement, BlockEnvContext> getBlockStatementMap() {
		return blockStatementMap;
	}

	public void setBlockStatementMap(Map<Statement, BlockEnvContext> blockStatementMap) {
		this.blockStatementMap = blockStatementMap;
	}

	public DebugLockListener getDebugLockListener() {
		return debugLockListener;
	}

	public void setDebugLockListener(DebugLockListener debugLockListener) {
		this.debugLockListener = debugLockListener;
	}
}
