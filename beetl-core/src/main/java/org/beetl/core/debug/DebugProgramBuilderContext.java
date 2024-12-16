package org.beetl.core.debug;

import org.beetl.core.ProgramBuilderContext;
import org.beetl.core.statement.ASTNode;
import org.beetl.core.statement.IVarIndex;
import org.beetl.core.statement.Statement;

import java.util.*;

public class DebugProgramBuilderContext extends ProgramBuilderContext {
	/**
	 * key为变量位置，value为Map，是所在block语句中的名称。因此，确定一个block，就可以知道
	 */
	public Map<Integer,Map<Statement,String>> debugInfo = new HashMap<>();
	public Map<Statement,Integer> blockRange = new HashMap<>();
	public Map<Statement,BlockEnvContext> blockStatementMap = new HashMap<>();

	public void anzlyszeGlobal() {
		int index = 0;
		for (Map.Entry<String, VarDescrption> entry : globalVar.entrySet()) {
			globalIndexMap.put(entry.getKey(), index);

			VarDescrption vd = entry.getValue();
			for (ASTNode node : vd.where) {
				((IVarIndex) node).setVarIndex(index);
			}
			Map<Statement,String> globalMap = new HashMap<>();
			globalMap.put(null,entry.getKey());

			debugInfo.put(index,globalMap);
			index++;
		}
		blockRange.put(null,index);
		blockStatementMap.put(null,root);
	}

	protected void anzlysze(BlockEnvContext block, int nextIndex, boolean isRoot) {

		for (Map.Entry<String, VarDescrption> entry : block.getVars().entrySet()) {
			VarDescrption vd = entry.getValue();
			for (ASTNode node : vd.where) {

				((IVarIndex) node).setVarIndex(nextIndex);
				Map<Statement, String> map = debugInfo.computeIfAbsent(nextIndex, index -> {
					Map<Statement, String> map1 = new HashMap<>();
					return map1;
				});
				map.put(block.getBlockRef(),vd.getVarName());

				if (isRoot) {
					this.rootIndexMap.put(vd.getVarName(), nextIndex);
				}
			}
			nextIndex++;
			blockRange.put(block.getBlockRef(),nextIndex);

		}
		blockStatementMap.put(block.getBlockRef(),block);
		varIndexSize = Math.max(varIndexSize, nextIndex);

		for (BlockEnvContext subBlock : block.getBlockList()) {
			anzlysze(subBlock, nextIndex, false);
			int inc = subBlock.getVars().size();
			varIndexSize = Math.max(varIndexSize, nextIndex + inc);
		}

	}
}
