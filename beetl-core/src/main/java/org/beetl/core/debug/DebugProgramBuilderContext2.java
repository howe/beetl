package org.beetl.core.debug;

import org.antlr.v4.runtime.ParserRuleContext;
import org.beetl.core.ProgramBuilderContext;
import org.beetl.core.statement.ASTNode;
import org.beetl.core.statement.Statement;

import java.util.function.Function;
import java.util.function.ToIntFunction;

public class DebugProgramBuilderContext2 extends ProgramBuilderContext {


	public DebugProgramBuilderContext2(){

	}

	protected void varIndexPoint(BlockEnvContext blockEnvContext,VarDescrption vd,int index){
		int declareLine = vd.where.stream().mapToInt(new ToIntFunction<ASTNode>() {
			@Override
			public int applyAsInt(ASTNode value) {
				return value.token.line;
			}
		}).min().getAsInt();

	}
	public BlockEnvContext newBlockEnvContext(){
		return new BlockEnvContext();
	}


	public void enterBlock(ParserRuleContext ruleContext) {
		super.enterBlock(ruleContext);
		int startLine = ruleContext.getStart().getLine();
		int endLine = ruleContext.getStop().getLine();

	}

	public void exitBlock(Statement statement) {
		super.exitBlock(statement);
	}
}
