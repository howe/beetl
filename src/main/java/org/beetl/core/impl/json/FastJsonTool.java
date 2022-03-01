package org.beetl.core.impl.json;

import com.alibaba.fastjson.JSON;
import org.beetl.core.runtime.IJsonTool;

/**
 * 封装了 Fastjson 的 JSON 序列化操作
 */
public class FastJsonTool implements IJsonTool {

    static {
        // just test FastJSON in classpath
        String str = JSON.toJSONString(new Object());
    }

    @Override
    public String toJson(Object o) {
        return JSON.toJSONString(o);
    }

    @Override
    public <T> T formJson(String json, Class<T> type) {
        return JSON.parseObject(json, type);
    }
}
