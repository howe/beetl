package org.beetl.core.tag;

import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;

import org.beetl.core.Context;
import org.beetl.core.Template;
import org.beetl.core.exception.BeetlException;
import org.beetl.core.runtime.ITagFactory;
import org.beetl.core.statement.Statement;

/**
 * {@codeHTMLTagSupportWrapper} 封装了html 标签调用，转为Beetl转为真正的{@link Tag}  执行
 *
 * @author xiadnafu
 */
public class HTMLTagSupportWrapper extends Tag {

    protected String tagRoot = null;
    protected String tagSuffix = null;

    @Override
    public void init(Context ctx, Object[] args, Statement st) {
        super.inintBase(ctx, args, st);
        // Parent tag 不在这里设置，而在真正的Tag里设置
        tagRoot = ctx.gt.getConf().getResourceMap().get(KEY_TAG_ROOT);
        tagSuffix = ctx.gt.getConf().getResourceMap().get(KEY_TAG_SUFFIX);
    }

    @Override
    public void render() {
        if (args.length == 0 || args.length > 2) {
            throw new IllegalArgumentException(ERROR_MSG_ILLEGAL_ARGUMENT);
        }
        //标签名称
        String child = (String) args[0];
        // 首先查找 已经注册的Tag
        ITagFactory tagFactory = null;
        String functionTagName = child.replace(':', '.');
        tagFactory = this.gt.getTagFactory(functionTagName);
        if (tagFactory == null) {
            //模板实现html标签
            String path = getHtmlTagResourceId(child);
            callHtmlTag(path);

        } else {
            //标签函数实现html标签
            callTag(tagFactory);
        }

    }

    protected String getHtmlTagResourceId(String child) {
        String path = child.replace(':', '/');
        return "/" + this.tagRoot + "/" + path + "." + this.tagSuffix;
    }

    protected void callTag(ITagFactory tagFactory) {

        Tag tag = tagFactory.createTag();
        tag.init(ctx, args, bs);
        tag.render();
        tag.afterRender();

    }

    public Map getAttrs() {
        return args.length == 1 ? Collections.emptyMap() : (Map) args[1];
    }

    protected void callHtmlTag(String path) {
        Template t = null;
        t = gt.getTemplate(path, this.ctx);

        t.binding(ctx.globalVar);
        //设置父tag
        t.getCtx().setCurrentTag(this.ctx.getCurrentTag());
        if (args.length == 2) {
            Map<String, Object> map = (Map<String, Object>) args[1];
            for (Entry<String, Object> entry : map.entrySet()) {
                t.binding(entry.getKey(), entry.getValue());

            }
        }
        /*
         * 模板需要调用方法 与默认实现不同，并没有先渲染body体，而是延迟处理， 等待调用的时候在获取tag体内容
         *
         */
        t.binding(KEY_TAG_BODY, new Object() {
            @Override
            public String toString() {
                try {
                    return HTMLTagSupportWrapper.super.getBodyContent().toString();
                } catch (BeetlException ex) {
                    ex.inTagBody = true;
                    throw ex;
                }

            }
        });

        t.renderTo(ctx.beetlWriter);
    }
}
