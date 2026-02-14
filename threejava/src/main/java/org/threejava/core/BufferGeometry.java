/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.core;

import java.util.HashMap;
import java.util.Map;

public class BufferGeometry extends Object3D {

    public boolean isBufferGeometry = true;

    public Map<String, BufferAttribute> attributes = new HashMap<>();
    public BufferAttribute index = null;
    public Map<String, Object> groups = new HashMap<>();
    public Box3 boundingBox = null;
    public Sphere boundingSphere = null;

    public BufferGeometry() {
        type = "BufferGeometry";
    }

    public void setAttribute(String name, BufferAttribute attribute) {
        attributes.put(name, attribute);
    }

    public BufferAttribute getAttribute(String name) {
        return attributes.get(name);
    }

    public void setIndex(BufferAttribute index) {
        this.index = index;
    }

    public BufferAttribute getIndex() {
        return index;
    }

    public void addGroup(int start, int count, int materialIndex) {
        groups.put(String.valueOf(groups.size()), new Group(start, count, materialIndex));
    }

    public void computeBoundingBox() {
        // 计算边界�?        boundingBox = new Box3();
        // 实现计算逻辑
    }

    public void computeBoundingSphere() {
        // 计算边界�?        boundingSphere = new Sphere();
        // 实现计算逻辑
    }

    public BufferGeometry copy(BufferGeometry source) {
        super.copy(source, false);
        // 复制属�?        for (Map.Entry<String, BufferAttribute> entry : source.attributes.entrySet()) {
            this.attributes.put(entry.getKey(), entry.getValue().copy());
        }
        // 复制索引
        if (source.index != null) {
            this.index = source.index.copy();
        }
        // 复制�?        this.groups.putAll(source.groups);
        // 复制边界�?        if (source.boundingBox != null) {
            this.boundingBox = source.boundingBox.copy();
        }
        // 复制边界�?        if (source.boundingSphere != null) {
            this.boundingSphere = source.boundingSphere.copy();
        }
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof BufferGeometry) {
            this.copy((BufferGeometry) source);
        }
        super.copy(source, recursive);
    }

    public static class Group {
        public int start;
        public int count;
        public int materialIndex;

        public Group() {
            this(0, 0, 0);
        }

        public Group(int start, int count, int materialIndex) {
            this.start = start;
            this.count = count;
            this.materialIndex = materialIndex;
        }
    }

    public static class BufferAttribute {
        public float[] array;
        public int itemSize;
        public boolean normalized;

        public BufferAttribute(float[] array, int itemSize) {
            this(array, itemSize, false);
        }

        public BufferAttribute(float[] array, int itemSize, boolean normalized) {
            this.array = array;
            this.itemSize = itemSize;
            this.normalized = normalized;
        }

        public int count() {
            return array.length / itemSize;
        }

        public BufferAttribute copy() {
            float[] newArray = new float[array.length];
            System.arraycopy(array, 0, newArray, 0, array.length);
            return new BufferAttribute(newArray, itemSize, normalized);
        }
    }

    public static class Box3 {
        public Box3 copy() {
            return new Box3();
        }
    }

    public static class Sphere {
        public Sphere copy() {
            return new Sphere();
        }
    }
}
