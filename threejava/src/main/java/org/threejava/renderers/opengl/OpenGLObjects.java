/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Object3D;
import org.threejava.geometries.BufferGeometry;

public class OpenGLObjects {

    private OpenGLExtensions extensions;
    private OpenGLState state;
    private OpenGLProperties properties;
    private OpenGLInfo info;
    private OpenGLGeometries geometries;

    public OpenGLObjects(OpenGLExtensions extensions, OpenGLState state, OpenGLProperties properties, OpenGLInfo info, OpenGLGeometries geometries) {
        this.extensions = extensions;
        this.state = state;
        this.properties = properties;
        this.info = info;
        this.geometries = geometries;
    }

    public void dispose() {
        // 释放对象资源
    }

    public BufferGeometry update(Object3D object) {
        // 更新对象的几何体数据
        if (object.geometry != null) {
            return geometries.update(object.geometry);
        }
        return null;
    }
}
