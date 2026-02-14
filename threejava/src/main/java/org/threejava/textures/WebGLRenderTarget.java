/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.textures;

import org.threejava.core.Color;

public class WebGLRenderTarget {

    public int width;
    public int height;
    public boolean isWebGLRenderTarget = true;
    public Texture texture;
    public Texture depthTexture;
    public boolean depthBuffer = true;
    public boolean stencilBuffer = false;
    public Color clearColor = new Color(0, 0, 0);
    public float clearAlpha = 0;
    public int samples = 0;

    public WebGLRenderTarget() {
        this(1, 1);
    }

    public WebGLRenderTarget(int width, int height) {
        this.width = width;
        this.height = height;
        this.texture = new Texture();
        this.texture.type = "WebGLRenderTargetTexture";
    }

    public WebGLRenderTarget(int width, int height, Object options) {
        this(width, height);
        // 处理选项参数
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setTexture(Texture texture) {
        this.texture = texture;
    }

    public void setDepthTexture(Texture depthTexture) {
        this.depthTexture = depthTexture;
    }

    public void setDepthBuffer(boolean depthBuffer) {
        this.depthBuffer = depthBuffer;
    }

    public void setStencilBuffer(boolean stencilBuffer) {
        this.stencilBuffer = stencilBuffer;
    }

    public void setClearColor(Color color, float alpha) {
        this.clearColor = color;
        this.clearAlpha = alpha;
    }

    public void setSamples(int samples) {
        this.samples = samples;
    }

    public WebGLRenderTarget copy(WebGLRenderTarget source) {
        this.width = source.width;
        this.height = source.height;
        this.depthBuffer = source.depthBuffer;
        this.stencilBuffer = source.stencilBuffer;
        this.clearColor = new Color(source.clearColor);
        this.clearAlpha = source.clearAlpha;
        this.samples = source.samples;
        
        if (source.texture != null) {
            this.texture = new Texture();
            this.texture.copy(source.texture);
        }
        
        if (source.depthTexture != null) {
            this.depthTexture = new Texture();
            this.depthTexture.copy(source.depthTexture);
        }
        
        return this;
    }

    public void dispose() {
        // 释放资源
    }
}
