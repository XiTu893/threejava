/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.math.Color;

public class PointsMaterial extends Material {

    public boolean isPointsMaterial = true;
    public String type = "PointsMaterial";

    public Color color = new Color(0xffffff);
    public Object map = null;
    public Object alphaMap = null;
    public double size = 1;
    public boolean sizeAttenuation = true;
    public boolean fog = true;

    public PointsMaterial() {
        this(null);
    }

    public PointsMaterial(Object parameters) {
        super();
        // Set values if parameters provided
        if (parameters != null) {
            setValues(parameters);
        }
    }

    @Override
    public PointsMaterial copy(Material source) {
        super.copy(source);
        
        if (source instanceof PointsMaterial) {
            PointsMaterial pointsSource = (PointsMaterial) source;
            this.color.copy(pointsSource.color);
            this.map = pointsSource.map;
            this.alphaMap = pointsSource.alphaMap;
            this.size = pointsSource.size;
            this.sizeAttenuation = pointsSource.sizeAttenuation;
            this.fog = pointsSource.fog;
        }
        
        return this;
    }

    @Override
    public PointsMaterial clone() {
        return new PointsMaterial().copy(this);
    }
}
