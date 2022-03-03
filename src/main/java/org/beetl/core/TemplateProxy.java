package org.beetl.core;

import org.beetl.core.io.ByteWriter;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * 提供一个可重用的模板引擎
 * <pre>
 * Template template = gt.getTemplate();
 * Template templateProxy =  gt.getTemplateProxy(template);
 *
 * </pre>
 */
public class TemplateProxy extends Template {

    /** 线程上下文 */
    final ThreadLocal<Template> local = new ThreadLocal<>();

    public TemplateProxy(Template that) {
        super(that.gt, that.program, that.resource, that.cf);
    }

    @Override
    public void renderTo(ByteWriter byteWriter) {
        current().renderTo(byteWriter);
        local.set(null);
    }

    @Override
    public void binding(String varName, Object o) {
        current().binding(varName, o);
    }

    @Override
    public void fastBinding(Map map) {
        current().fastBinding(map);
    }

    @Override
    public Context getCtx() {
        //有些功能是可以把渲染后模板的变量保存下来（比如脚本引擎)，目前此类不支持，渲染完毕就关闭
        throw new UnsupportedOperationException();
    }

    /**
     * 获取当前线程的 Template 实例
     *
     * @return 当前线程的 Template 实例
     */
    @NotNull
    protected Template current() {
        Template template = local.get();
        if (template == null) {
            template = new Template(gt, program, resource, cf);
            local.set(template);
        }
        return template;
    }

}
