package org.beetl.express;

import io.github.wycst.wast.common.expression.Expression;
import io.github.wycst.wast.common.expression.compile.CompilerEnvironment;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Setup;

import javax.script.ScriptException;
import java.util.HashMap;
import java.util.Map;

public class WastEl extends BaseExpressBenchmark{

    Expression addExpression = null;
    Expression ifExpression = null;

    @Benchmark
    public Object simpleExpress() {
        Map map = new HashMap();
        map.put("arg",getArg());
        return addExpression.evaluate(map);
    }


    @Benchmark
    @Override
    public Object ifExpresss() {
        Map map = new HashMap();
        map.put("arg",getArg());
        return ifExpression.evaluate(map);
    }

    @Override
    public Object forExpresss() {
        return null;
    }

    @Setup
    public void init() throws ScriptException {
        // parse mode
//        addExpression = Expression.parse("arg.age+(arg.pay+12)");
//        ifExpression = Expression.parse("arg.age==10?true:false");

        // compile mode
        CompilerEnvironment compilerEnvironment = new CompilerEnvironment();
        compilerEnvironment.setVariableType(Arg.class, "arg");
        addExpression = Expression.compile("arg.age+(arg.pay+12)", compilerEnvironment);
        ifExpression = Expression.compile("arg.age==10?true:false", compilerEnvironment);
    }

    public static void main(String[] args) throws ScriptException {
        WastEl wastEl = new WastEl();
        wastEl.init();
    }
}
