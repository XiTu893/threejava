/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.math.Vector3;

import java.util.ArrayList;
import java.util.List;

public class OctahedronGeometry extends PolyhedronGeometry {

    public boolean isOctahedronGeometry = true;

    private static final List<Vector3> vertices = new ArrayList<>();
    private static final List<Integer> indices = new ArrayList<>();

    static {
        // 八面体顶�?        vertices.add(new Vector3(1, 0, 0));
        vertices.add(new Vector3(-1, 0, 0));
        vertices.add(new Vector3(0, 1, 0));
        vertices.add(new Vector3(0, -1, 0));
        vertices.add(new Vector3(0, 0, 1));
        vertices.add(new Vector3(0, 0, -1));

        // 八面体索�?        indices.add(0); indices.add(2); indices.add(4);
        indices.add(0); indices.add(4); indices.add(3);
        indices.add(0); indices.add(3); indices.add(5);
        indices.add(0); indices.add(5); indices.add(2);
        indices.add(1); indices.add(2); indices.add(5);
        indices.add(1); indices.add(5); indices.add(3);
        indices.add(1); indices.add(3); indices.add(4);
        indices.add(1); indices.add(4); indices.add(2);
    }

    public OctahedronGeometry() {
        this(1, 0);
    }

    public OctahedronGeometry(double radius) {
        this(radius, 0);
    }

    public OctahedronGeometry(double radius, int detail) {
        super(vertices, indices, radius, detail);
        type = "OctahedronGeometry";
    }

    public OctahedronGeometry copy(OctahedronGeometry source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof OctahedronGeometry) {
            this.copy((OctahedronGeometry) source);
        }
        super.copy(source, recursive);
    }
}
