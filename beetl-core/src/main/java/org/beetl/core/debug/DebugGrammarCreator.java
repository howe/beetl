package org.beetl.core.debug;

import org.beetl.core.debug.node.DebugBlockStatement;
import org.beetl.core.debug.node.DebugGeneralForStatement;
import org.beetl.core.engine.GrammarCreator;
import org.beetl.core.statement.*;

/**
 * 线上引擎的语法创建者，通过重写 {@code for} 和 {@code while} 语句块来限制循环次数等
 */
class DebugGrammarCreator extends GrammarCreator {

	public DebugGrammarCreator() {

	}

//	@Override
//	public ForStatement createForIn(VarDefineNode forVar, Expression exp, boolean hasSafe, Statement forPart,
//			Statement elseForPart) {
//		ForStatement forStatement = super.createForIn(forVar, exp, hasSafe, forPart, elseForPart);
//		DebugGeneralForStatement debugGeneralForStatement = new DebugGeneralForStatement(
//				(VarDefineNode) forStatement.idNode, forStatement.exp, forStatement.hasSafe, forStatement.forPart,
//				forStatement.elseforPart, forStatement.token);
//		debugGeneralForStatement.oldStatement = forStatement;
//		return debugGeneralForStatement;
//	}
//
//	@Override
//	public BlockStatement createBlock(Statement[] nodes, GrammarToken token) {
//		BlockStatement blockStatement = super.createBlock(nodes,token);
//		DebugBlockStatement debugBlockStatement = new DebugBlockStatement(blockStatement,blockStatement.nodes,blockStatement.token);
//		return debugBlockStatement;
//	}



}
