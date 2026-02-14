/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Object3D;
import org.threejava.geometries.BufferGeometry;
import org.threejava.materials.Material;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OpenGLRenderList {

    public List<OpenGLRenderItem> opaque = new ArrayList<>();
    public List<OpenGLRenderItem> transmissive = new ArrayList<>();
    public List<OpenGLRenderItem> transparent = new ArrayList<>();

    public void init() {
        opaque.clear();
        transmissive.clear();
        transparent.clear();
    }

    public void push(Object3D object, BufferGeometry geometry, Material material, int groupOrder, double sortDistance, Object group) {
        OpenGLRenderItem item = new OpenGLRenderItem(object, geometry, material, groupOrder, sortDistance, group);
        if (material.transparent) {
            if (material.transmission > 0) {
                transmissive.add(item);
            } else {
                transparent.add(item);
            }
        } else {
            opaque.add(item);
        }
    }

    public void finish() {
        // 完成初始�?
    }

    public void sort() {
        // 排序不透明对象
        opaque.sort(Comparator.comparingDouble(item -> item.sortDistance));
        // 排序半透明对象
        transparent.sort((a, b) -> Double.compare(b.sortDistance, a.sortDistance));
        // 排序 transmissive 对象
        transmissive.sort((a, b) -> Double.compare(b.sortDistance, a.sortDistance));
    }

    public List<OpenGLRenderItem> getOpaque() {
        return opaque;
    }

    public List<OpenGLRenderItem> getTransmissive() {
        return transmissive;
    }

    public List<OpenGLRenderItem> getTransparent() {
        return transparent;
    }

    public static class OpenGLRenderItem {
        public Object3D object;
        public BufferGeometry geometry;
        public Material material;
        public int groupOrder;
        public double sortDistance;
        public Object group;

        public OpenGLRenderItem(Object3D object, BufferGeometry geometry, Material material, int groupOrder, double sortDistance, Object group) {
            this.object = object;
            this.geometry = geometry;
            this.material = material;
            this.groupOrder = groupOrder;
            this.sortDistance = sortDistance;
            this.group = group;
        }
    }
}
