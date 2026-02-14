/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector3;

public class LineCurve3 extends Curve {

    public boolean isLineCurve3 = true;
    public String type = "LineCurve3";

    public Vector3 v1;
    public Vector3 v2;

    public LineCurve3() {
        this(new Vector3(), new Vector3());
    }

    public LineCurve3(Vector3 v1, Vector3 v2) {
        super();
        this.v1 = v1;
        this.v2 = v2;
    }

    @Override
    public Vector3 getPoint(double t, Vector3 optionalTarget) {
        Vector3 point = optionalTarget != null ? optionalTarget : new Vector3();

        if (t == 1) {
            point.copy(this.v2);
        } else {
            point.copy(this.v2).sub(this.v1);
            point.multiplyScalar(t).add(this.v1);
        }

        return point;
    }

    @Override
    public Vector3 getPointAt(double u, Vector3 optionalTarget) {
        return this.getPoint(u, optionalTarget);
    }

    public Vector3 getTangent(double t, Vector3 optionalTarget) {
        Vector3 tangent = optionalTarget != null ? optionalTarget : new Vector3();
        return tangent.subVectors(this.v2, this.v1).normalize();
    }

    @Override
    public Vector3 getTangentAt(double u, Vector3 optionalTarget) {
        return this.getTangent(u, optionalTarget);
    }

    public LineCurve3 copy(LineCurve3 source) {
        super.copy(source);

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
