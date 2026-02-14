/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector2;

public class QuadraticBezierCurve extends Curve {

    public boolean isQuadraticBezierCurve = true;
    public String type = "QuadraticBezierCurve";

    public Vector2 v0;
    public Vector2 v1;
    public Vector2 v2;

    public QuadraticBezierCurve() {
        this(new Vector2(), new Vector2(), new Vector2());
    }

    public QuadraticBezierCurve(Vector2 v0, Vector2 v1, Vector2 v2) {
        super();
        this.v0 = v0;
        this.v1 = v1;
        this.v2 = v2;
    }

    @Override
    public Vector2 getPoint(double t, Vector2 optionalTarget) {
        Vector2 point = optionalTarget != null ? optionalTarget : new Vector2();

        double x = quadraticBezier(t, v0.x, v1.x, v2.x);
        double y = quadraticBezier(t, v0.y, v1.y, v2.y);

        point.set(x, y);
        return point;
    }

    private double quadraticBezier(double t, double p0, double p1, double p2) {
        double k = 1 - t;
        return k * k * p0 + 2 * k * t * p1 + t * t * p2;
    }

    public QuadraticBezierCurve copy(QuadraticBezierCurve source) {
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
