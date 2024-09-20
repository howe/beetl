package org.beetl.express;

import org.noear.liquor.eval.CodeSpec;
import org.noear.liquor.eval.ExpressionEvaluator;
import org.noear.liquor.eval.IExecutable;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Setup;

import java.util.LinkedHashMap;
import java.util.Map;


/**
 * @author noear 2024/9/20 created
 */
public class Liquor extends BaseExpressBenchmark {
    IExecutable addCompiledExp2;
    IExecutable ifCompiledExp;
    IExecutable forCompiledExp;

    @Benchmark
    public Object simpleExpress() {
        try {
            Object result = addCompiledExp2.exec(getArg());
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Benchmark
    @Override
    public Object ifExpresss() {
        try {
            Object result = ifCompiledExp.exec(getArg());
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Benchmark
    public Object forExpresss() {
        try {
            Object result = forCompiledExp.exec(getArg());
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Setup
    public void init() {
        //要 java 语法 //有 return 时（前后要有空隔），要自己补 ; 号
        Map<String,Class<?>> parameters = new LinkedHashMap<>();
        parameters.put("arg", Arg.class);

        addCompiledExp2 = ExpressionEvaluator.getInstance().compile(new CodeSpec("arg.getAge() + (arg.getPay() + 12)").parameters(parameters));
        ifCompiledExp = ExpressionEvaluator.getInstance().compile(new CodeSpec("arg.getAge() == 10 ? true : false").parameters(parameters));
        forCompiledExp = ExpressionEvaluator.getInstance().compile(new CodeSpec("int c =0; for(int i=0; i<arg.getAge(); i++){c=c+1;} return c;").parameters(parameters));
    }

    public static void main(String[] args) {
        Aviator aviator = new Aviator();
        aviator.init();
        System.out.println(aviator.simpleExpress());
        System.out.println(aviator.ifExpresss());
        System.out.println(aviator.forExpresss());
    }
}