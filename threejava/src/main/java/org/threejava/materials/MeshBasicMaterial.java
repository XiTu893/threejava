/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.math.Color;
import org.threejava.math.Euler;

public class MeshBasicMaterial extends Material {

    public boolean isMeshBasicMaterial = true;
    public String type = "MeshBasicMaterial";

    public Color color = new Color(0xffffff);
    public Object map = null;
    public Object lightMap = null;
    public double lightMapIntensity = 1.0;
    public Object aoMap = null;
    public double aoMapIntensity = 1.0;
    public Object specularMap = null;
    public Object alphaMap = null;
    public Object envMap = null;
    public Euler envMapRotation = new Euler();
    public int combine = MultiplyOperation;
    public double reflectivity = 1;
    public double refractionRatio = 0.98;
    public boolean wireframe = false;
    public double wireframeLinewidth = 1;
    public String wireframeLinecap = "round";
    public String wireframeLinejoin = "round";
    public boolean fog = true;

    // Constants
    public static final int MultiplyOperation = 0;
    public static final int MixOperation = 1;
    public static final int AddOperation = 2;

    public MeshBasicMaterial() {
        this(null);
    }

    public MeshBasicMaterial(Object parameters) {
        super();
        // Set values if parameters provided
        if (parameters != null) {
            setValues(parameters);
        }
    }

    @Override
    public MeshBasicMaterial copy(Material source) {
        super.copy(source);
        
        if (source instanceof MeshBasicMaterial) {
            MeshBasicMaterial basicSource = (MeshBasicMaterial) source;
            this.color.copy(basicSource.color);
            this.map = basicSource.map;
            this.lightMap = basicSource.lightMap;
            this.lightMapIntensity = basicSource.lightMapIntensity;
            this.aoMap = basicSource.aoMap;
            this.aoMapIntensity = basicSource.aoMapIntensity;
            this.specularMap = basicSource.specularMap;
            this.alphaMap = basicSource.alphaMap;
            this.envMap = basicSource.envMap;
            this.envMapRotation.copy(basicSource.envMapRotation);
            this.combine = basicSource.combine;
            this.reflectivity = basicSource.reflectivity;
            this.refractionRatio = basicSource.refractionRatio;
            this.wireframe = basicSource.wireframe;
            this.wireframeLinewidth = basicSource.wireframeLinewidth;
            this.wireframeLinecap = basicSource.wireframeLinecap;
            this.wireframeLinejoin = basicSource.wireframeLinejoin;
            this.fog = basicSource.fog;
        }
        
        return this;
    }

    @Override
    public MeshBasicMaterial clone() {
        return new MeshBasicMaterial().copy(this);
    }
}
