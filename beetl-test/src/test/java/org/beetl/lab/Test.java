package org.beetl.lab;

import org.beetl.core.*;
import org.beetl.core.config.BeetlConfig;
import org.beetl.core.exception.BeetlException;
import org.beetl.core.exception.ErrorInfo;
import org.beetl.core.resource.ClasspathResourceLoader;

import java.lang.reflect.Field;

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

        ClasspathResourceLoader resourceLoader = new ClasspathResourceLoader("lab/");
        Configuration cfg = Configuration.defaultConfiguration();

        GroupTemplate gt = new GroupTemplate(resourceLoader, cfg);
		gt.setNativeSecurity(null);

		Template t = gt.getTemplate("/hello.txt");
		System.out.println(t.render());




    }
	public static void print(String a){
		System.out.println(a);
	}

	public void  set(String a,Context ctx){
		System.out.println(a+ctx.gt);
	}

}
