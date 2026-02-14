/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector3;

public class QuadraticBezierCurve3 extends Curve {

    public boolean isQuadraticBezierCurve3 = true;
    public String type = "QuadraticBezierCurve3";

    public Vector3 v0;
    public Vector3 v1;
    public Vector3 v2;

    public QuadraticBezierCurve3() {
        this(new Vector3(), new Vector3(), new Vector3());
    }

    public QuadraticBezierCurve3(Vector3 v0, Vector3 v1, Vector3 v2) {
        super();
        this.v0 = v0;
        this.v1 = v1;
        this.v2 = v2;
    }

    @Override
    public Vector3 getPoint(double t, Vector3 optionalTarget) {
        Vector3 point = optionalTarget != null ? optionalTarget : new Vector3();

        double x = quadraticBezier(t, v0.x, v1.x, v2.x);
        double y = quadraticBezier(t, v0.y, v1.y, v2.y);
        double z = quadraticBezier(t, v0.z, v1.z, v2.z);

        point.set(x, y, z);
        return point;
    }

    private double quadraticBezier(double t, double p0, double p1, double p2) {
        double k = 1 - t;
        return k * k * p0 + 2 * k * t * p1 + t * t * p2;
    }

    public QuadraticBezierCurve3 copy(QuadraticBezierCurve3 source) {
        super.copy(source);

        this.v0.copy(source.v0);
        this.v1.copy(source.v1);
        this.v2.copy(source.v2);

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
