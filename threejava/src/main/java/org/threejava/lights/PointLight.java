/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.lights;

public class PointLight extends Light {

    public boolean isPointLight = true;

    public double distance = 0;
    public double decay = 1;

    public PointLight() {
        this(0xffffff, 1, 0, 1);
    }

    public PointLight(int color) {
        this(color, 1, 0, 1);
    }

    public PointLight(int color, double intensity) {
        this(color, intensity, 0, 1);
    }

    public PointLight(int color, double intensity, double distance) {
        this(color, intensity, distance, 1);
    }

    public PointLight(int color, double intensity, double distance, double decay) {
        super(color, intensity);
        type = "PointLight";
        this.distance = distance;
        this.decay = decay;
    }

    public PointLight copy(PointLight source) {
        super.copy(source);
        this.distance = source.distance;
        this.decay = source.decay;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof PointLight) {
            this.copy((PointLight) source);
        }
        super.copy(source, recursive);
    }
}
