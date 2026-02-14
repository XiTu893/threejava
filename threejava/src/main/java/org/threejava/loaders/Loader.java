/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.loaders;

import java.util.HashMap;
import java.util.Map;

public class Loader {
    
    protected Map<String, Object> crossOrigin = new HashMap<>();
    protected boolean withCredentials = false;
    protected String path = "";
    protected String resourcePath = "";
    
    public Loader() {
    }
    
    public void setCrossOrigin(String value) {
        crossOrigin.put("", value);
    }
    
    public void setWithCredentials(boolean value) {
        withCredentials = value;
    }
    
    public void setPath(String value) {
        path = value;
    }
    
    public void setResourcePath(String value) {
        resourcePath = value;
    }
    
    protected String resolvePath(String url) {
        if (url.startsWith("http://") || url.startsWith("https://")) {
            return url;
        }
        return path + url;
    }
    
    // Abstract method to be implemented by subclasses
    public void load(String url, LoadCallback callback) {
        // Base implementation - to be overridden by specific loaders
    }
    
    // Callback interface for load operations
    public interface LoadCallback {
        void onLoad(Object object);
        void onProgress(Object xhr);
        void onError(Object error);
    }
}
