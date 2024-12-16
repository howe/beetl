package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.statement.Statement;

public class WrapDebugHoldonStatement extends Statement {
	Statement oldStatement = null;

	public WrapDebugHoldonStatement(Statement oldStatement) {
		super(oldStatement.token);
		this.oldStatement = oldStatement;
	}

	@Override
	public void execute(Context ctx) {
		//当运行到下一行的时候，停止
		DebugContext debugContext = (DebugContext) ctx;
		debugContext.getDebugLock().waitRun(1000 * 600);
		this.oldStatement.execute(ctx);
	}
}
