package org.beetl.core.impl.json;

import com.alibaba.fastjson.JSON;
import org.beetl.core.runtime.IJsonTool;

/**
 * 封装了 Fastjson 的 JSON 序列化操作
 */
public class FastJsonTool implements IJsonTool {

    public FastJsonTool() {
        // just test FastJSON in classpath
        String str = JSON.toJSONString(new Object());
    }

    @Override
    public String render(Object o) {
        return JSON.toJSONString(o);
    }
}
