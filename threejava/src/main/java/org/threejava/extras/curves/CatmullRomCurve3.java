/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.curves;

import org.threejava.extras.core.Curve;
import org.threejava.math.Vector3;
import java.util.ArrayList;
import java.util.List;

public class CatmullRomCurve3 extends Curve {

    public boolean isCatmullRomCurve3 = true;
    public String type = "CatmullRomCurve3";

    public List<Vector3> points;
    public boolean closed;
    public String curveType;
    public double tension;

    private final Vector3 tmp = new Vector3();
    private final CubicPoly px = new CubicPoly();
    private final CubicPoly py = new CubicPoly();
    private final CubicPoly pz = new CubicPoly();

    public CatmullRomCurve3() {
        this(new ArrayList<>(), false, "centripetal", 0.5);
    }

    public CatmullRomCurve3(List<Vector3> points, boolean closed, String curveType, double tension) {
        super();
        this.points = points;
        this.closed = closed;
        this.curveType = curveType;
        this.tension = tension;
    }

    @Override
    public Vector3 getPoint(double t, Vector3 optionalTarget) {
        Vector3 point = optionalTarget != null ? optionalTarget : new Vector3();

        int l = points.size();
        double p = (l - (closed ? 0 : 1)) * t;
        int intPoint = (int) Math.floor(p);
        double weight = p - intPoint;

        if (closed) {
            intPoint += intPoint > 0 ? 0 : (Math.floor(Math.abs(intPoint) / l) + 1) * l;
        } else if (weight == 0 && intPoint == l - 1) {
            intPoint = l - 2;
            weight = 1;
        }

        Vector3 p0, p3; // 4 points (p1 & p2 defined below)

        if (closed || intPoint > 0) {
            p0 = points.get((intPoint - 1) % l);
        } else {
            // extrapolate first point
            tmp.subVectors(points.get(0), points.get(1)).add(points.get(0));
            p0 = tmp;
        }

        Vector3 p1 = points.get(intPoint % l);
        Vector3 p2 = points.get((intPoint + 1) % l);

        if (closed || intPoint + 2 < l) {
            p3 = points.get((intPoint + 2) % l);
        } else {
            // extrapolate last point
            tmp.subVectors(points.get(l - 1), points.get(l - 2)).add(points.get(l - 1));
            p3 = tmp;
        }

        if (curveType.equals("centripetal") || curveType.equals("chordal")) {
            // init Centripetal / Chordal Catmull-Rom
            double pow = curveType.equals("chordal") ? 0.5 : 0.25;
            double dt0 = Math.pow(p0.distanceToSquared(p1), pow);
            double dt1 = Math.pow(p1.distanceToSquared(p2), pow);
            double dt2 = Math.pow(p2.distanceToSquared(p3), pow);

            // safety check for repeated points
            if (dt1 < 1e-4) dt1 = 1.0;
            if (dt0 < 1e-4) dt0 = dt1;
            if (dt2 < 1e-4) dt2 = dt1;

            px.initNonuniformCatmullRom(p0.x, p1.x, p2.x, p3.x, dt0, dt1, dt2);
            py.initNonuniformCatmullRom(p0.y, p1.y, p2.y, p3.y, dt0, dt1, dt2);
            pz.initNonuniformCatmullRom(p0.z, p1.z, p2.z, p3.z, dt0, dt1, dt2);

        } else if (curveType.equals("catmullrom")) {

            px.initCatmullRom(p0.x, p1.x, p2.x, p3.x, tension);
            py.initCatmullRom(p0.y, p1.y, p2.y, p3.y, tension);
            pz.initCatmullRom(p0.z, p1.z, p2.z, p3.z, tension);

        }

        point.set(
            px.calc(weight),
            py.calc(weight),
            pz.calc(weight)
        );

        return point;
    }

    public CatmullRomCurve3 copy(CatmullRomCurve3 source) {
        super.copy(source);

        this.points = new ArrayList<>();
        for (Vector3 point : source.points) {
            this.points.add(point.clone());
        }

        this.closed = source.closed;
        this.curveType = source.curveType;
        this.tension = source.tension;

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

    private static class CubicPoly {

        private double c0, c1, c2, c3;

        public void initCatmullRom(double x0, double x1, double x2, double x3, double tension) {
            init(x1, x2, tension * (x2 - x0), tension * (x3 - x1));
        }

        public void initNonuniformCatmullRom(double x0, double x1, double x2, double x3, double dt0, double dt1, double dt2) {
            // compute tangents when parameterized in [t1,t2]
            double t1 = (x1 - x0) / dt0 - (x2 - x0) / (dt0 + dt1) + (x2 - x1) / dt1;
            double t2 = (x2 - x1) / dt1 - (x3 - x1) / (dt1 + dt2) + (x3 - x2) / dt2;

            // rescale tangents for parametrization in [0,1]
            t1 *= dt1;
            t2 *= dt1;

            init(x1, x2, t1, t2);
        }

        private void init(double x0, double x1, double t0, double t1) {
            c0 = x0;
            c1 = t0;
            c2 = -3 * x0 + 3 * x1 - 2 * t0 - t1;
            c3 = 2 * x0 - 2 * x1 + t0 + t1;
        }

        public double calc(double t) {
            double t2 = t * t;
            double t3 = t2 * t;
            return c0 + c1 * t + c2 * t2 + c3 * t3;
        }

    }
}
