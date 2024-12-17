package org.beetl.core.debug.node;


import org.beetl.core.Context;
import org.beetl.core.debug.DebugContext;
import org.beetl.core.statement.*;

public   class DebugGeneralForStatement extends ForStatement  {
	public  ForStatement oldStatement  = null;

	public DebugGeneralForStatement(VarDefineNode idNode, Expression exp, boolean hasSafe, Statement forPart,
			Statement elseforPart, GrammarToken token) {
		super(idNode, exp, hasSafe, forPart, elseforPart, token);
	}
	@Override
	public  void execute(Context ctx) {
		DebugContext debugContext = (DebugContext)ctx;
		debugContext.clearVars(oldStatement);
		debugContext.pushBlock(oldStatement);
		try{
			super.execute(ctx);
		}finally {
			debugContext.popBlock();
		}


	}
}