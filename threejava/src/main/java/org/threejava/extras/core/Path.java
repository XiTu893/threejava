/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.core;

import org.threejava.math.Vector2;

/**
 * A 2D path representation. The class provides methods for creating paths
 * and contours of 2D shapes similar to the 2D Canvas API.
 */
public class Path extends CurvePath {

    /**
     * The current offset of the path. Any new curve added will start here.
     */
    public Vector2 currentPoint;

    /**
     * Constructs a new path.
     */
    public Path() {
        super();
        this.type = "Path";
        this.currentPoint = new Vector2();
    }

    /**
     * Constructs a new path from the given list of points.
     *
     * @param points An array of 2D points defining the path.
     */
    public Path(Vector2[] points) {
        this();
        this.setFromPoints(points);
    }

    /**
     * Creates a path from the given list of points. The points are added
     * to the path as instances of {@link LineCurve}.
     *
     * @param points An array of 2D points.
     * @return A reference to this path.
     */
    public Path setFromPoints(Vector2[] points) {
        if (points.length > 0) {
            this.moveTo(points[0].x, points[0].y);

            for (int i = 1; i < points.length; i++) {
                this.lineTo(points[i].x, points[i].y);
            }
        }

        return this;
    }

    /**
     * Moves {@link Path#currentPoint} to the given point.
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @return A reference to this path.
     */
    public Path moveTo(float x, float y) {
        this.currentPoint.set(x, y);
        return this;
    }

    /**
     * Adds an instance of {@link LineCurve} to the path by connecting
     * the current point with the given one.
     *
     * @param x The x coordinate of the end point.
     * @param y The y coordinate of the end point.
     * @return A reference to this path.
     */
    public Path lineTo(float x, float y) {
        LineCurve curve = new LineCurve(this.currentPoint.clone(), new Vector2(x, y));
        this.curves.add(curve);
        this.currentPoint.set(x, y);
        return this;
    }

    /**
     * Adds an instance of {@link QuadraticBezierCurve} to the path by connecting
     * the current point with the given one.
     *
     * @param aCPx The x coordinate of the control point.
     * @param aCPy The y coordinate of the control point.
     * @param aX The x coordinate of the end point.
     * @param aY The y coordinate of the end point.
     * @return A reference to this path.
     */
    public Path quadraticCurveTo(float aCPx, float aCPy, float aX, float aY) {
        QuadraticBezierCurve curve = new QuadraticBezierCurve(
            this.currentPoint.clone(),
            new Vector2(aCPx, aCPy),
            new Vector2(aX, aY)
        );
        this.curves.add(curve);
        this.currentPoint.set(aX, aY);
        return this;
    }

    /**
     * Adds an instance of {@link CubicBezierCurve} to the path by connecting
     * the current point with the given one.
     *
     * @param aCP1x The x coordinate of the first control point.
     * @param aCP1y The y coordinate of the first control point.
     * @param aCP2x The x coordinate of the second control point.
     * @param aCP2y The y coordinate of the second control point.
     * @param aX The x coordinate of the end point.
     * @param aY The y coordinate of the end point.
     * @return A reference to this path.
     */
    public Path bezierCurveTo(float aCP1x, float aCP1y, float aCP2x, float aCP2y, float aX, float aY) {
        CubicBezierCurve curve = new CubicBezierCurve(
            this.currentPoint.clone(),
            new Vector2(aCP1x, aCP1y),
            new Vector2(aCP2x, aCP2y),
            new Vector2(aX, aY)
        );
        this.curves.add(curve);
        this.currentPoint.set(aX, aY);
        return this;
    }

    /**
     * Adds an instance of {@link SplineCurve} to the path by connecting
     * the current point with the given list of points.
     *
     * @param pts An array of points in 2D space.
     * @return A reference to this path.
     */
    public Path splineThru(Vector2[] pts) {
        Vector2[] npts = new Vector2[pts.length + 1];
        npts[0] = this.currentPoint.clone();
        System.arraycopy(pts, 0, npts, 1, pts.length);

        SplineCurve curve = new SplineCurve(npts);
        this.curves.add(curve);
        this.currentPoint.copy(pts[pts.length - 1]);

        return this;
    }

    /**
     * Adds an arc as an instance of {@link EllipseCurve} to the path, positioned relative
     * to the current point.
     *
     * @param aX The x coordinate of the center of the arc offsetted from the previous curve.
     * @param aY The y coordinate of the center of the arc offsetted from the previous curve.
     * @param aRadius The radius of the arc.
     * @param aStartAngle The start angle in radians.
     * @param aEndAngle The end angle in radians.
     * @param aClockwise Whether to sweep the arc clockwise or not.
     * @return A reference to this path.
     */
    public Path arc(float aX, float aY, float aRadius, float aStartAngle, float aEndAngle, boolean aClockwise) {
        float x0 = this.currentPoint.x;
        float y0 = this.currentPoint.y;

        this.absarc(aX + x0, aY + y0, aRadius, aStartAngle, aEndAngle, aClockwise);

        return this;
    }

    /**
     * Adds an absolutely positioned arc as an instance of {@link EllipseCurve} to the path.
     *
     * @param aX The x coordinate of the center of the arc.
     * @param aY The y coordinate of the center of the arc.
     * @param aRadius The radius of the arc.
     * @param aStartAngle The start angle in radians.
     * @param aEndAngle The end angle in radians.
     * @param aClockwise Whether to sweep the arc clockwise or not.
     * @return A reference to this path.
     */
    public Path absarc(float aX, float aY, float aRadius, float aStartAngle, float aEndAngle, boolean aClockwise) {
        this.absellipse(aX, aY, aRadius, aRadius, aStartAngle, aEndAngle, aClockwise);

        return this;
    }

    /**
     * Adds an ellipse as an instance of {@link EllipseCurve} to the path, positioned relative
     * to the current point
     *
     * @param aX The x coordinate of the center of the ellipse offsetted from the previous curve.
     * @param aY The y coordinate of the center of the ellipse offsetted from the previous curve.
     * @param xRadius The radius of the ellipse in the x axis.
     * @param yRadius The radius of the ellipse in the y axis.
     * @param aStartAngle The start angle in radians.
     * @param aEndAngle The end angle in radians.
     * @param aClockwise Whether to sweep the ellipse clockwise or not.
     * @param aRotation The rotation angle of the ellipse in radians, counterclockwise from the positive X axis.
     * @return A reference to this path.
     */
    public Path ellipse(float aX, float aY, float xRadius, float yRadius, float aStartAngle, float aEndAngle, boolean aClockwise, float aRotation) {
        float x0 = this.currentPoint.x;
        float y0 = this.currentPoint.y;

        this.absellipse(aX + x0, aY + y0, xRadius, yRadius, aStartAngle, aEndAngle, aClockwise, aRotation);

        return this;
    }

    /**
     * Adds an absolutely positioned ellipse as an instance of {@link EllipseCurve} to the path.
     *
     * @param aX The x coordinate of the absolute center of the ellipse.
     * @param aY The y coordinate of the absolute center of the ellipse.
     * @param xRadius The radius of the ellipse in the x axis.
     * @param yRadius The radius of the ellipse in the y axis.
     * @param aStartAngle The start angle in radians.
     * @param aEndAngle The end angle in radians.
     * @param aClockwise Whether to sweep the ellipse clockwise or not.
     * @param aRotation The rotation angle of the ellipse in radians, counterclockwise from the positive X axis.
     * @return A reference to this path.
     */
    public Path absellipse(float aX, float aY, float xRadius, float yRadius, float aStartAngle, float aEndAngle, boolean aClockwise, float aRotation) {
        EllipseCurve curve = new EllipseCurve(aX, aY, xRadius, yRadius, aStartAngle, aEndAngle, aClockwise, aRotation);

        if (this.curves.size() > 0) {
            // if a previous curve is present, attempt to join
            Vector2 firstPoint = (Vector2) curve.getPoint(0);

            if (!firstPoint.equals(this.currentPoint)) {
                this.lineTo(firstPoint.x, firstPoint.y);
            }
        }

        this.curves.add(curve);

        Vector2 lastPoint = (Vector2) curve.getPoint(1);
        this.currentPoint.copy(lastPoint);

        return this;
    }

    @Override
    public Path clone() {
        Path path = new Path();
        path.copy(this);
        return path;
    }

    @Override
    public Curve copy(Curve source) {
        super.copy(source);

        Path path = (Path) source;
        this.currentPoint.copy(path.currentPoint);

        return this;
    }
}
