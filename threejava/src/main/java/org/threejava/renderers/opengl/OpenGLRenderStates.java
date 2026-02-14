/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Scene;
import org.threejava.cameras.Camera;
import org.threejava.lights.Light;

import java.util.ArrayList;
import java.util.List;

public class OpenGLRenderStates {

    private List<OpenGLRenderState> renderStates = new ArrayList<>();
    private OpenGLExtensions extensions;

    public OpenGLRenderStates(OpenGLExtensions extensions) {
        this.extensions = extensions;
    }

    public void dispose() {
        // 释放渲染状�?
        renderStates.clear();
    }

    public OpenGLRenderState get(Scene scene) {
        // 获取或创建渲染状�?
        return new OpenGLRenderState();
    }

    public static class OpenGLRenderState {

        public List<Light> lights = new ArrayList<>();
        public List<Light> shadows = new ArrayList<>();

        public void init(Camera camera) {
            // 初始化渲染状�?
            lights.clear();
            shadows.clear();
        }

        public void pushLight(Light light) {
            // 添加光源
            lights.add(light);
        }

        public void pushShadow(Light light) {
            // 添加阴影
            shadows.add(light);
        }

        public void setupLights() {
            // 设置光源
        }

        public void setupLightsView(Camera camera) {
            // 设置光源视图
        }
    }
}
