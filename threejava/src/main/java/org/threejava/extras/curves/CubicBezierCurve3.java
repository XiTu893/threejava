/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector3;

public class CubicBezierCurve3 extends Curve {

    public boolean isCubicBezierCurve3 = true;
    public String type = "CubicBezierCurve3";

    public Vector3 v0;
    public Vector3 v1;
    public Vector3 v2;
    public Vector3 v3;

    public CubicBezierCurve3() {
        this(new Vector3(), new Vector3(), new Vector3(), new Vector3());
    }

    public CubicBezierCurve3(Vector3 v0, Vector3 v1, Vector3 v2, Vector3 v3) {
        super();
        this.v0 = v0;
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    @Override
    public Vector3 getPoint(double t, Vector3 optionalTarget) {
        Vector3 point = optionalTarget != null ? optionalTarget : new Vector3();

        double x = cubicBezier(t, v0.x, v1.x, v2.x, v3.x);
        double y = cubicBezier(t, v0.y, v1.y, v2.y, v3.y);
        double z = cubicBezier(t, v0.z, v1.z, v2.z, v3.z);

        point.set(x, y, z);
        return point;
    }

    private double cubicBezier(double t, double p0, double p1, double p2, double p3) {
        double k = 1 - t;
        return k * k * k * p0 + 3 * k * k * t * p1 + 3 * k * t * t * p2 + t * t * t * p3;
    }

    public CubicBezierCurve3 copy(CubicBezierCurve3 source) {
        super.copy(source);

        this.v0.copy(source.v0);
        this.v1.copy(source.v1);
        this.v2.copy(source.v2);
        this.v3.copy(source.v3);

        return this;
    }

    @Override
    public Object toJSON() {
        Object data = super.toJSON();
        // 实现toJSON方法
        return data;
    }

    @Override
    public Curve fromJSON(Object json) {
        super.fromJSON(json);
        // 实现fromJSON方法
        return this;
    }
}
