/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.math.Vector3;

import java.util.ArrayList;
import java.util.List;

public class TetrahedronGeometry extends PolyhedronGeometry {

    public boolean isTetrahedronGeometry = true;

    private static final List<Vector3> vertices = new ArrayList<>();
    private static final List<Integer> indices = new ArrayList<>();

    static {
        // 四面体顶�?        vertices.add(new Vector3(1, 1, 1));
        vertices.add(new Vector3(-1, -1, 1));
        vertices.add(new Vector3(-1, 1, -1));
        vertices.add(new Vector3(1, -1, -1));

        // 四面体索�?        indices.add(0); indices.add(1); indices.add(2);
        indices.add(0); indices.add(2); indices.add(3);
        indices.add(0); indices.add(3); indices.add(1);
        indices.add(1); indices.add(3); indices.add(2);
    }

    public TetrahedronGeometry() {
        this(1, 0);
    }

    public TetrahedronGeometry(double radius) {
        this(radius, 0);
    }

    public TetrahedronGeometry(double radius, int detail) {
        super(vertices, indices, radius, detail);
        type = "TetrahedronGeometry";
    }

    public TetrahedronGeometry copy(TetrahedronGeometry source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof TetrahedronGeometry) {
            this.copy((TetrahedronGeometry) source);
        }
        super.copy(source, recursive);
    }
}
