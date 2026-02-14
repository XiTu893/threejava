/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing a 2D vector. A 2D vector is an ordered pair of numbers
 * (labeled x and y), which can be used to represent a number of things, such as:
 * <p>
 * - A point in 2D space.
 * - A direction and length in 2D space. The length will
 * always be the Euclidean distance(straight-line distance) from (0, 0) to (x, y)
 * and the direction is also measured from (0, 0) towards (x, y).
 * - Any arbitrary ordered pair of numbers.
 */
public class Vector2 {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isVector2 = true;

    /**
     * The x value of this vector.
     */
    public float x;

    /**
     * The y value of this vector.
     */
    public float y;

    /**
     * Constructs a new 2D vector.
     */
    public Vector2() {
        this(0, 0);
    }

    /**
     * Constructs a new 2D vector.
     *
     * @param x The x value of this vector.
     * @param y The y value of this vector.
     */
    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the vector components.
     *
     * @param x The value of the x component.
     * @param y The value of the y component.
     * @return A reference to this vector.
     */
    public Vector2 set(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    /**
     * Sets the vector's x component to the given value
     *
     * @param x The value to set.
     * @return A reference to this vector.
     */
    public Vector2 setX(float x) {
        this.x = x;
        return this;
    }

    /**
     * Sets the vector's y component to the given value
     *
     * @param y The value to set.
     * @return A reference to this vector.
     */
    public Vector2 setY(float y) {
        this.y = y;
        return this;
    }

    /**
     * Allows to set a vector component with an index.
     *
     * @param index The component index. 0 equals to x, 1 equals to y.
     * @param value The value to set.
     * @return A reference to this vector.
     */
    public Vector2 setComponent(int index, float value) {
        switch (index) {
            case 0: this.x = value; break;
            case 1: this.y = value; break;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
        return this;
    }

    /**
     * Returns the value of the vector component which matches the given index.
     *
     * @param index The component index. 0 equals to x, 1 equals to y.
     * @return A vector component value.
     */
    public float getComponent(int index) {
        switch (index) {
            case 0: return this.x;
            case 1: return this.y;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
    }

    /**
     * Returns a new vector with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Vector2 clone() {
        return new Vector2(this.x, this.y);
    }

    /**
     * Copies the values of the given vector to this instance.
     *
     * @param v The vector to copy.
     * @return A reference to this vector.
     */
    public Vector2 copy(Vector2 v) {
        this.x = v.x;
        this.y = v.y;
        return this;
    }

    /**
     * Adds the given vector to this instance.
     *
     * @param v The vector to add.
     * @return A reference to this vector.
     */
    public Vector2 add(Vector2 v) {
        this.x += v.x;
        this.y += v.y;
        return this;
    }

    /**
     * Adds the given scalar value to all components of this instance.
     *
     * @param s The scalar to add.
     * @return A reference to this vector.
     */
    public Vector2 addScalar(float s) {
        this.x += s;
        this.y += s;
        return this;
    }

    /**
     * Adds the given vectors and stores the result in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector2 addVectors(Vector2 a, Vector2 b) {
        this.x = a.x + b.x;
        this.y = a.y + b.y;
        return this;
    }

    /**
     * Subtracts the given vector from this instance.
     *
     * @param v The vector to subtract.
     * @return A reference to this vector.
     */
    public Vector2 sub(Vector2 v) {
        this.x -= v.x;
        this.y -= v.y;
        return this;
    }

    /**
     * Subtracts the given scalar value from all components of this instance.
     *
     * @param s The scalar to subtract.
     * @return A reference to this vector.
     */
    public Vector2 subScalar(float s) {
        this.x -= s;
        this.y -= s;
        return this;
    }

    /**
     * Subtracts the given vectors and stores the result in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector2 subVectors(Vector2 a, Vector2 b) {
        this.x = a.x - b.x;
        this.y = a.y - b.y;
        return this;
    }

    /**
     * Multiplies the given vector with this instance.
     *
     * @param v The vector to multiply.
     * @return A reference to this vector.
     */
    public Vector2 multiply(Vector2 v) {
        this.x *= v.x;
        this.y *= v.y;
        return this;
    }

    /**
     * Multiplies the given scalar value with all components of this instance.
     *
     * @param scalar The scalar to multiply.
     * @return A reference to this vector.
     */
    public Vector2 multiplyScalar(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        return this;
    }

    /**
     * Divides this instance by the given vector.
     *
     * @param v The vector to divide.
     * @return A reference to this vector.
     */
    public Vector2 divide(Vector2 v) {
        this.x /= v.x;
        this.y /= v.y;
        return this;
    }

    /**
     * Divides this vector by the given scalar.
     *
     * @param scalar The scalar to divide.
     * @return A reference to this vector.
     */
    public Vector2 divideScalar(float scalar) {
        return this.multiplyScalar(1 / scalar);
    }

    /**
     * Inverts this vector - i.e. sets x = -x, y = -y.
     *
     * @return A reference to this vector.
     */
    public Vector2 negate() {
        this.x = -this.x;
        this.y = -this.y;
        return this;
    }

    /**
     * Calculates the dot product of the given vector with this instance.
     *
     * @param v The vector to compute the dot product with.
     * @return The result of the dot product.
     */
    public float dot(Vector2 v) {
        return this.x * v.x + this.y * v.y;
    }

    /**
     * Computes the square of the Euclidean length (straight-line length) from
     * (0, 0) to (x, y). If you are comparing the lengths of vectors, you should
     * compare the length squared instead as it is slightly more efficient to calculate.
     *
     * @return The square length of this vector.
     */
    public float lengthSq() {
        return this.x * this.x + this.y * this.y;
    }

    /**
     * Computes the  Euclidean length (straight-line length) from (0, 0) to (x, y).
     *
     * @return The length of this vector.
     */
    public float length() {
        return (float) Math.sqrt(this.lengthSq());
    }

    /**
     * Computes the Manhattan length of this vector.
     *
     * @return The length of this vector.
     */
    public float manhattanLength() {
        return Math.abs(this.x) + Math.abs(this.y);
    }

    /**
     * Converts this vector to a unit vector - that is, sets it equal to a vector
     * with the same direction as this one, but with a vector length of 1.
     *
     * @return A reference to this vector.
     */
    public Vector2 normalize() {
        return this.divideScalar(this.length() != 0 ? this.length() : 1);
    }

    /**
     * Sets this vector to a vector with the same direction as this one, but
     * with the specified length.
     *
     * @param length The new length of this vector.
     * @return A reference to this vector.
     */
    public Vector2 setLength(float length) {
        return this.normalize().multiplyScalar(length);
    }

    /**
     * Computes the distance from the given vector to this instance.
     *
     * @param v The vector to compute the distance to.
     * @return The distance.
     */
    public float distanceTo(Vector2 v) {
        return (float) Math.sqrt(this.distanceToSquared(v));
    }

    /**
     * Computes the squared distance from the given vector to this instance.
     * If you are just comparing the distance with another distance, you should compare
     * the distance squared instead as it is slightly more efficient to calculate.
     *
     * @param v The vector to compute the squared distance to.
     * @return The squared distance.
     */
    public float distanceToSquared(Vector2 v) {
        float dx = this.x - v.x, dy = this.y - v.y;
        return dx * dx + dy * dy;
    }

    /**
     * Returns true if this vector is equal with the given one.
     *
     * @param v The vector to test for equality.
     * @return Whether this vector is equal with the given one.
     */
    public boolean equals(Vector2 v) {
        return (v.x == this.x) && (v.y == this.y);
    }

    /**
     * Sets this vector's x value to be array[ offset ], y value to be array[ offset + 1 ]
     *
     * @param array An array holding the vector component values.
     * @param offset The offset into the array.
     * @return A reference to this vector.
     */
    public Vector2 fromArray(float[] array, int offset) {
        this.x = array[offset];
        this.y = array[offset + 1];
        return this;
    }

    /**
     * Sets this vector's x value to be array[ 0 ], y value to be array[ 1 ]
     *
     * @param array An array holding the vector component values.
     * @return A reference to this vector.
     */
    public Vector2 fromArray(float[] array) {
        return this.fromArray(array, 0);
    }

    /**
     * Writes the components of this vector to the given array.
     *
     * @param array The target array holding the vector components.
     * @param offset Index of the first element in the array.
     * @return The vector components.
     */
    public float[] toArray(float[] array, int offset) {
        array[offset] = this.x;
        array[offset + 1] = this.y;
        return array;
    }

    /**
     * Writes the components of this vector to a new array.
     *
     * @return The vector components.
     */
    public float[] toArray() {
        return this.toArray(new float[2], 0);
    }
}
