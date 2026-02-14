/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector2;

/**
 * A curve representing a 2D line segment.
 */
public class LineCurve extends Curve {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isLineCurve = true;

    /**
     * The start point.
     */
    public Vector2 v1;

    /**
     * The end point.
     */
    public Vector2 v2;

    /**
     * Constructs a new line curve.
     *
     * @param v1 The start point.
     * @param v2 The end point.
     */
    public LineCurve(Vector2 v1, Vector2 v2) {
        super();
        this.type = "LineCurve";
        this.v1 = v1;
        this.v2 = v2;
    }

    /**
     * Returns a point on the line.
     *
     * @param t A interpolation factor representing a position on the line. Must be in the range `[0,1]`.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The position on the line.
     */
    @Override
    public Object getPoint(float t, Object optionalTarget) {
        Vector2 point = optionalTarget instanceof Vector2 ? (Vector2) optionalTarget : new Vector2();

        if (t == 1) {
            point.copy(this.v2);
        } else {
            point.copy(this.v2).sub(this.v1);
            point.multiplyScalar(t).add(this.v1);
        }

        return point;
    }

    /**
     * Line curve is linear, so we can overwrite default getPointAt
     *
     * @param u A interpolation factor representing a position on the line. Must be in the range `[0,1]`.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The position on the line.
     */
    @Override
    public Object getPointAt(float u, Object optionalTarget) {
        return this.getPoint(u, optionalTarget);
    }

    /**
     * Returns a unit vector tangent for the given interpolation factor.
     *
     * @param t The interpolation factor.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The tangent vector.
     */
    @Override
    public Object getTangent(float t, Object optionalTarget) {
        Vector2 tangent = optionalTarget instanceof Vector2 ? (Vector2) optionalTarget : new Vector2();
        return tangent.subVectors(this.v2, this.v1).normalize();
    }

    /**
     * Same as {@link Curve#getTangent} but with equidistant samples.
     *
     * @param u The interpolation factor.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The tangent vector.
     */
    @Override
    public Object getTangentAt(float u, Object optionalTarget) {
        return this.getTangent(u, optionalTarget);
    }

    @Override
    public LineCurve clone() {
        return new LineCurve(this.v1.clone(), this.v2.clone());
    }

    @Override
    public Curve copy(Curve source) {
        super.copy(source);

        LineCurve lineCurve = (LineCurve) source;
        this.v1.copy(lineCurve.v1);
        this.v2.copy(lineCurve.v2);

        return this;
    }
}
