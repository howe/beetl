package org.beetl.core.impl.json;

import org.beetl.core.runtime.IJsonTool;

/**
 * 用于加载 JSON 序列化工具的工厂类
 * 预置 {@link JacksonTool} 和 {@link FastJsonTool}
 */
public class DefaultJsonToolManager {

    /** JSON 序列化工具的实例 */
    static IJsonTool sJsonTool = null;

    static {
        try {
            sJsonTool = new JacksonTool();
        } catch (Throwable ex) {
            // 类不加载
        }
        if (sJsonTool == null) {
            try {
                sJsonTool = new FastJsonTool();
            } catch (Throwable ex) {
                // 类不加载
            }
        }

        if (sJsonTool == null) {
            throw new IllegalStateException("沒有对应的jackson或者fastjson库");
        }
    }

    /**
     * 获取用于JSON序列化工具的实例
     *
     * @return JsonTool 实例
     */
    public static IJsonTool getJsonTool() {
        return sJsonTool;
    }
}
