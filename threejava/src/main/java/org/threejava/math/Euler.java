/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing Euler angles. Euler angles describe a rotational transformation
 * by rotating an object around the x, y, and z axes in a specific order.
 */
public class Euler {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isEuler = true;

    /**
     * The x component of the Euler angles (rotation around the x-axis).
     */
    public float x;

    /**
     * The y component of the Euler angles (rotation around the y-axis).
     */
    public float y;

    /**
     * The z component of the Euler angles (rotation around the z-axis).
     */
    public float z;

    /**
     * The order in which the rotations are applied. Possible values are:
     * 'XYZ', 'YXZ', 'ZXY', 'ZYX', 'YZX', 'XZY'.
     */
    public String order;

    /**
     * The default order for Euler angles.
     */
    public static final String DEFAULT_ORDER = "XYZ";

    /**
     * Constructs a new Euler angle with all components set to 0 and the default order.
     */
    public Euler() {
        this(0, 0, 0, DEFAULT_ORDER);
    }

    /**
     * Constructs a new Euler angle with the given components and the default order.
     *
     * @param x The x component.
     * @param y The y component.
     * @param z The z component.
     */
    public Euler(float x, float y, float z) {
        this(x, y, z, DEFAULT_ORDER);
    }

    /**
     * Constructs a new Euler angle with the given components and order.
     *
     * @param x The x component.
     * @param y The y component.
     * @param z The z component.
     * @param order The order of rotations.
     */
    public Euler(float x, float y, float z, String order) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.order = order;
    }

    /**
     * Sets the components and order of this Euler angle.
     *
     * @param x The x component.
     * @param y The y component.
     * @param z The z component.
     * @param order The order of rotations.
     * @return A reference to this Euler angle.
     */
    public Euler set(float x, float y, float z, String order) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.order = order != null ? order : this.order;
        return this;
    }

    /**
     * Sets the components of this Euler angle to the same value.
     *
     * @param scalar The value to set for all components.
     * @return A reference to this Euler angle.
     */
    public Euler setScalar(float scalar) {
        this.x = scalar;
        this.y = scalar;
        this.z = scalar;
        return this;
    }

    /**
     * Sets the x component of this Euler angle.
     *
     * @param x The x component.
     * @return A reference to this Euler angle.
     */
    public Euler setX(float x) {
        this.x = x;
        return this;
    }

    /**
     * Sets the y component of this Euler angle.
     *
     * @param y The y component.
     * @return A reference to this Euler angle.
     */
    public Euler setY(float y) {
        this.y = y;
        return this;
    }

    /**
     * Sets the z component of this Euler angle.
     *
     * @param z The z component.
     * @return A reference to this Euler angle.
     */
    public Euler setZ(float z) {
        this.z = z;
        return this;
    }

    /**
     * Sets the order of this Euler angle.
     *
     * @param order The order of rotations.
     * @return A reference to this Euler angle.
     */
    public Euler setOrder(String order) {
        this.order = order;
        return this;
    }

    /**
     * Returns a new Euler angle with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Euler clone() {
        return new Euler(this.x, this.y, this.z, this.order);
    }

    /**
     * Copies the values of the given Euler angle to this instance.
     *
     * @param euler The Euler angle to copy.
     * @return A reference to this Euler angle.
     */
    public Euler copy(Euler euler) {
        this.x = euler.x;
        this.y = euler.y;
        this.z = euler.z;
        this.order = euler.order;
        return this;
    }

    /**
     * Sets this Euler angle from the given quaternion.
     *
     * @param q The quaternion.
     * @return A reference to this Euler angle.
     */
    public Euler setFromQuaternion(Quaternion q) {
        return this.setFromQuaternion(q, this.order);
    }

    /**
     * Sets this Euler angle from the given quaternion and order.
     *
     * @param q The quaternion.
     * @param order The order of rotations.
     * @return A reference to this Euler angle.
     */
    public Euler setFromQuaternion(Quaternion q, String order) {
        // https://github.com/mrdoob/three.js/blob/master/src/math/Quaternion.js#L214
        float x = q.x, y = q.y, z = q.z, w = q.w;
        float x2 = x * 2, y2 = y * 2, z2 = z * 2;

        float xx = x * x2, xy = x * y2, xz = x * z2;
        float yy = y * y2, yz = y * z2, zz = z * z2;
        float wx = w * x2, wy = w * y2, wz = w * z2;

        if (order == null) order = this.order;

        if (order.equals("XYZ")) {
            this.x = (float) Math.atan2(yz - wx, 1 - (xx + zz));
            this.y = (float) Math.asin(MathUtils.clamp(xz + wy, -1, 1));
            this.z = (float) Math.atan2(xy - wz, 1 - (xx + yy));
        } else if (order.equals("YXZ")) {
            this.x = (float) Math.asin(MathUtils.clamp(yz - wx, -1, 1));
            this.y = (float) Math.atan2(xz + wy, 1 - (yy + zz));
            this.z = (float) Math.atan2(xy + wz, 1 - (xx + yy));
        } else if (order.equals("ZXY")) {
            this.x = (float) Math.asin(MathUtils.clamp(-xz + wy, -1, 1));
            this.y = (float) Math.atan2(-yz - wx, 1 - (yy + zz));
            this.z = (float) Math.atan2(xy - wz, 1 - (xx + zz));
        } else if (order.equals("ZYX")) {
            this.x = (float) Math.atan2(-yz - wx, 1 - (xx + yy));
            this.y = (float) Math.asin(MathUtils.clamp(xz - wy, -1, 1));
            this.z = (float) Math.atan2(-xy - wz, 1 - (yy + zz));
        } else if (order.equals("YZX")) {
            this.x = (float) Math.atan2(yz + wx, 1 - (xx + zz));
            this.y = (float) Math.asin(MathUtils.clamp(-xz + wy, -1, 1));
            this.z = (float) Math.atan2(xy + wz, 1 - (yy + zz));
        } else if (order.equals("XZY")) {
            this.x = (float) Math.asin(MathUtils.clamp(xz - wy, -1, 1));
            this.y = (float) Math.atan2(yz + wx, 1 - (yy + zz));
            this.z = (float) Math.atan2(-xy + wz, 1 - (xx + zz));
        } else {
            throw new IllegalArgumentException("Invalid order: " + order);
        }

        this.order = order;
        return this;
    }

    /**
     * Sets this Euler angle from the given rotation matrix.
     *
     * @param m The rotation matrix.
     * @return A reference to this Euler angle.
     */
    public Euler setFromRotationMatrix(Matrix4 m) {
        return this.setFromRotationMatrix(m, this.order);
    }

    /**
     * Sets this Euler angle from the given rotation matrix and order.
     *
     * @param m The rotation matrix.
     * @param order The order of rotations.
     * @return A reference to this Euler angle.
     */
    public Euler setFromRotationMatrix(Matrix4 m, String order) {
        // https://github.com/mrdoob/three.js/blob/master/src/math/Euler.js#L277
        float[] te = m.elements;
        float m11 = te[0], m12 = te[4], m13 = te[8];
        float m21 = te[1], m22 = te[5], m23 = te[9];
        float m31 = te[2], m32 = te[6], m33 = te[10];

        if (order == null) order = this.order;

        if (order.equals("XYZ")) {
            this.y = (float) Math.asin(MathUtils.clamp(m13, -1, 1));
            if (Math.abs(m13) < 0.9999999) {
                this.x = (float) Math.atan2(-m23, m33);
                this.z = (float) Math.atan2(-m12, m11);
            } else {
                this.x = (float) Math.atan2(m32, m22);
                this.z = 0;
            }
        } else if (order.equals("YXZ")) {
            this.x = (float) Math.asin(MathUtils.clamp(-m23, -1, 1));
            if (Math.abs(m23) < 0.9999999) {
                this.y = (float) Math.atan2(m13, m33);
                this.z = (float) Math.atan2(m21, m22);
            } else {
                this.y = (float) Math.atan2(-m31, m11);
                this.z = 0;
            }
        } else if (order.equals("ZXY")) {
            this.x = (float) Math.asin(MathUtils.clamp(m32, -1, 1));
            if (Math.abs(m32) < 0.9999999) {
                this.y = (float) Math.atan2(-m31, m33);
                this.z = (float) Math.atan2(-m12, m22);
            } else {
                this.y = 0;
                this.z = (float) Math.atan2(m21, m11);
            }
        } else if (order.equals("ZYX")) {
            this.y = (float) Math.asin(MathUtils.clamp(-m31, -1, 1));
            if (Math.abs(m31) < 0.9999999) {
                this.x = (float) Math.atan2(m32, m33);
                this.z = (float) Math.atan2(m21, m11);
            } else {
                this.x = 0;
                this.z = (float) Math.atan2(-m12, m22);
            }
        } else if (order.equals("YZX")) {
            this.z = (float) Math.asin(MathUtils.clamp(m21, -1, 1));
            if (Math.abs(m21) < 0.9999999) {
                this.y = (float) Math.atan2(-m31, m11);
                this.x = (float) Math.atan2(-m23, m22);
            } else {
                this.y = (float) Math.atan2(m13, m33);
                this.x = 0;
            }
        } else if (order.equals("XZY")) {
            this.z = (float) Math.asin(MathUtils.clamp(-m12, -1, 1));
            if (Math.abs(m12) < 0.9999999) {
                this.x = (float) Math.atan2(m32, m22);
                this.y = (float) Math.atan2(m13, m11);
            } else {
                this.x = (float) Math.atan2(-m23, m33);
                this.y = 0;
            }
        } else {
            throw new IllegalArgumentException("Invalid order: " + order);
        }

        this.order = order;
        return this;
    }

    /**
     * Sets this Euler angle from the given vector.
     *
     * @param v The vector.
     * @param order The order of rotations.
     * @return A reference to this Euler angle.
     */
    public Euler setFromVector3(Vector3 v, String order) {
        return this.set(v.x, v.y, v.z, order);
    }

    /**
     * Returns true if this Euler angle is equal to the given Euler angle.
     *
     * @param euler The Euler angle to compare with.
     * @return True if the Euler angles are equal, false otherwise.
     */
    public boolean equals(Euler euler) {
        return euler != null &&
               this.x == euler.x &&
               this.y == euler.y &&
               this.z == euler.z &&
               this.order.equals(euler.order);
    }

    /**
     * Sets this Euler angle from an array.
     *
     * @param array The array containing the Euler angle components.
     * @param offset The offset into the array.
     * @return A reference to this Euler angle.
     */
    public Euler fromArray(float[] array, int offset) {
        this.x = array[offset];
        this.y = array[offset + 1];
        this.z = array[offset + 2];
        if (array.length > offset + 3) {
            this.order = String.valueOf((char) array[offset + 3]);
        }
        return this;
    }

    /**
     * Sets this Euler angle from an array.
     *
     * @param array The array containing the Euler angle components.
     * @return A reference to this Euler angle.
     */
    public Euler fromArray(float[] array) {
        return this.fromArray(array, 0);
    }

    /**
     * Writes this Euler angle to an array.
     *
     * @param array The array to write to.
     * @param offset The offset into the array.
     * @return The array.
     */
    public float[] toArray(float[] array, int offset) {
        array[offset] = this.x;
        array[offset + 1] = this.y;
        array[offset + 2] = this.z;
        return array;
    }

    /**
     * Writes this Euler angle to a new array.
     *
     * @return The array.
     */
    public float[] toArray() {
        return this.toArray(new float[3], 0);
    }
}
