package org.beetl.core.runtime;

/**
 * JSON 序列化的抽象
 */
public interface IJsonTool {
    /**
     * 将 {@param object} 渲染成JSON字符串
     *
     * @param object 任何一个对象
     * @return JSON字符串
     */
    String render(Object object);
}
