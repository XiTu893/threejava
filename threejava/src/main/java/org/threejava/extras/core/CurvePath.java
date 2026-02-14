/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.core;

import org.threejava.math.Vector2;
import org.threejava.math.Vector3;

import java.util.ArrayList;
import java.util.List;

/**
 * A base class extending {@link Curve}. `CurvePath` is simply an
 * array of connected curves, but retains the API of a curve.
 */
public class CurvePath extends Curve {

    /**
     * An array of curves defining the path.
     */
    public List<Curve> curves;

    /**
     * Whether the path should automatically be closed
     * by a line curve.
     */
    public boolean autoClose = false;

    /**
     * Constructs a new curve path.
     */
    public CurvePath() {
        super();
        this.type = "CurvePath";
        this.curves = new ArrayList<>();
    }

    /**
     * Adds a curve to this curve path.
     *
     * @param curve The curve to add.
     */
    public void add(Curve curve) {
        this.curves.add(curve);
    }

    /**
     * Adds a line curve to close the path.
     *
     * @return A reference to this curve path.
     */
    public CurvePath closePath() {
        // Add a line curve if start and end of lines are not connected
        Object startPoint = this.curves.get(0).getPoint(0);
        Object endPoint = this.curves.get(this.curves.size() - 1).getPoint(1);

        if (!equals(startPoint, endPoint)) {
            if (startPoint instanceof Vector2) {
                this.curves.add(new LineCurve((Vector2) endPoint, (Vector2) startPoint));
            } else if (startPoint instanceof Vector3) {
                this.curves.add(new LineCurve3((Vector3) endPoint, (Vector3) startPoint));
            }
        }

        return this;
    }

    /**
     * This method returns a vector in 2D or 3D space (depending on the curve definitions)
     * for the given interpolation factor.
     *
     * @param t A interpolation factor representing a position on the curve. Must be in the range `[0,1]`.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The position on the curve. It can be a 2D or 3D vector depending on the curve definition.
     */
    @Override
    public Object getPoint(float t, Object optionalTarget) {
        float d = t * this.getLength();
        List<Float> curveLengths = this.getCurveLengths();
        int i = 0;

        while (i < curveLengths.size()) {
            if (curveLengths.get(i) >= d) {
                float diff = curveLengths.get(i) - d;
                Curve curve = this.curves.get(i);

                float segmentLength = curve.getLength();
                float u = segmentLength == 0 ? 0 : 1 - diff / segmentLength;

                return curve.getPointAt(u, optionalTarget);
            }

            i++;
        }

        return null;
    }

    @Override
    public float getLength() {
        // We cannot use the default THREE.Curve getPoint() with getLength() because in
        // THREE.Curve, getLength() depends on getPoint() but in THREE.CurvePath
        // getPoint() depends on getLength

        List<Float> lens = this.getCurveLengths();
        return lens.get(lens.size() - 1);
    }

    @Override
    public void updateArcLengths() {
        // cacheLengths must be recalculated.

        this.needsUpdate = true;
        this.cacheArcLengths = null;
        this.getCurveLengths();
    }

    /**
     * Returns list of cumulative curve lengths of the defined curves.
     *
     * @return The curve lengths.
     */
    public List<Float> getCurveLengths() {
        // Compute lengths and cache them
        // We cannot overwrite getLengths() because UtoT mapping uses it.
        // We use cache values if curves and cache array are same length

        if (this.cacheArcLengths != null && this.cacheArcLengths.size() == this.curves.size()) {
            return this.cacheArcLengths;
        }

        // Get length of sub-curve
        // Push sums into cached array

        List<Float> lengths = new ArrayList<>();
        float sums = 0;

        for (Curve curve : this.curves) {
            sums += curve.getLength();
            lengths.add(sums);
        }

        this.cacheArcLengths = lengths;

        return lengths;
    }

    @Override
    public List<Object> getSpacedPoints(int divisions) {
        List<Object> points = new ArrayList<>();

        for (int i = 0; i <= divisions; i++) {
            points.add(this.getPoint(i / (float) divisions));
        }

        if (this.autoClose) {
            points.add(points.get(0));
        }

        return points;
    }

    @Override
    public List<Object> getPoints(int divisions) {
        List<Object> points = new ArrayList<>();
        Object last = null;

        for (Curve curve : this.curves) {
            List<Object> pts = curve.getPoints(divisions);

            for (Object point : pts) {
                if (last != null && equals(last, point)) continue; // ensures no consecutive points are duplicates
                points.add(point);
                last = point;
            }
        }

        if (this.autoClose && points.size() > 1 && !equals(points.get(points.size() - 1), points.get(0))) {
            points.add(points.get(0));
        }

        return points;
    }

    @Override
    public CurvePath clone() {
        CurvePath curvePath = new CurvePath();
        curvePath.copy(this);
        return curvePath;
    }

    @Override
    public Curve copy(Curve source) {
        super.copy(source);

        CurvePath curvePath = (CurvePath) source;
        this.curves = new ArrayList<>();

        for (Curve curve : curvePath.curves) {
            this.curves.add(curve.clone());
        }

        this.autoClose = curvePath.autoClose;

        return this;
    }

    // Helper method to check if two points are equal
    private boolean equals(Object a, Object b) {
        if (a instanceof Vector2 && b instanceof Vector2) {
            return ((Vector2) a).equals((Vector2) b);
        } else if (a instanceof Vector3 && b instanceof Vector3) {
            return ((Vector3) a).equals((Vector3) b);
        }
        return false;
    }
}
