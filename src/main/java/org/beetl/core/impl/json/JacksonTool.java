package org.beetl.core.impl.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.beetl.core.runtime.IJsonTool;

import java.io.IOException;

/**
 * 封装了 Jackson 的 JSON 序列化操作
 */
public class JacksonTool implements IJsonTool {

    /** Jackson 对 JSON 序列化时所需的实例 */
    static ObjectMapper sMapper = new ObjectMapper();

    @Override
    public String toJson(Object o) {
        try {
            return sMapper.writeValueAsString(o);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> T formJson(String json, Class<T> type) {
        try {
            return sMapper.readValue(json, type);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
