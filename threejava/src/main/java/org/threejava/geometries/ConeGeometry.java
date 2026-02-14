/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.MathUtils;

public class ConeGeometry extends CylinderGeometry {

    public boolean isConeGeometry = true;

    public ConeGeometry() {
        this(1, 1);
    }

    public ConeGeometry(double radius, double height) {
        this(radius, height, 8, 1, false);
    }

    public ConeGeometry(double radius, double height, int radialSegments, int heightSegments, boolean openEnded) {
        this(radius, height, radialSegments, heightSegments, openEnded, 0, Math.PI * 2);
    }

    public ConeGeometry(double radius, double height, int radialSegments, int heightSegments, boolean openEnded, double thetaStart, double thetaLength) {
        super(0, radius, height, radialSegments, heightSegments, openEnded, thetaStart, thetaLength);
        type = "ConeGeometry";
    }

    public ConeGeometry copy(ConeGeometry source) {
        super.copy(source);
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof ConeGeometry) {
            this.copy((ConeGeometry) source);
        }
        super.copy(source, recursive);
    }
}
