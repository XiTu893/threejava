/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Scene;
import org.threejava.cameras.Camera;

public class OpenGLShadowMap {

    private OpenGLRenderer renderer;
    private OpenGLObjects objects;

    public OpenGLShadowMap(OpenGLRenderer renderer, OpenGLObjects objects) {
        this.renderer = renderer;
        this.objects = objects;
    }

    public void dispose() {
        // 释放阴影映射资源
    }

    public void render(Scene scene, Camera camera) {
        // 渲染阴影
    }

    public boolean enabled = false;
    public boolean autoUpdate = true;
    public boolean needsUpdate = false;
    public int type = 0;
}
