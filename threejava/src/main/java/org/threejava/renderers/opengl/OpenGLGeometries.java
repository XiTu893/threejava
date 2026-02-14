/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.geometries.BufferGeometry;

public class OpenGLGeometries {

    private OpenGLExtensions extensions;
    private OpenGLState state;
    private OpenGLProperties properties;
    private OpenGLInfo info;

    public OpenGLGeometries(OpenGLExtensions extensions, OpenGLState state, OpenGLProperties properties, OpenGLInfo info) {
        this.extensions = extensions;
        this.state = state;
        this.properties = properties;
        this.info = info;
    }

    public void dispose() {
        // 释放几何体资�?
    }

    public BufferGeometry getWireframeAttribute(BufferGeometry geometry) {
        // 获取线框属�?
        return null;
    }

    public BufferGeometry update(BufferGeometry geometry) {
        // 更新几何体数�?
        return geometry;
    }
}
