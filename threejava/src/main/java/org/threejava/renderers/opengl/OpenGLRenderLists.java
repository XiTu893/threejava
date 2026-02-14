/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Scene;

import java.util.ArrayList;
import java.util.List;

public class OpenGLRenderLists {

    private List<OpenGLRenderList> renderLists = new ArrayList<>();

    public void dispose() {
        // 释放渲染列表
        renderLists.clear();
    }

    public OpenGLRenderList get(Scene scene) {
        // 获取或创建渲染列�?
        return new OpenGLRenderList();
    }
}
