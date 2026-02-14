/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class OpenGLProperties {

    private WeakHashMap<Object, Map<String, Object>> properties = new WeakHashMap<>();

    public OpenGLProperties() {
    }

    public Map<String, Object> get(Object object) {
        Map<String, Object> objectProperties = properties.get(object);
        if (objectProperties == null) {
            objectProperties = new HashMap<>();
            properties.put(object, objectProperties);
        }
        return objectProperties;
    }

    public Object get(Object object, String key) {
        Map<String, Object> objectProperties = get(object);
        return objectProperties.get(key);
    }

    public void set(Object object, String key, Object value) {
        Map<String, Object> objectProperties = get(object);
        objectProperties.put(key, value);
    }

    public void remove(Object object) {
        properties.remove(object);
    }

    public void remove(Object object, String key) {
        Map<String, Object> objectProperties = properties.get(object);
        if (objectProperties != null) {
            objectProperties.remove(key);
        }
    }

    public boolean has(Object object) {
        return properties.containsKey(object);
    }

    public boolean has(Object object, String key) {
        Map<String, Object> objectProperties = properties.get(object);
        return objectProperties != null && objectProperties.containsKey(key);
    }

    public void dispose() {
        properties.clear();
    }

    public int size() {
        return properties.size();
    }
}
