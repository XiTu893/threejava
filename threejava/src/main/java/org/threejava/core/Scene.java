/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.core;

import org.threejava.materials.Material;
import org.threejava.math.Color;

public class Scene extends Object3D {

    public boolean isScene = true;

    public Color background;
    public Object environment;
    public Object fog;
    public Material overrideMaterial;

    public Scene() {
        type = "Scene";
    }

    @Override
    public void copy(Object source, boolean recursive) {
        super.copy(source, recursive);

        if (source instanceof Scene) {
            Scene scene = (Scene) source;

            if (scene.background != null) {
                this.background = new Color(scene.background);
            }

            this.environment = scene.environment;
            this.fog = scene.fog;
            this.overrideMaterial = scene.overrideMaterial;
        }
    }

    public void onBeforeRender(Object renderer, Object scene, Object camera, Object renderTarget) {
        // 渲染前回�?    }

    public void onAfterRender(Object renderer, Object scene, Object camera) {
        // 渲染后回�?    }
}
