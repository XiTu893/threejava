/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.lights;

import org.threejava.core.Object3D;
import org.threejava.math.Color;

public class Light extends Object3D {

    public boolean isLight = true;

    public Color color;
    public double intensity = 1;

    public Light() {
        this(0xffffff, 1);
    }

    public Light(int color) {
        this(color, 1);
    }

    public Light(int color, double intensity) {
        super();
        type = "Light";
        this.color = new Color(color);
        this.intensity = intensity;
    }

    public Light copy(Light source) {
        super.copy(source, false);
        this.color.copy(source.color);
        this.intensity = source.intensity;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof Light) {
            this.copy((Light) source);
        }
        super.copy(source, recursive);
    }
}
