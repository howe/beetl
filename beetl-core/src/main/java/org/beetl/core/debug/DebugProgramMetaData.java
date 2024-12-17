package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.statement.ProgramMetaData;
import org.beetl.core.statement.Statement;

import java.util.HashMap;
import java.util.Map;

public class DebugProgramMetaData extends ProgramMetaData {
	public Map<Integer, Map<Statement,String>> debugInfo = new HashMap<>();
	public Map<Statement,Integer> blockRange = new HashMap<>();
	public Map<Statement,BlockEnvContext> blockStatementMap = new HashMap<>();


	@Override
	public void initContext(Context ctx) {
		super.initContext(ctx);
		for(int i=tempVarStartIndex;i<ctx.vars.length;i++){
			//显示填充，debug 不跟踪执行过程，根据这个值来判断某个变量是否赋值
			//参考DebugContext.clearVars()
			ctx.vars[i] = Context.NOT_EXIST_OBJECT;
		}

	}
}
