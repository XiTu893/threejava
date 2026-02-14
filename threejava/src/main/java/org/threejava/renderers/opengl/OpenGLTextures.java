/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class OpenGLTextures {

    private OpenGLExtensions extensions;
    private OpenGLState state;
    private OpenGLProperties properties;
    private OpenGLInfo info;

    public OpenGLTextures(OpenGLExtensions extensions, OpenGLState state, OpenGLProperties properties, OpenGLInfo info) {
        this.extensions = extensions;
        this.state = state;
        this.properties = properties;
        this.info = info;
    }

    public void dispose() {
        // 释放纹理资源
    }

    public void updateRenderTargetMipmap(Object renderTarget) {
        // 更新渲染目标的mipmap
    }

    public void updateMultisampleRenderTarget(Object renderTarget) {
        // 更新多采样渲染目�?
    }
}
