/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector2;
import java.util.ArrayList;
import java.util.List;

public class SplineCurve extends Curve {

    public boolean isSplineCurve = true;
    public String type = "SplineCurve";

    public List<Vector2> points;

    public SplineCurve() {
        this(new ArrayList<>());
    }

    public SplineCurve(List<Vector2> points) {
        super();
        this.points = points;
    }

    @Override
    public Vector2 getPoint(double t, Vector2 optionalTarget) {
        Vector2 point = optionalTarget != null ? optionalTarget : new Vector2();

        int numPoints = points.size();
        double p = (numPoints - 1) * t;

        int intPoint = (int) Math.floor(p);
        double weight = p - intPoint;

        Vector2 p0 = points.get(intPoint == 0 ? intPoint : intPoint - 1);
        Vector2 p1 = points.get(intPoint);
        Vector2 p2 = points.get(intPoint > numPoints - 2 ? numPoints - 1 : intPoint + 1);
        Vector2 p3 = points.get(intPoint > numPoints - 3 ? numPoints - 1 : intPoint + 2);

        double x = catmullRom(weight, p0.x, p1.x, p2.x, p3.x);
        double y = catmullRom(weight, p0.y, p1.y, p2.y, p3.y);

        point.set(x, y);
        return point;
    }

    private double catmullRom(double t, double p0, double p1, double p2, double p3) {
        double v0 = (p2 - p0) * 0.5;
        double v1 = (p3 - p1) * 0.5;
        double t2 = t * t;
        double t3 = t * t2;
        return (2 * p1 - 2 * p2 + v0 + v1) * t3 + (-3 * p1 + 3 * p2 - 2 * v0 - v1) * t2 + v0 * t + p1;
    }

    public SplineCurve copy(SplineCurve source) {
        super.copy(source);

        this.points = new ArrayList<>();
        for (Vector2 point : source.points) {
            this.points.add(point.clone());
        }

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
