/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing spherical coordinates. Spherical coordinates define a point in 3D space
 * using a radius, inclination (polar angle), and azimuth (azimuthal angle).
 */
public class Spherical {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isSpherical = true;

    /**
     * The radius, or distance from the origin.
     */
    public float radius;

    /**
     * The inclination, or polar angle, in radians. This is the angle from the positive y-axis.
     */
    public float phi;

    /**
     * The azimuth, or azimuthal angle, in radians. This is the angle from the positive z-axis.
     */
    public float theta;

    /**
     * Constructs a new spherical coordinate with radius 1, phi 0, and theta 0.
     */
    public Spherical() {
        this(1, 0, 0);
    }

    /**
     * Constructs a new spherical coordinate with the given radius, phi, and theta.
     *
     * @param radius The radius.
     * @param phi The inclination angle in radians.
     * @param theta The azimuth angle in radians.
     */
    public Spherical(float radius, float phi, float theta) {
        this.radius = radius;
        this.phi = phi;
        this.theta = theta;
    }

    /**
     * Sets the values of this spherical coordinate.
     *
     * @param radius The radius.
     * @param phi The inclination angle in radians.
     * @param theta The azimuth angle in radians.
     * @return A reference to this spherical coordinate.
     */
    public Spherical set(float radius, float phi, float theta) {
        this.radius = radius;
        this.phi = phi;
        this.theta = theta;
        return this;
    }

    /**
     * Sets the radius of this spherical coordinate.
     *
     * @param radius The radius.
     * @return A reference to this spherical coordinate.
     */
    public Spherical setRadius(float radius) {
        this.radius = radius;
        return this;
    }

    /**
     * Sets the inclination angle of this spherical coordinate.
     *
     * @param phi The inclination angle in radians.
     * @return A reference to this spherical coordinate.
     */
    public Spherical setPhi(float phi) {
        this.phi = phi;
        return this;
    }

    /**
     * Sets the azimuth angle of this spherical coordinate.
     *
     * @param theta The azimuth angle in radians.
     * @return A reference to this spherical coordinate.
     */
    public Spherical setTheta(float theta) {
        this.theta = theta;
        return this;
    }

    /**
     * Returns a new spherical coordinate with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Spherical clone() {
        return new Spherical(this.radius, this.phi, this.theta);
    }

    /**
     * Copies the values of the given spherical coordinate to this instance.
     *
     * @param s The spherical coordinate to copy.
     * @return A reference to this spherical coordinate.
     */
    public Spherical copy(Spherical s) {
        this.radius = s.radius;
        this.phi = s.phi;
        this.theta = s.theta;
        return this;
    }

    /**
     * Sets this spherical coordinate from the given vector.
     *
     * @param v The vector.
     * @return A reference to this spherical coordinate.
     */
    public Spherical setFromVector3(Vector3 v) {
        return this.setFromCartesianCoords(v.x, v.y, v.z);
    }

    /**
     * Sets this spherical coordinate from the given Cartesian coordinates.
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @param z The z coordinate.
     * @return A reference to this spherical coordinate.
     */
    public Spherical setFromCartesianCoords(float x, float y, float z) {
        this.radius = (float) Math.sqrt(x * x + y * y + z * z);

        if (this.radius == 0) {
            this.phi = 0;
            this.theta = 0;
        } else {
            this.phi = (float) Math.acos(MathUtils.clamp(y / this.radius, -1, 1));
            this.theta = (float) Math.atan2(x, z);
        }

        return this;
    }

    /**
     * Clamps the values of this spherical coordinate to reasonable ranges.
     *
     * @return A reference to this spherical coordinate.
     */
    public Spherical makeSafe() {
        float EPS = 0.000001f;
        this.phi = Math.max(EPS, Math.min((float) Math.PI - EPS, this.phi));
        return this;
    }
}
