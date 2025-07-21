package com.revopoint.ai.agent.bmsys.client.utils;

import org.bson.types.ObjectId;

public class ObjectIdConverter {
    
    // ObjectId转String
    public static String objectIdToString(ObjectId objectId) {
        return objectId.toHexString();
        // 或者直接用toString()方法
        // return objectId.toString();
    }
    
    // String转ObjectId
    public static ObjectId stringToObjectId(String id) {
        return new ObjectId(id);
    }
    
    // 验证字符串是否为有效的ObjectId格式
    public static boolean isValidObjectId(String id) {
        return ObjectId.isValid(id);
    }
}