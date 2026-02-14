/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing cylindrical coordinates. Cylindrical coordinates define a point in 3D space
 * using a radius, azimuth (angle around the y-axis), and height (along the y-axis).
 */
public class Cylindrical {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isCylindrical = true;

    /**
     * The radius, or distance from the y-axis.
     */
    public float radius;

    /**
     * The azimuth, or angle around the y-axis, in radians.
     */
    public float theta;

    /**
     * The height, or distance along the y-axis.
     */
    public float y;

    /**
     * Constructs a new cylindrical coordinate with radius 1, theta 0, and y 0.
     */
    public Cylindrical() {
        this(1, 0, 0);
    }

    /**
     * Constructs a new cylindrical coordinate with the given radius, theta, and y.
     *
     * @param radius The radius.
     * @param theta The azimuth angle in radians.
     * @param y The height.
     */
    public Cylindrical(float radius, float theta, float y) {
        this.radius = radius;
        this.theta = theta;
        this.y = y;
    }

    /**
     * Sets the values of this cylindrical coordinate.
     *
     * @param radius The radius.
     * @param theta The azimuth angle in radians.
     * @param y The height.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical set(float radius, float theta, float y) {
        this.radius = radius;
        this.theta = theta;
        this.y = y;
        return this;
    }

    /**
     * Sets the radius of this cylindrical coordinate.
     *
     * @param radius The radius.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical setRadius(float radius) {
        this.radius = radius;
        return this;
    }

    /**
     * Sets the azimuth angle of this cylindrical coordinate.
     *
     * @param theta The azimuth angle in radians.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical setTheta(float theta) {
        this.theta = theta;
        return this;
    }

    /**
     * Sets the height of this cylindrical coordinate.
     *
     * @param y The height.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical setY(float y) {
        this.y = y;
        return this;
    }

    /**
     * Returns a new cylindrical coordinate with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Cylindrical clone() {
        return new Cylindrical(this.radius, this.theta, this.y);
    }

    /**
     * Copies the values of the given cylindrical coordinate to this instance.
     *
     * @param c The cylindrical coordinate to copy.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical copy(Cylindrical c) {
        this.radius = c.radius;
        this.theta = c.theta;
        this.y = c.y;
        return this;
    }

    /**
     * Sets this cylindrical coordinate from the given vector.
     *
     * @param v The vector.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical setFromVector3(Vector3 v) {
        return this.setFromCartesianCoords(v.x, v.y, v.z);
    }

    /**
     * Sets this cylindrical coordinate from the given Cartesian coordinates.
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @param z The z coordinate.
     * @return A reference to this cylindrical coordinate.
     */
    public Cylindrical setFromCartesianCoords(float x, float y, float z) {
        this.radius = (float) Math.sqrt(x * x + z * z);
        this.theta = (float) Math.atan2(x, z);
        this.y = y;

        return this;
    }
}
