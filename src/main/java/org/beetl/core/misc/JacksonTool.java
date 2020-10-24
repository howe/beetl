package org.beetl.core.misc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonTool implements JsonTool {
    /** Jackson将实例转成JSON字符串时所需要的对象 */
    private static final ObjectMapper OBJECT_MAPPER_INSTANCE = new ObjectMapper();

    @Override
    public String render(Object o) {
        try {
            return OBJECT_MAPPER_INSTANCE.writeValueAsString(o);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
