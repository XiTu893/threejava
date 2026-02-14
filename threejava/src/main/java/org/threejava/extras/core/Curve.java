/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.core;

import org.threejava.math.MathUtils;
import org.threejava.math.Vector2;
import org.threejava.math.Vector3;
import org.threejava.math.Matrix4;

import java.util.ArrayList;
import java.util.List;

/**
 * An abstract base class for creating an analytic curve object that contains methods
 * for interpolation.
 */
public abstract class Curve {

    /**
     * The type property is used for detecting the object type
     * in context of serialization/deserialization.
     */
    public String type;

    /**
     * This value determines the amount of divisions when calculating the
     * cumulative segment lengths of a curve via {@link Curve#getLengths}. To ensure
     * precision when using methods like {@link Curve#getSpacedPoints}, it is
     * recommended to increase the value of this property if the curve is very large.
     */
    public int arcLengthDivisions = 200;

    /**
     * Must be set to `true` if the curve parameters have changed.
     */
    public boolean needsUpdate = false;

    /**
     * An internal cache that holds precomputed curve length values.
     */
    protected List<Float> cacheArcLengths = null;

    /**
     * Constructs a new curve.
     */
    public Curve() {
        this.type = "Curve";
    }

    /**
     * This method returns a vector in 2D or 3D space (depending on the curve definition)
     * for the given interpolation factor.
     *
     * @param t A interpolation factor representing a position on the curve. Must be in the range `[0,1]`.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The position on the curve. It can be a 2D or 3D vector depending on the curve definition.
     */
    public abstract Object getPoint(float t, Object optionalTarget);

    /**
     * This method returns a vector in 2D or 3D space (depending on the curve definition)
     * for the given interpolation factor. Unlike {@link Curve#getPoint}, this method honors the length
     * of the curve which equidistant samples.
     *
     * @param u A interpolation factor representing a position on the curve. Must be in the range `[0,1]`.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The position on the curve. It can be a 2D or 3D vector depending on the curve definition.
     */
    public Object getPointAt(float u, Object optionalTarget) {
        float t = this.getUtoTmapping(u);
        return this.getPoint(t, optionalTarget);
    }

    /**
     * This method samples the curve via {@link Curve#getPoint} and returns an array of points representing
     * the curve shape.
     *
     * @param divisions The number of divisions.
     * @return An array holding the sampled curve values. The number of points is `divisions + 1`.
     */
    public List<Object> getPoints(int divisions) {
        List<Object> points = new ArrayList<>();

        for (int d = 0; d <= divisions; d++) {
            points.add(this.getPoint(d / (float) divisions));
        }

        return points;
    }

    /**
     * This method samples the curve via {@link Curve#getPointAt} and returns an array of points representing
     * the curve shape. Unlike {@link Curve#getPoints}, this method returns equi-spaced points across the entire
     * curve.
     *
     * @param divisions The number of divisions.
     * @return An array holding the sampled curve values. The number of points is `divisions + 1`.
     */
    public List<Object> getSpacedPoints(int divisions) {
        List<Object> points = new ArrayList<>();

        for (int d = 0; d <= divisions; d++) {
            points.add(this.getPointAt(d / (float) divisions));
        }

        return points;
    }

    /**
     * Returns the total arc length of the curve.
     *
     * @return The length of the curve.
     */
    public float getLength() {
        List<Float> lengths = this.getLengths();
        return lengths.get(lengths.size() - 1);
    }

    /**
     * Returns an array of cumulative segment lengths of the curve.
     *
     * @param divisions The number of divisions.
     * @return An array holding the cumulative segment lengths.
     */
    public List<Float> getLengths(int divisions) {
        if (this.cacheArcLengths != null && 
            this.cacheArcLengths.size() == divisions + 1 && 
            !this.needsUpdate) {
            return this.cacheArcLengths;
        }

        this.needsUpdate = false;

        List<Float> cache = new ArrayList<>();
        Object current, last = this.getPoint(0);
        float sum = 0;

        cache.add(0f);

        for (int p = 1; p <= divisions; p++) {
            current = this.getPoint(p / (float) divisions);
            sum += getDistance(last, current);
            cache.add(sum);
            last = current;
        }

        this.cacheArcLengths = cache;
        return cache;
    }

    /**
     * Returns an array of cumulative segment lengths of the curve.
     *
     * @return An array holding the cumulative segment lengths.
     */
    public List<Float> getLengths() {
        return this.getLengths(this.arcLengthDivisions);
    }

    /**
     * Update the cumulative segment distance cache. The method must be called
     * every time curve parameters are changed. If an updated curve is part of a
     * composed curve like {@link CurvePath}, this method must be called on the
     * composed curve, too.
     */
    public void updateArcLengths() {
        this.needsUpdate = true;
        this.cacheArcLengths = null;
        this.getLengths();
    }

    /**
     * Given an interpolation factor in the range `[0,1]`, this method returns an updated
     * interpolation factor in the same range that can be ued to sample equidistant points
     * from a curve.
     *
     * @param u The interpolation factor.
     * @param distance An optional distance on the curve.
     * @return The updated interpolation factor.
     */
    public float getUtoTmapping(float u, Float distance) {
        List<Float> arcLengths = this.getLengths();

        int i = 0;
        int il = arcLengths.size();

        float targetArcLength; // The targeted u distance value to get

        if (distance != null) {
            targetArcLength = distance;
        } else {
            targetArcLength = u * arcLengths.get(il - 1);
        }

        // binary search for the index with largest value smaller than target u distance

        int low = 0, high = il - 1;
        float comparison;

        while (low <= high) {
            i = Math.floorDiv(low + high, 2); // less likely to overflow

            comparison = arcLengths.get(i) - targetArcLength;

            if (comparison < 0) {
                low = i + 1;
            } else if (comparison > 0) {
                high = i - 1;
            } else {
                high = i;
                break;
            }
        }

        i = high;

        if (arcLengths.get(i) == targetArcLength) {
            return i / (float) (il - 1);
        }

        // we could get finer grain at lengths, or use simple interpolation between two points

        float lengthBefore = arcLengths.get(i);
        float lengthAfter = arcLengths.get(i + 1);

        float segmentLength = lengthAfter - lengthBefore;

        // determine where we are between the 'before' and 'after' points

        float segmentFraction = (targetArcLength - lengthBefore) / segmentLength;

        // add that fractional amount to t

        return (i + segmentFraction) / (float) (il - 1);
    }

    /**
     * Returns a unit vector tangent for the given interpolation factor.
     * If the derived curve does not implement its tangent derivation,
     * two points a small delta apart will be used to find its gradient
     * which seems to give a reasonable approximation.
     *
     * @param t The interpolation factor.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The tangent vector.
     */
    public Object getTangent(float t, Object optionalTarget) {
        float delta = 0.0001f;
        float t1 = Math.max(0, t - delta);
        float t2 = Math.min(1, t + delta);

        Object pt1 = this.getPoint(t1);
        Object pt2 = this.getPoint(t2);

        Object tangent;
        if (optionalTarget != null) {
            tangent = optionalTarget;
        } else if (pt1 instanceof Vector2) {
            tangent = new Vector2();
        } else {
            tangent = new Vector3();
        }

        if (tangent instanceof Vector2 && pt1 instanceof Vector2 && pt2 instanceof Vector2) {
            ((Vector2) tangent).copy((Vector2) pt2).sub((Vector2) pt1).normalize();
        } else if (tangent instanceof Vector3 && pt1 instanceof Vector3 && pt2 instanceof Vector3) {
            ((Vector3) tangent).copy((Vector3) pt2).sub((Vector3) pt1).normalize();
        }

        return tangent;
    }

    /**
     * Same as {@link Curve#getTangent} but with equidistant samples.
     *
     * @param u The interpolation factor.
     * @param optionalTarget The optional target vector the result is written to.
     * @return The tangent vector.
     */
    public Object getTangentAt(float u, Object optionalTarget) {
        float t = this.getUtoTmapping(u);
        return this.getTangent(t, optionalTarget);
    }

    /**
     * Returns a new curve with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public abstract Curve clone();

    /**
     * Copies the values of the given curve to this instance.
     *
     * @param source The curve to copy.
     * @return A reference to this curve.
     */
    public Curve copy(Curve source) {
        this.arcLengthDivisions = source.arcLengthDivisions;
        return this;
    }

    // Helper method to calculate distance between two points
    private float getDistance(Object a, Object b) {
        if (a instanceof Vector2 && b instanceof Vector2) {
            return ((Vector2) a).distanceTo((Vector2) b);
        } else if (a instanceof Vector3 && b instanceof Vector3) {
            return ((Vector3) a).distanceTo((Vector3) b);
        }
        return 0;
    }

    /**
     * This method returns a vector in 2D or 3D space (depending on the curve definition)
     * for the given interpolation factor.
     *
     * @param t A interpolation factor representing a position on the curve. Must be in the range `[0,1]`.
     * @return The position on the curve. It can be a 2D or 3D vector depending on the curve definition.
     */
    public Object getPoint(float t) {
        return this.getPoint(t, null);
    }
}
