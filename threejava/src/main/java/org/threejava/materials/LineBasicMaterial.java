/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.math.Color;

public class LineBasicMaterial extends Material {

    public boolean isLineBasicMaterial = true;
    public String type = "LineBasicMaterial";

    public Color color = new Color(0xffffff);
    public Object map = null;
    public double linewidth = 1;
    public String linecap = "round";
    public String linejoin = "round";
    public boolean fog = true;

    public LineBasicMaterial() {
        this(null);
    }

    public LineBasicMaterial(Object parameters) {
        super();
        // Set values if parameters provided
        if (parameters != null) {
            setValues(parameters);
        }
    }

    @Override
    public LineBasicMaterial copy(Material source) {
        super.copy(source);
        
        if (source instanceof LineBasicMaterial) {
            LineBasicMaterial lineSource = (LineBasicMaterial) source;
            this.color.copy(lineSource.color);
            this.map = lineSource.map;
            this.linewidth = lineSource.linewidth;
            this.linecap = lineSource.linecap;
            this.linejoin = lineSource.linejoin;
            this.fog = lineSource.fog;
        }
        
        return this;
    }

    @Override
    public LineBasicMaterial clone() {
        return new LineBasicMaterial().copy(this);
    }
}
