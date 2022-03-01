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
    String toJson(Object object);

    /**
     * 将JSON字符串转为JavaBean实例
     *
     * @param json JSON字符串
     * @param type JavaBean 类型
     * @param <T>  类型
     * @return JavaBean实例
     */
    <T> T formJson(String json, Class<T> type);
}
