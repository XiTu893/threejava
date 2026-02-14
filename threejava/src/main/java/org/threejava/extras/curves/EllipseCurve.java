/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector2;

public class EllipseCurve extends Curve {

    public boolean isEllipseCurve = true;
    public String type = "EllipseCurve";

    public double aX;
    public double aY;
    public double xRadius;
    public double yRadius;
    public double aStartAngle;
    public double aEndAngle;
    public boolean aClockwise;
    public double aRotation;

    public EllipseCurve() {
        this(0, 0, 1, 1, 0, Math.PI * 2, false, 0);
    }

    public EllipseCurve(double aX, double aY, double xRadius, double yRadius, double aStartAngle, double aEndAngle, boolean aClockwise, double aRotation) {
        super();
        this.aX = aX;
        this.aY = aY;
        this.xRadius = xRadius;
        this.yRadius = yRadius;
        this.aStartAngle = aStartAngle;
        this.aEndAngle = aEndAngle;
        this.aClockwise = aClockwise;
        this.aRotation = aRotation;
    }

    @Override
    public Vector2 getPoint(double t, Vector2 optionalTarget) {
        Vector2 point = optionalTarget != null ? optionalTarget : new Vector2();

        final double twoPi = Math.PI * 2;
        double deltaAngle = this.aEndAngle - this.aStartAngle;
        final boolean samePoints = Math.abs(deltaAngle) < Double.MIN_VALUE;

        while (deltaAngle < 0) deltaAngle += twoPi;
        while (deltaAngle > twoPi) deltaAngle -= twoPi;

        if (deltaAngle < Double.MIN_VALUE) {
            if (samePoints) {
                deltaAngle = 0;
            } else {
                deltaAngle = twoPi;
            }
        }

        if (this.aClockwise && !samePoints) {
            if (deltaAngle == twoPi) {
                deltaAngle = -twoPi;
            } else {
                deltaAngle = deltaAngle - twoPi;
            }
        }

        double angle = this.aStartAngle + t * deltaAngle;
        double x = this.aX + this.xRadius * Math.cos(angle);
        double y = this.aY + this.yRadius * Math.sin(angle);

        if (this.aRotation != 0) {
            double cos = Math.cos(this.aRotation);
            double sin = Math.sin(this.aRotation);

            double tx = x - this.aX;
            double ty = y - this.aY;

            x = tx * cos - ty * sin + this.aX;
            y = tx * sin + ty * cos + this.aY;
        }

        point.set(x, y);
        return point;
    }

    public EllipseCurve copy(EllipseCurve source) {
        super.copy(source);

        this.aX = source.aX;
        this.aY = source.aY;

        this.xRadius = source.xRadius;
        this.yRadius = source.yRadius;

        this.aStartAngle = source.aStartAngle;
        this.aEndAngle = source.aEndAngle;

        this.aClockwise = source.aClockwise;

        this.aRotation = source.aRotation;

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
