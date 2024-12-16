package org.beetl.core.debug;

import org.beetl.core.Context;
import org.beetl.core.statement.Program;

/**
 * 传递一个DebugContext，主要功能是变量名称和变量值
 */
public class DebugProgram extends Program {

	public void execute(Context ctx) {
		DebugContext debugContext = new DebugContext(ctx.gt,(DebugProgramMetaData)metaData);
		super.execute(debugContext);
	}

}
