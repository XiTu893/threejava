/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.math.Vector3;

import java.util.ArrayList;
import java.util.List;

public class IcosahedronGeometry extends PolyhedronGeometry {

    public boolean isIcosahedronGeometry = true;

    private static final List<Vector3> vertices = new ArrayList<>();
    private static final List<Integer> indices = new ArrayList<>();

    static {
        double t = (1 + Math.sqrt(5)) / 2;

        // 二十面体顶点
        vertices.add(new Vector3(-1, t, 0));
        vertices.add(new Vector3(1, t, 0));
        vertices.add(new Vector3(-1, -t, 0));
        vertices.add(new Vector3(1, -t, 0));

        vertices.add(new Vector3(0, -1, t));
        vertices.add(new Vector3(0, 1, t));
        vertices.add(new Vector3(0, -1, -t));
        vertices.add(new Vector3(0, 1, -t));

        vertices.add(new Vector3(t, 0, -1));
        vertices.add(new Vector3(t, 0, 1));
        vertices.add(new Vector3(-t, 0, -1));
        vertices.add(new Vector3(-t, 0, 1));

        // 二十面体索引
        indices.add(0); indices.add(11); indices.add(5);
        indices.add(0); indices.add(5); indices.add(1);
        indices.add(0); indices.add(1); indices.add(7);
        indices.add(0); indices.add(7); indices.add(10);
        indices.add(0); indices.add(10); indices.add(11);

        indices.add(1); indices.add(5); indices.add(9);
        indices.add(5); indices.add(11); indices.add(4);
        indices.add(11); indices.add(10); indices.add(2);
        indices.add(10); indices.add(7); indices.add(6);
        indices.add(7); indices.add(1); indices.add(8);

        indices.add(3); indices.add(9); indices.add(4);
        indices.add(3); indices.add(4); indices.add(2);
        indices.add(3); indices.add(2); indices.add(6);
        indices.add(3); indices.add(6); indices.add(8);
        indices.add(3); indices.add(8); indices.add(9);

        indices.add(4); indices.add(9); indices.add(5);
        indices.add(2); indices.add(4); indices.add(11);
        indices.add(6); indices.add(2); indices.add(10);
        indices.add(8); indices.add(6); indices.add(7);
        indices.add(9); indices.add(8); indices.add(1);
    }

    public IcosahedronGeometry() {
        this(1, 0);
    }

    public IcosahedronGeometry(double radius) {
        this(radius, 0);
    }

    public IcosahedronGeometry(double radius, int detail) {
        super(vertices, indices, radius, detail);
        type = "IcosahedronGeometry";
    }

    public IcosahedronGeometry copy(IcosahedronGeometry source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof IcosahedronGeometry) {
            this.copy((IcosahedronGeometry) source);
        }
        super.copy(source, recursive);
    }
}
