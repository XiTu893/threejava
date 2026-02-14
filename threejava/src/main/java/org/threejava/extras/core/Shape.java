/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.extras.core;

import org.threejava.math.MathUtils;
import org.threejava.math.Vector2;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines an arbitrary 2d shape plane using paths with optional holes. It
 * can be used with {@link ExtrudeGeometry}, {@link ShapeGeometry}, to get
 * points, or to get triangulated faces.
 */
public class Shape extends Path {

    /**
     * The UUID of the shape.
     */
    public final String uuid;

    /**
     * Defines the holes in the shape. Hole definitions must use the
     * opposite winding order (CW/CCW) than the outer shape.
     */
    public List<Path> holes;

    /**
     * Constructs a new shape.
     */
    public Shape() {
        super();
        this.uuid = MathUtils.generateUUID();
        this.type = "Shape";
        this.holes = new ArrayList<>();
    }

    /**
     * Constructs a new shape from the given list of points.
     *
     * @param points An array of 2D points defining the shape.
     */
    public Shape(Vector2[] points) {
        super(points);
        this.uuid = MathUtils.generateUUID();
        this.type = "Shape";
        this.holes = new ArrayList<>();
    }

    /**
     * Returns an array representing each contour of the holes
     * as a list of 2D points.
     *
     * @param divisions The fineness of the result.
     * @return The holes as a series of 2D points.
     */
    public List<List<Vector2>> getPointsHoles(int divisions) {
        List<List<Vector2>> holesPts = new ArrayList<>();

        for (Path hole : this.holes) {
            List<Object> points = hole.getPoints(divisions);
            List<Vector2> vector2Points = new ArrayList<>();
            for (Object point : points) {
                if (point instanceof Vector2) {
                    vector2Points.add((Vector2) point);
                }
            }
            holesPts.add(vector2Points);
        }

        return holesPts;
    }

    /**
     * Returns an object that holds contour data for the shape and its holes as
     * arrays of 2D points.
     *
     * @param divisions The fineness of the result.
     * @return An object with contour data.
     */
    public ShapePointsData extractPoints(int divisions) {
        List<Object> shapePoints = this.getPoints(divisions);
        List<Vector2> shapeVector2Points = new ArrayList<>();
        for (Object point : shapePoints) {
            if (point instanceof Vector2) {
                shapeVector2Points.add((Vector2) point);
            }
        }

        return new ShapePointsData(shapeVector2Points, this.getPointsHoles(divisions));
    }

    @Override
    public Shape clone() {
        Shape shape = new Shape();
        shape.copy(this);
        return shape;
    }

    @Override
    public Curve copy(Curve source) {
        super.copy(source);

        Shape shape = (Shape) source;
        this.holes = new ArrayList<>();

        for (Path hole : shape.holes) {
            this.holes.add(hole.clone());
        }

        return this;
    }

    /**
     * Data class holding contour data for a shape and its holes.
     */
    public static class ShapePointsData {
        public List<Vector2> shape;
        public List<List<Vector2>> holes;

        public ShapePointsData(List<Vector2> shape, List<List<Vector2>> holes) {
            this.shape = shape;
            this.holes = holes;
        }
    }
}
