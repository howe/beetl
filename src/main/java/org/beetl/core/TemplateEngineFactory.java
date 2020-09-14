package org.beetl.core;

public class TemplateEngineFactory {
    /** 模板引擎的类全限定名 */
    public static String ENGINE = "org.beetl.core.DefaultTemplateEngine";

    public static TemplateEngine getEngine(String engine) {
        try {
            return (TemplateEngine) Class.forName(engine).newInstance();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex.getMessage());
        }
    }
}
