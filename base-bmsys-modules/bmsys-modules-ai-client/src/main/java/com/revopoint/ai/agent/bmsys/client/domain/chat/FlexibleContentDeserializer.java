package com.revopoint.ai.agent.bmsys.client.domain.chat;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

// 自定义反序列化器
public class FlexibleContentDeserializer extends JsonDeserializer<String> {
    @Override
    public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        JsonToken token = p.getCurrentToken();
        
        switch (token) {
            case VALUE_STRING:
                return p.getText();
            case START_OBJECT:
            case START_ARRAY:
                // 将对象转换为JSON字符串
                JsonNode node = p.getCodec().readTree(p);
                return node.toString();
            case VALUE_NULL:
                return null;
            case VALUE_NUMBER_INT:
            case VALUE_NUMBER_FLOAT:
                return p.getValueAsString();
            case VALUE_TRUE:
                return "true";
            case VALUE_FALSE:
                return "false";
            default:
                return p.getValueAsString();
        }
    }
}