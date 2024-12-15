package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.GroupTemplate;
import org.beetl.core.engine.DefaultTemplateEngine;
import org.beetl.core.engine.GrammarCreator;
import org.beetl.core.engine.OnlineTemplateEngine;
import org.beetl.core.statement.*;

public class DebugOnlineTemplateEngine extends DefaultTemplateEngine {
	@Override
	protected GrammarCreator getGrammarCreator(GroupTemplate groupTemplate) {
		GrammarCreator result = new DebugGrammarCreator();
		super.setStrictDisableGrammars(result, groupTemplate);
		return result;
	}
	/**
	 * 线上引擎的语法创建者，通过重写 {@code for} 和 {@code while} 语句块来限制循环次数等
	 */
	private static class DebugGrammarCreator extends GrammarCreator {
		ProgramDebugBuilderContext programDebugBuilderContext;
		public DebugGrammarCreator(ProgramDebugBuilderContext programDebugBuilderContext){
			this.programDebugBuilderContext = programDebugBuilderContext;
		}

		@Override
		public ForStatement createForIn(VarDefineNode forVar, Expression exp, boolean hasSafe, Statement forPart,
				Statement elseForPart) {
			ForStatement forStatement = super.createForIn(forVar,exp,hasSafe,forPart,elseForPart);
			DebugGeneralForStatement debugGeneralForStatement = new  DebugGeneralForStatement((VarDefineNode)forStatement.idNode,forStatement.exp,forStatement.hasSafe,forStatement.forPart,forStatement.elseforPart,forStatement.token);
			debugGeneralForStatement.oldStatement = forStatement;
			debugGeneralForStatement.programDebugBuilderContext = programDebugBuilderContext;
			return debugGeneralForStatement;
		}


	}
	private  static class DebugGeneralForStatement extends ForStatement{
		protected  ForStatement oldStatement  = null;
		protected  ProgramDebugBuilderContext programDebugBuilderContext;
		public DebugGeneralForStatement(VarDefineNode idNode, Expression exp, boolean hasSafe, Statement forPart,
				Statement elseforPart, GrammarToken token) {
			super(idNode, exp, hasSafe, forPart, elseforPart, token);
		}
		@Override
		public  void execute(Context ctx) {
			Integer start = programDebugBuilderContext.blockRange.get(oldStatement);
			if(start==null){
				throw new IllegalStateException(oldStatement.token.toString());
			}
			for(int i=start;i<ctx.vars.length;i++){
				ctx.vars[i] = ctx.NOT_EXIST_OBJECT;
			}
			super.execute(ctx);
		}
	}
}
