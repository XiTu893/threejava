/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.textures;

public class CanvasTexture extends Texture {

    public boolean isCanvasTexture = true;

    public Object canvas;

    public CanvasTexture(Object canvas) {
        super();
        type = "CanvasTexture";
        this.canvas = canvas;
    }

    public CanvasTexture copy(CanvasTexture source) {
        super.copy(source);
        this.canvas = source.canvas;
        return this;
    }

    public void copy(Object source) {
        if (source instanceof CanvasTexture) {
            this.copy((CanvasTexture) source);
        } else {
            super.copy(source);
        }
    }
}
