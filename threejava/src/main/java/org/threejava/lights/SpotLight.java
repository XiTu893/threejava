/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.lights;

public class SpotLight extends Light {

    public boolean isSpotLight = true;

    public double distance = 0;
    public double decay = 1;
    public double angle = Math.PI / 3;
    public double penumbra = 0;
    public double intensity = 1;

    public SpotLight() {
        this(0xffffff);
    }

    public SpotLight(int color) {
        this(color, 1, 0, Math.PI / 3, 0, 1);
    }

    public SpotLight(int color, double intensity) {
        this(color, intensity, 0, Math.PI / 3, 0, 1);
    }

    public SpotLight(int color, double intensity, double distance) {
        this(color, intensity, distance, Math.PI / 3, 0, 1);
    }

    public SpotLight(int color, double intensity, double distance, double angle) {
        this(color, intensity, distance, angle, 0, 1);
    }

    public SpotLight(int color, double intensity, double distance, double angle, double penumbra) {
        this(color, intensity, distance, angle, penumbra, 1);
    }

    public SpotLight(int color, double intensity, double distance, double angle, double penumbra, double decay) {
        super(color, intensity);
        type = "SpotLight";
        this.distance = distance;
        this.angle = angle;
        this.penumbra = penumbra;
        this.decay = decay;
    }

    public SpotLight copy(SpotLight source) {
        super.copy(source);
        this.distance = source.distance;
        this.angle = source.angle;
        this.penumbra = source.penumbra;
        this.decay = source.decay;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof SpotLight) {
            this.copy((SpotLight) source);
        }
        super.copy(source, recursive);
    }
}
