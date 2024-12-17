package org.beetl.core.debug.node;

import org.beetl.core.Context;
import org.beetl.core.debug.DebugContext;
import org.beetl.core.statement.BlockStatement;
import org.beetl.core.statement.GrammarToken;
import org.beetl.core.statement.Statement;

public class DebugBlockStatement extends BlockStatement  {
    BlockStatement oldStatement;
    public DebugBlockStatement(BlockStatement oldStatement,Statement[] nodes, GrammarToken token) {
        super(nodes, token);
        this.oldStatement = oldStatement;
    }
    @Override
    public  void execute(Context ctx) {
        DebugContext debugContext = (DebugContext)ctx;
        debugContext.clearVars(this);
        debugContext.pushBlock(this);
        try{
            super.execute(ctx);
        }finally {
//            debugContext.getDebugLockListener().notifyHoldon(debugContext,this,this, token.line);
            debugContext.popBlock();
        }


    }
}
