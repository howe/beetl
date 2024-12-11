package org.beetl.lab;

import org.beetl.core.*;
import org.beetl.core.config.BeetlConfig;
import org.beetl.core.exception.BeetlException;
import org.beetl.core.exception.ErrorInfo;
import org.beetl.core.resource.ClasspathResourceLoader;
import org.beetl.core.script.BeetlScriptEngine;


import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.SimpleBindings;
import java.lang.reflect.Field;
import java.util.Map;

/**
 * 用于不写单元测试，快速测试
 * @author xiandafu
 */
class Test {

    /** DEBUG flag */
    private static final boolean DEBUG = BeetlConfig.DEBUG;
    /** Log TAG */
    private static final String TAG = "org.beetl.core.lab.Test";

    public static void main(String[] args) throws Exception {
		ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
		ScriptEngine beetlEngine = scriptEngineManager.getEngineByName("beetl");
		SimpleBindings simpleBindings = new SimpleBindings();
		simpleBindings.put("b",null);
		Map ret = (Map)beetlEngine.eval("var a=1+b.c; return a;",simpleBindings);
		System.out.println(ret);




    }
	public static void print(String a){
		System.out.println(a);
	}

	public void  set(String a,Context ctx){
		System.out.println(a+ctx.gt);
	}

}
