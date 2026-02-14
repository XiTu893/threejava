/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.shaders;

import org.threejava.math.Color;
import org.threejava.math.Matrix3;
import org.threejava.math.Matrix4;
import org.threejava.math.Vector2;
import org.threejava.math.Vector3;
import org.threejava.math.Vector4;

import java.util.HashMap;
import java.util.Map;

public class Uniforms {

    public Map<String, Uniform> uniforms;

    public Uniforms() {
        this.uniforms = new HashMap<>();
    }

    public Uniforms add(String name, Uniform uniform) {
        uniforms.put(name, uniform);
        return this;
    }

    public Uniform get(String name) {
        return uniforms.get(name);
    }

    public Uniforms copy(Uniforms source) {
        uniforms.clear();
        for (Map.Entry<String, Uniform> entry : source.uniforms.entrySet()) {
            uniforms.put(entry.getKey(), entry.getValue().clone());
        }
        return this;
    }

    public static class Uniform {

        public Object value;

        public Uniform(Object value) {
            this.value = value;
        }

        public Uniform clone() {
            Object clonedValue;
            if (value instanceof Color) {
                clonedValue = new Color((Color) value);
            } else if (value instanceof Vector2) {
                clonedValue = new Vector2((Vector2) value);
            } else if (value instanceof Vector3) {
                clonedValue = new Vector3((Vector3) value);
            } else if (value instanceof Vector4) {
                clonedValue = new Vector4((Vector4) value);
            } else if (value instanceof Matrix3) {
                clonedValue = new Matrix3((Matrix3) value);
            } else if (value instanceof Matrix4) {
                clonedValue = new Matrix4((Matrix4) value);
            } else {
                clonedValue = value;
            }
            return new Uniform(clonedValue);
        }
    }

    // 预设 uniforms
    public static Uniforms common() {
        Uniforms uniforms = new Uniforms();
        uniforms.add("diffuse", new Uniform(new Color(0xffffff)));
        uniforms.add("opacity", new Uniform(1.0f));
        return uniforms;
    }

    public static Uniforms basic() {
        Uniforms uniforms = common();
        return uniforms;
    }

    public static Uniforms Lambert() {
        Uniforms uniforms = common();
        uniforms.add("ambient", new Uniform(new Color(0xffffff)));
        uniforms.add("emissive", new Uniform(new Color(0x000000)));
        uniforms.add("specular", new Uniform(new Color(0x111111)));
        uniforms.add("shininess", new Uniform(30.0f));
        return uniforms;
    }

    public static Uniforms Phong() {
        Uniforms uniforms = common();
        uniforms.add("ambient", new Uniform(new Color(0xffffff)));
        uniforms.add("emissive", new Uniform(new Color(0x000000)));
        uniforms.add("specular", new Uniform(new Color(0x111111)));
        uniforms.add("shininess", new Uniform(30.0f));
        return uniforms;
    }

    public static Uniforms Standard() {
        Uniforms uniforms = common();
        uniforms.add("emissive", new Uniform(new Color(0x000000)));
        uniforms.add("metalness", new Uniform(0.5f));
        uniforms.add("roughness", new Uniform(0.5f));
        return uniforms;
    }

    public static Uniforms Lights() {
        Uniforms uniforms = new Uniforms();
        uniforms.add("ambientLightColor", new Uniform(new float[0]));
        uniforms.add("directionalLights", new Uniform(new Object[0]));
        uniforms.add("pointLights", new Uniform(new Object[0]));
        uniforms.add("spotLights", new Uniform(new Object[0]));
        return uniforms;
    }
}
