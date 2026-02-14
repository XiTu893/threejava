/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.textures;

public class CubeTexture extends Texture {

    public boolean isCubeTexture = true;

    public CubeTexture() {
        super();
        type = "CubeTexture";
    }

    public CubeTexture(String[] urls) {
        super();
        type = "CubeTexture";
        // 处理立方体纹理的六个�?    }

    public CubeTexture copy(CubeTexture source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source) {
        if (source instanceof CubeTexture) {
            this.copy((CubeTexture) source);
        } else {
            super.copy(source);
        }
    }
}
