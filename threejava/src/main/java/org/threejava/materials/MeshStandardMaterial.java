/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.math.Color;
import org.threejava.math.Euler;
import org.threejava.math.Vector2;

public class MeshStandardMaterial extends Material {

    public boolean isMeshStandardMaterial = true;
    public String type = "MeshStandardMaterial";

    public Object defines = new Object(); // {'STANDARD': ''}
    public Color color = new Color(0xffffff);
    public double roughness = 1.0;
    public double metalness = 0.0;
    public Object map = null;
    public Object lightMap = null;
    public double lightMapIntensity = 1.0;
    public Object aoMap = null;
    public double aoMapIntensity = 1.0;
    public Color emissive = new Color(0x000000);
    public double emissiveIntensity = 1.0;
    public Object emissiveMap = null;
    public Object bumpMap = null;
    public double bumpScale = 1;
    public Object normalMap = null;
    public int normalMapType = TangentSpaceNormalMap;
    public Vector2 normalScale = new Vector2(1, 1);
    public Object displacementMap = null;
    public double displacementScale = 1;
    public double displacementBias = 0;
    public Object roughnessMap = null;
    public Object metalnessMap = null;
    public Object alphaMap = null;
    public Object envMap = null;
    public Euler envMapRotation = new Euler();
    public double envMapIntensity = 1.0;
    public boolean wireframe = false;
    public double wireframeLinewidth = 1;
    public String wireframeLinecap = "round";
    public String wireframeLinejoin = "round";
    public boolean flatShading = false;
    public boolean fog = true;

    // Constants
    public static final int TangentSpaceNormalMap = 0;
    public static final int ObjectSpaceNormalMap = 1;

    public MeshStandardMaterial() {
        this(null);
    }

    public MeshStandardMaterial(Object parameters) {
        super();
        this.defines = new Object(); // {'STANDARD': ''}
        // Set values if parameters provided
        if (parameters != null) {
            setValues(parameters);
        }
    }

    @Override
    public MeshStandardMaterial copy(Material source) {
        super.copy(source);
        
        if (source instanceof MeshStandardMaterial) {
            MeshStandardMaterial standardSource = (MeshStandardMaterial) source;
            this.defines = standardSource.defines;
            this.color.copy(standardSource.color);
            this.roughness = standardSource.roughness;
            this.metalness = standardSource.metalness;
            this.map = standardSource.map;
            this.lightMap = standardSource.lightMap;
            this.lightMapIntensity = standardSource.lightMapIntensity;
            this.aoMap = standardSource.aoMap;
            this.aoMapIntensity = standardSource.aoMapIntensity;
            this.emissive.copy(standardSource.emissive);
            this.emissiveMap = standardSource.emissiveMap;
            this.emissiveIntensity = standardSource.emissiveIntensity;
            this.bumpMap = standardSource.bumpMap;
            this.bumpScale = standardSource.bumpScale;
            this.normalMap = standardSource.normalMap;
            this.normalMapType = standardSource.normalMapType;
            this.normalScale.copy(standardSource.normalScale);
            this.displacementMap = standardSource.displacementMap;
            this.displacementScale = standardSource.displacementScale;
            this.displacementBias = standardSource.displacementBias;
            this.roughnessMap = standardSource.roughnessMap;
            this.metalnessMap = standardSource.metalnessMap;
            this.alphaMap = standardSource.alphaMap;
            this.envMap = standardSource.envMap;
            this.envMapRotation.copy(standardSource.envMapRotation);
            this.envMapIntensity = standardSource.envMapIntensity;
            this.wireframe = standardSource.wireframe;
            this.wireframeLinewidth = standardSource.wireframeLinewidth;
            this.wireframeLinecap = standardSource.wireframeLinecap;
            this.wireframeLinejoin = standardSource.wireframeLinejoin;
            this.flatShading = standardSource.flatShading;
            this.fog = standardSource.fog;
        }
        
        return this;
    }

    @Override
    public MeshStandardMaterial clone() {
        return new MeshStandardMaterial().copy(this);
    }
}
