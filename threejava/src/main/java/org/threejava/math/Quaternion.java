/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing a quaternion. Quaternions are used to represent rotations
 * in 3D space and are more efficient and numerically stable than Euler angles.
 */
public class Quaternion {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isQuaternion = true;

    /**
     * The x component of the quaternion.
     */
    public float x;

    /**
     * The y component of the quaternion.
     */
    public float y;

    /**
     * The z component of the quaternion.
     */
    public float z;

    /**
     * The w component of the quaternion.
     */
    public float w;

    /**
     * Constructs a new quaternion with all components set to 0.
     */
    public Quaternion() {
        this(0, 0, 0, 1);
    }

    /**
     * Constructs a new quaternion with the given components.
     *
     * @param x The x component.
     * @param y The y component.
     * @param z The z component.
     * @param w The w component.
     */
    public Quaternion(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    /**
     * Sets the components of this quaternion.
     *
     * @param x The x component.
     * @param y The y component.
     * @param z The z component.
     * @param w The w component.
     * @return A reference to this quaternion.
     */
    public Quaternion set(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
        return this;
    }

    /**
     * Sets the components of this quaternion to the same value.
     *
     * @param scalar The value to set for all components.
     * @return A reference to this quaternion.
     */
    public Quaternion setScalar(float scalar) {
        this.x = scalar;
        this.y = scalar;
        this.z = scalar;
        this.w = scalar;
        return this;
    }

    /**
     * Sets the x component of this quaternion.
     *
     * @param x The x component.
     * @return A reference to this quaternion.
     */
    public Quaternion setX(float x) {
        this.x = x;
        return this;
    }

    /**
     * Sets the y component of this quaternion.
     *
     * @param y The y component.
     * @return A reference to this quaternion.
     */
    public Quaternion setY(float y) {
        this.y = y;
        return this;
    }

    /**
     * Sets the z component of this quaternion.
     *
     * @param z The z component.
     * @return A reference to this quaternion.
     */
    public Quaternion setZ(float z) {
        this.z = z;
        return this;
    }

    /**
     * Sets the w component of this quaternion.
     *
     * @param w The w component.
     * @return A reference to this quaternion.
     */
    public Quaternion setW(float w) {
        this.w = w;
        return this;
    }

    /**
     * Allows to set a quaternion component with an index.
     *
     * @param index The component index. 0=x, 1=y, 2=z, 3=w.
     * @param value The value to set.
     * @return A reference to this quaternion.
     */
    public Quaternion setComponent(int index, float value) {
        switch (index) {
            case 0: this.x = value; break;
            case 1: this.y = value; break;
            case 2: this.z = value; break;
            case 3: this.w = value; break;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
        return this;
    }

    /**
     * Returns the value of the quaternion component which matches the given index.
     *
     * @param index The component index. 0=x, 1=y, 2=z, 3=w.
     * @return A quaternion component value.
     */
    public float getComponent(int index) {
        switch (index) {
            case 0: return this.x;
            case 1: return this.y;
            case 2: return this.z;
            case 3: return this.w;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
    }

    /**
     * Returns a new quaternion with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Quaternion clone() {
        return new Quaternion(this.x, this.y, this.z, this.w);
    }

    /**
     * Copies the values of the given quaternion to this instance.
     *
     * @param q The quaternion to copy.
     * @return A reference to this quaternion.
     */
    public Quaternion copy(Quaternion q) {
        this.x = q.x;
        this.y = q.y;
        this.z = q.z;
        this.w = q.w;
        return this;
    }

    /**
     * Sets this quaternion to the identity quaternion (0, 0, 0, 1).
     *
     * @return A reference to this quaternion.
     */
    public Quaternion identity() {
        return this.set(0, 0, 0, 1);
    }

    /**
     * Computes the dot product of this quaternion with the given one.
     *
     * @param q The quaternion to compute the dot product with.
     * @return The dot product.
     */
    public float dot(Quaternion q) {
        return this.x * q.x + this.y * q.y + this.z * q.z + this.w * q.w;
    }

    /**
     * Computes the squared length of this quaternion.
     *
     * @return The squared length.
     */
    public float lengthSq() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }

    /**
     * Computes the length of this quaternion.
     *
     * @return The length.
     */
    public float length() {
        return (float) Math.sqrt(this.lengthSq());
    }

    /**
     * Normalizes this quaternion to unit length.
     *
     * @return A reference to this quaternion.
     */
    public Quaternion normalize() {
        float length = this.length();
        return this.divideScalar(length != 0 ? length : 1);
    }

    /**
     * Computes the inverse of this quaternion.
     *
     * @return A reference to this quaternion.
     */
    public Quaternion invert() {
        return this.conjugate().divideScalar(this.lengthSq());
    }

    /**
     * Computes the conjugate of this quaternion.
     *
     * @return A reference to this quaternion.
     */
    public Quaternion conjugate() {
        return this.set(-this.x, -this.y, -this.z, this.w);
    }

    /**
     * Multiplies this quaternion by the given quaternion.
     *
     * @param q The quaternion to multiply by.
     * @return A reference to this quaternion.
     */
    public Quaternion multiply(Quaternion q) {
        return this.multiplyQuaternions(this, q);
    }

    /**
     * Multiplies this quaternion by the inverse of the given quaternion.
     *
     * @param q The quaternion to multiply by the inverse of.
     * @return A reference to this quaternion.
     */
    public Quaternion multiplyInverse(Quaternion q) {
        return this.multiplyQuaternions(this, q.clone().invert());
    }

    /**
     * Sets this quaternion to the product of the given quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     * @return A reference to this quaternion.
     */
    public Quaternion multiplyQuaternions(Quaternion a, Quaternion b) {
        float ax = a.x, ay = a.y, az = a.z, aw = a.w;
        float bx = b.x, by = b.y, bz = b.z, bw = b.w;

        this.x = ax * bw + aw * bx + ay * bz - az * by;
        this.y = ay * bw + aw * by + az * bx - ax * bz;
        this.z = az * bw + aw * bz + ax * by - ay * bx;
        this.w = aw * bw - ax * bx - ay * by - az * bz;

        return this;
    }

    /**
     * Adds the given quaternion to this instance.
     *
     * @param q The quaternion to add.
     * @return A reference to this quaternion.
     */
    public Quaternion add(Quaternion q) {
        this.x += q.x;
        this.y += q.y;
        this.z += q.z;
        this.w += q.w;
        return this;
    }

    /**
     * Subtracts the given quaternion from this instance.
     *
     * @param q The quaternion to subtract.
     * @return A reference to this quaternion.
     */
    public Quaternion sub(Quaternion q) {
        this.x -= q.x;
        this.y -= q.y;
        this.z -= q.z;
        this.w -= q.w;
        return this;
    }

    /**
     * Multiplies this quaternion by the given scalar.
     *
     * @param scalar The scalar to multiply by.
     * @return A reference to this quaternion.
     */
    public Quaternion multiplyScalar(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        this.z *= scalar;
        this.w *= scalar;
        return this;
    }

    /**
     * Divides this quaternion by the given scalar.
     *
     * @param scalar The scalar to divide by.
     * @return A reference to this quaternion.
     */
    public Quaternion divideScalar(float scalar) {
        return this.multiplyScalar(1 / scalar);
    }

    /**
     * Sets this quaternion to the rotation specified by the given Euler angles.
     *
     * @param euler The Euler angles.
     * @return A reference to this quaternion.
     */
    public Quaternion setFromEuler(Euler euler) {
        float x = euler.x, y = euler.y, z = euler.z;
        String order = euler.order;

        // precompute sine and cosine values
        float c1 = (float) Math.cos(x / 2);
        float c2 = (float) Math.cos(y / 2);
        float c3 = (float) Math.cos(z / 2);
        float s1 = (float) Math.sin(x / 2);
        float s2 = (float) Math.sin(y / 2);
        float s3 = (float) Math.sin(z / 2);

        if (order.equals("XYZ")) {
            this.x = s1 * c2 * c3 + c1 * s2 * s3;
            this.y = c1 * s2 * c3 - s1 * c2 * s3;
            this.z = c1 * c2 * s3 + s1 * s2 * c3;
            this.w = c1 * c2 * c3 - s1 * s2 * s3;
        } else if (order.equals("YXZ")) {
            this.x = s1 * c2 * c3 + c1 * s2 * s3;
            this.y = c1 * s2 * c3 - s1 * c2 * s3;
            this.z = c1 * c2 * s3 - s1 * s2 * c3;
            this.w = c1 * c2 * c3 + s1 * s2 * s3;
        } else if (order.equals("ZXY")) {
            this.x = s1 * c2 * c3 - c1 * s2 * s3;
            this.y = c1 * s2 * c3 + s1 * c2 * s3;
            this.z = c1 * c2 * s3 + s1 * s2 * c3;
            this.w = c1 * c2 * c3 - s1 * s2 * s3;
        } else if (order.equals("ZYX")) {
            this.x = s1 * c2 * c3 - c1 * s2 * s3;
            this.y = c1 * s2 * c3 + s1 * c2 * s3;
            this.z = c1 * c2 * s3 - s1 * s2 * c3;
            this.w = c1 * c2 * c3 + s1 * s2 * s3;
        } else if (order.equals("YZX")) {
            this.x = s1 * c2 * c3 + c1 * s2 * s3;
            this.y = c1 * s2 * c3 + s1 * c2 * s3;
            this.z = c1 * c2 * s3 - s1 * s2 * c3;
            this.w = c1 * c2 * c3 - s1 * s2 * s3;
        } else if (order.equals("XZY")) {
            this.x = s1 * c2 * c3 - c1 * s2 * s3;
            this.y = c1 * s2 * c3 - s1 * c2 * s3;
            this.z = c1 * c2 * s3 + s1 * s2 * c3;
            this.w = c1 * c2 * c3 + s1 * s2 * s3;
        }

        return this;
    }

    /**
     * Sets this quaternion to the rotation specified by the given axis and angle.
     *
     * @param axis The axis of rotation (should be normalized).
     * @param angle The angle of rotation in radians.
     * @return A reference to this quaternion.
     */
    public Quaternion setFromAxisAngle(Vector3 axis, float angle) {
        // axis is assumed to be normalized
        float halfAngle = angle / 2;
        float s = (float) Math.sin(halfAngle);

        this.x = axis.x * s;
        this.y = axis.y * s;
        this.z = axis.z * s;
        this.w = (float) Math.cos(halfAngle);

        return this;
    }

    /**
     * Sets this quaternion to the rotation represented by the given rotation matrix.
     *
     * @param m The rotation matrix (upper 3x3 part).
     * @return A reference to this quaternion.
     */
    public Quaternion setFromRotationMatrix(Matrix4 m) {
        float[] e = m.elements;

        float m11 = e[0], m12 = e[4], m13 = e[8];
        float m21 = e[1], m22 = e[5], m23 = e[9];
        float m31 = e[2], m32 = e[6], m33 = e[10];

        float trace = m11 + m22 + m33;
        float s;

        if (trace > 0) {
            s = 0.5f / (float) Math.sqrt(trace + 1.0f);
            this.w = 0.25f / s;
            this.x = (m32 - m23) * s;
            this.y = (m13 - m31) * s;
            this.z = (m21 - m12) * s;
        } else if (m11 > m22 && m11 > m33) {
            s = 2.0f * (float) Math.sqrt(1.0f + m11 - m22 - m33);
            this.w = (m32 - m23) / s;
            this.x = 0.25f * s;
            this.y = (m12 + m21) / s;
            this.z = (m13 + m31) / s;
        } else if (m22 > m33) {
            s = 2.0f * (float) Math.sqrt(1.0f + m22 - m11 - m33);
            this.w = (m13 - m31) / s;
            this.x = (m12 + m21) / s;
            this.y = 0.25f * s;
            this.z = (m23 + m32) / s;
        } else {
            s = 2.0f * (float) Math.sqrt(1.0f + m33 - m11 - m22);
            this.w = (m21 - m12) / s;
            this.x = (m13 + m31) / s;
            this.y = (m23 + m32) / s;
            this.z = 0.25f * s;
        }

        return this;
    }

    /**
     * Sets this quaternion to the shortest arc between two vectors.
     *
     * @param vFrom The starting vector.
     * @param vTo The ending vector.
     * @return A reference to this quaternion.
     */
    public Quaternion setFromUnitVectors(Vector3 vFrom, Vector3 vTo) {
        // assumes direction vectors vFrom and vTo are normalized
        float r = vFrom.dot(vTo) + 1;

        if (r < 0.000001f) {
            // vFrom and vTo point in opposite directions
            r = 0;
            if (Math.abs(vFrom.x) > Math.abs(vFrom.z)) {
                this.x = -vFrom.y;
                this.y = vFrom.x;
                this.z = 0;
            } else {
                this.x = 0;
                this.y = -vFrom.z;
                this.z = vFrom.y;
            }
        } else {
            // cross product
            this.x = vFrom.y * vTo.z - vFrom.z * vTo.y;
            this.y = vFrom.z * vTo.x - vFrom.x * vTo.z;
            this.z = vFrom.x * vTo.y - vFrom.y * vTo.x;
        }

        this.w = r;
        return this.normalize();
    }

    /**
     * Performs a spherical linear interpolation between this quaternion and the given quaternion.
     *
     * @param q The quaternion to interpolate towards.
     * @param t The interpolation factor (typically in the range [0, 1]).
     * @return A reference to this quaternion.
     */
    public Quaternion slerp(Quaternion q, float t) {
        if (t == 0) return this;
        if (t == 1) return this.copy(q);

        float x = this.x, y = this.y, z = this.z, w = this.w;

        // Calculate dot product
        float cosTheta = w * q.w + x * q.x + y * q.y + z * q.z;

        // If negative dot product, slerp the other way
        if (cosTheta < 0) {
            this.w = -q.w;
            this.x = -q.x;
            this.y = -q.y;
            this.z = -q.z;
            cosTheta = -cosTheta;
        } else {
            this.copy(q);
        }

        // If the quaternions are very close, just linear interpolate
        if (cosTheta > 0.9995) {
            this.x = x + (this.x - x) * t;
            this.y = y + (this.y - y) * t;
            this.z = z + (this.z - z) * t;
            this.w = w + (this.w - w) * t;
            return this.normalize();
        }

        // Calculate the angle
        float theta = (float) Math.acos(cosTheta);
        float sinTheta = (float) Math.sin(theta);

        // Calculate the interpolation factors
        float s1 = (float) Math.sin((1 - t) * theta) / sinTheta;
        float s2 = (float) Math.sin(t * theta) / sinTheta;

        // Interpolate
        this.x = x * s1 + this.x * s2;
        this.y = y * s1 + this.y * s2;
        this.z = z * s1 + this.z * s2;
        this.w = w * s1 + this.w * s2;

        return this;
    }

    /**
     * Performs a spherical linear interpolation between two quaternions and stores the result in this instance.
     *
     * @param q1 The first quaternion.
     * @param q2 The second quaternion.
     * @param t The interpolation factor (typically in the range [0, 1]).
     * @return A reference to this quaternion.
     */
    public Quaternion slerpQuaternions(Quaternion q1, Quaternion q2, float t) {
        return this.copy(q1).slerp(q2, t);
    }

    /**
     * Returns true if this quaternion is equal to the given quaternion.
     *
     * @param q The quaternion to compare with.
     * @return True if the quaternions are equal, false otherwise.
     */
    public boolean equals(Quaternion q) {
        return (q.x == this.x) && (q.y == this.y) && (q.z == this.z) && (q.w == this.w);
    }

    /**
     * Sets this quaternion from an array.
     *
     * @param array The array containing the quaternion components.
     * @param offset The offset into the array.
     * @return A reference to this quaternion.
     */
    public Quaternion fromArray(float[] array, int offset) {
        this.x = array[offset];
        this.y = array[offset + 1];
        this.z = array[offset + 2];
        this.w = array[offset + 3];
        return this;
    }

    /**
     * Sets this quaternion from an array.
     *
     * @param array The array containing the quaternion components.
     * @return A reference to this quaternion.
     */
    public Quaternion fromArray(float[] array) {
        return this.fromArray(array, 0);
    }

    /**
     * Writes this quaternion to an array.
     *
     * @param array The array to write to.
     * @param offset The offset into the array.
     * @return The array.
     */
    public float[] toArray(float[] array, int offset) {
        array[offset] = this.x;
        array[offset + 1] = this.y;
        array[offset + 2] = this.z;
        array[offset + 3] = this.w;
        return array;
    }

    /**
     * Writes this quaternion to a new array.
     *
     * @return The array.
     */
    public float[] toArray() {
        return this.toArray(new float[4], 0);
    }
}
