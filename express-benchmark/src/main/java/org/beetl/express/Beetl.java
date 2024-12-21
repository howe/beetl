package org.beetl.express;

import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import org.beetl.core.Configuration;
import org.beetl.core.GroupTemplate;
import org.beetl.core.Script;
import org.beetl.core.io.NoLockStringWriter;
import org.beetl.core.resource.ClasspathResourceLoader;
import org.beetl.core.resource.StringTemplateResourceLoader;
import org.beetl.core.script.BeetlScriptEngine;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Setup;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.script.SimpleBindings;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * todo,如果用beetl内置的Script script = gt.getScript(..),执行性能会稍高一点
 */
public class Beetl extends BaseExpressBenchmark{

	ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
	ScriptEngine beetlEngine = scriptEngineManager.getEngineByName("beetl");

	String simpleStr = "return arg.age+(arg.pay+12);";
	String ifStr = "if(arg.age==10) return true ; else return  false;";
	String forStr = "var c =0; for(var i=0;i<arg.age;i++){ c=c+1;}";
	@Benchmark
	public Object simpleExpress() {
		Arg arg = getArg();
		SimpleBindings simpleBindings = new SimpleBindings();
		simpleBindings.put("arg",arg);
		Map map = null;
		try {
			map = (Map)beetlEngine.eval(simpleStr,simpleBindings);
			return map.get("return");
		} catch (ScriptException e) {
			throw new RuntimeException(e);
		}

	}

	AtomicInteger atomicInteger = new AtomicInteger(0);
	@Override
	@Benchmark
	public Set reflect() {
		String newName = "kk"+atomicInteger.incrementAndGet();
		Script script = ((BeetlScriptEngine)(this.beetlEngine)).getScript("return arg.age+("+newName+".pay+12);");
		//返回arg和newName，脚本中需要外部输入的变量
		return script.program.metaData.globalIndexMap.keySet();
	}


	@Benchmark
	@Override
	public Object ifExpresss() {

		Arg arg = getArg();
		SimpleBindings simpleBindings = new SimpleBindings();
		simpleBindings.put("arg",arg);
		Map map = null;
		try {
			map = (Map)beetlEngine.eval(ifStr,simpleBindings);
			return map.get("return");
		} catch (ScriptException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	@Benchmark
	public Object forExpresss() {
		Arg arg = getArg();
		SimpleBindings simpleBindings = new SimpleBindings();
		simpleBindings.put("arg",arg);
		Map map = null;
		try {
			map = (Map)beetlEngine.eval(forStr,simpleBindings);
			return map.get("return");
		} catch (ScriptException e) {
			throw new RuntimeException(e);
		}
	}


	@Setup
	public void init() throws IOException {

	}

	public  static void main(String[] args) throws IOException {
		Beetl beetl = new Beetl();
		beetl.init();
		System.out.println(beetl.forExpresss());
		System.out.println(beetl.forExpresss());
	}
}
