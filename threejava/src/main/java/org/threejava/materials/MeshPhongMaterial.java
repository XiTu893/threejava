/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.math.Color;
import org.threejava.math.Euler;
import org.threejava.math.Vector2;

public class MeshPhongMaterial extends Material {

    public boolean isMeshPhongMaterial = true;
    public String type = "MeshPhongMaterial";

    public Color color = new Color(0xffffff);
    public Color specular = new Color(0x111111);
    public double shininess = 30;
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
    public boolean flatShading = false;
    public boolean fog = true;

    // Constants
    public static final int MultiplyOperation = 0;
    public static final int MixOperation = 1;
    public static final int AddOperation = 2;
    public static final int TangentSpaceNormalMap = 0;
    public static final int ObjectSpaceNormalMap = 1;

    public MeshPhongMaterial() {
        this(null);
    }

    public MeshPhongMaterial(Object parameters) {
        super();
        // Set values if parameters provided
        if (parameters != null) {
            setValues(parameters);
        }
    }

    @Override
    public MeshPhongMaterial copy(Material source) {
        super.copy(source);
        
        if (source instanceof MeshPhongMaterial) {
            MeshPhongMaterial phongSource = (MeshPhongMaterial) source;
            this.color.copy(phongSource.color);
            this.specular.copy(phongSource.specular);
            this.shininess = phongSource.shininess;
            this.map = phongSource.map;
            this.lightMap = phongSource.lightMap;
            this.lightMapIntensity = phongSource.lightMapIntensity;
            this.aoMap = phongSource.aoMap;
            this.aoMapIntensity = phongSource.aoMapIntensity;
            this.emissive.copy(phongSource.emissive);
            this.emissiveMap = phongSource.emissiveMap;
            this.emissiveIntensity = phongSource.emissiveIntensity;
            this.bumpMap = phongSource.bumpMap;
            this.bumpScale = phongSource.bumpScale;
            this.normalMap = phongSource.normalMap;
            this.normalMapType = phongSource.normalMapType;
            this.normalScale.copy(phongSource.normalScale);
            this.displacementMap = phongSource.displacementMap;
            this.displacementScale = phongSource.displacementScale;
            this.displacementBias = phongSource.displacementBias;
            this.specularMap = phongSource.specularMap;
            this.alphaMap = phongSource.alphaMap;
            this.envMap = phongSource.envMap;
            this.envMapRotation.copy(phongSource.envMapRotation);
            this.combine = phongSource.combine;
            this.reflectivity = phongSource.reflectivity;
            this.refractionRatio = phongSource.refractionRatio;
            this.wireframe = phongSource.wireframe;
            this.wireframeLinewidth = phongSource.wireframeLinewidth;
            this.wireframeLinecap = phongSource.wireframeLinecap;
            this.wireframeLinejoin = phongSource.wireframeLinejoin;
            this.flatShading = phongSource.flatShading;
            this.fog = phongSource.fog;
        }
        
        return this;
    }

    @Override
    public MeshPhongMaterial clone() {
        return new MeshPhongMaterial().copy(this);
    }
}
