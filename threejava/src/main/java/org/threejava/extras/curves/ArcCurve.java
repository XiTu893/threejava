/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

public class ArcCurve extends EllipseCurve {

    public boolean isArcCurve = true;
    public String type = "ArcCurve";

    public ArcCurve() {
        this(0, 0, 1, 0, Math.PI * 2, false);
    }

    public ArcCurve(double aX, double aY, double aRadius, double aStartAngle, double aEndAngle, boolean aClockwise) {
        super(aX, aY, aRadius, aRadius, aStartAngle, aEndAngle, aClockwise, 0);
    }
}
