/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector2;

public class CubicBezierCurve extends Curve {

    public boolean isCubicBezierCurve = true;
    public String type = "CubicBezierCurve";

    public Vector2 v0;
    public Vector2 v1;
    public Vector2 v2;
    public Vector2 v3;

    public CubicBezierCurve() {
        this(new Vector2(), new Vector2(), new Vector2(), new Vector2());
    }

    public CubicBezierCurve(Vector2 v0, Vector2 v1, Vector2 v2, Vector2 v3) {
        super();
        this.v0 = v0;
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    @Override
    public Vector2 getPoint(double t, Vector2 optionalTarget) {
        Vector2 point = optionalTarget != null ? optionalTarget : new Vector2();

        double x = cubicBezier(t, v0.x, v1.x, v2.x, v3.x);
        double y = cubicBezier(t, v0.y, v1.y, v2.y, v3.y);

        point.set(x, y);
        return point;
    }

    private double cubicBezier(double t, double p0, double p1, double p2, double p3) {
        double k = 1 - t;
        return k * k * k * p0 + 3 * k * k * t * p1 + 3 * k * t * t * p2 + t * t * t * p3;
    }

    public CubicBezierCurve copy(CubicBezierCurve source) {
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
