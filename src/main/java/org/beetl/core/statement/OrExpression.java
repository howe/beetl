package org.beetl.core.statement;

import org.beetl.core.Context;
import org.beetl.core.util.AluUtils;

/**
 * exp1 or exp2
 *
 * @author xiandafu
 */
public class OrExpression extends Expression {

    public Expression exp1, exp2;

    public OrExpression(Expression exp1, Expression exp2, GrammarToken token) {
        super(token);
        this.exp1 = exp1;
        this.exp2 = exp2;
    }

    public Object evaluate(Context ctx) {
        return AluUtils.isTrue(exp1.evaluate(ctx), exp1) ? Boolean.TRUE : AluUtils.isTrue(exp2.evaluate(ctx), exp2);
    }

}
