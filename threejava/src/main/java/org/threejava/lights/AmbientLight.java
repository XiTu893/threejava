/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.lights;

public class AmbientLight extends Light {

    public boolean isAmbientLight = true;

    public AmbientLight() {
        this(0xffffff, 1);
    }

    public AmbientLight(int color) {
        this(color, 1);
    }

    public AmbientLight(int color, double intensity) {
        super(color, intensity);
        type = "AmbientLight";
    }

    @Override
    public AmbientLight copy(Light source) {
        super.copy(source);
        return this;
    }
}
