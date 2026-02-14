/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.lights;

public class DirectionalLight extends Light {

    public boolean isDirectionalLight = true;

    public DirectionalLight() {
        this(0xffffff, 1);
    }

    public DirectionalLight(int color) {
        this(color, 1);
    }

    public DirectionalLight(int color, double intensity) {
        super(color, intensity);
        type = "DirectionalLight";
    }

    public DirectionalLight copy(DirectionalLight source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof DirectionalLight) {
            this.copy((DirectionalLight) source);
        }
        super.copy(source, recursive);
    }
}
