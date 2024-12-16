package org.beetl.core.debug;

import org.beetl.core.debug.node.DebugGeneralForStatement;
import org.beetl.core.engine.GrammarCreator;
import org.beetl.core.statement.Expression;
import org.beetl.core.statement.ForStatement;
import org.beetl.core.statement.Statement;
import org.beetl.core.statement.VarDefineNode;

/**
 * 线上引擎的语法创建者，通过重写 {@code for} 和 {@code while} 语句块来限制循环次数等
 */
class DebugGrammarCreator extends GrammarCreator {

	public DebugGrammarCreator() {

	}

	@Override
	public ForStatement createForIn(VarDefineNode forVar, Expression exp, boolean hasSafe, Statement forPart,
			Statement elseForPart) {
		ForStatement forStatement = super.createForIn(forVar, exp, hasSafe, forPart, elseForPart);
		DebugGeneralForStatement debugGeneralForStatement = new DebugGeneralForStatement(
				(VarDefineNode) forStatement.idNode, forStatement.exp, forStatement.hasSafe, forStatement.forPart,
				forStatement.elseforPart, forStatement.token);
		debugGeneralForStatement.oldStatement = forStatement;
		return debugGeneralForStatement;
	}


}
