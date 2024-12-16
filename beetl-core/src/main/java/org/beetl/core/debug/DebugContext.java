package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.GroupTemplate;
import org.beetl.core.statement.BlockStatement;
import org.beetl.core.statement.Statement;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

public class DebugContext extends Context {
	DebugLock debugLock = new DebugLock();

	Map<Integer, Map<Statement,String>> debugInfo = new HashMap<>();
	Map<Statement,Integer> blockRange = new HashMap<>();
	Map<Statement,BlockEnvContext> blockStatementMap = new HashMap<>();

	Stack<Statement> blockRunningStack= new Stack<>();


	public void clearVars(Statement statement){
		Integer start = getBlockRange().get(statement);
		if(start==null){
			throw new IllegalStateException(statement.token.toString());
		}
		for(int i=start;i<vars.length;i++){
			vars[i] = NOT_EXIST_OBJECT;
		}
	}

	public Map<String,Object> currentVars(){
		Map<String,Object> map = new TreeMap<>();

		Statement currentStatement  = currentBlock();
		if(currentStatement==null){
			//最外层
			map.putAll(globalVar);
			for(int i=tempVarStartIndex;i<blockRange.get(null);i++){
				Map<Statement,String> index2VarMap = debugInfo.get(tempVarStartIndex);
				String name = index2VarMap.get(null);
				Object value = vars[i];
				map.put(name,value);
			}
			return map;
		}


		for(int i=0;i<vars.length;i++){
			if(vars[i]==NOT_EXIST_OBJECT){
				break;
			}
		}
		throw new UnsupportedOperationException();
	}

	protected DebugContext(GroupTemplate gt,DebugProgramMetaData debugProgramMetaData) {
		super(gt);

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
}
