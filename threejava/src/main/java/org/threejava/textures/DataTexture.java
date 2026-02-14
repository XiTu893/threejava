/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.textures;

public class DataTexture extends Texture {

    public boolean isDataTexture = true;

    public Object data;
    public int width;
    public int height;

    public DataTexture(Object data, int width, int height) {
        super();
        type = "DataTexture";
        this.data = data;
        this.width = width;
        this.height = height;
    }

    public DataTexture copy(DataTexture source) {
        super.copy(source);
        this.data = source.data;
        this.width = source.width;
        this.height = source.height;
        return this;
    }

    @Override
    public void copy(Object source) {
        if (source instanceof DataTexture) {
            this.copy((DataTexture) source);
        } else {
            super.copy(source);
        }
    }

    public void setData(Object data) {
        this.data = data;
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }
}
