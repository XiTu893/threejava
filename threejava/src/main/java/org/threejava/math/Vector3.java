/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing a 3D vector. A 3D vector is an ordered triplet of numbers
 * (labeled x, y and z), which can be used to represent a number of things, such as:
 * <p>
 * - A point in 3D space.
 * - A direction and length in 3D space. The length will
 * always be the Euclidean distance(straight-line distance) from (0, 0, 0) to (x, y, z)
 * and the direction is also measured from (0, 0, 0) towards (x, y, z).
 * - Any arbitrary ordered triplet of numbers.
 */
public class Vector3 {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isVector3 = true;

    /**
     * The x value of this vector.
     */
    public float x;

    /**
     * The y value of this vector.
     */
    public float y;

    /**
     * The z value of this vector.
     */
    public float z;

    /**
     * Constructs a new 3D vector.
     */
    public Vector3() {
        this(0, 0, 0);
    }

    /**
     * Constructs a new 3D vector.
     *
     * @param x The x value of this vector.
     * @param y The y value of this vector.
     * @param z The z value of this vector.
     */
    public Vector3(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Sets the vector components.
     *
     * @param x The value of the x component.
     * @param y The value of the y component.
     * @param z The value of the z component.
     * @return A reference to this vector.
     */
    public Vector3 set(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }

    /**
     * Sets the vector components to the same value.
     *
     * @param scalar The value to set for all vector components.
     * @return A reference to this vector.
     */
    public Vector3 setScalar(float scalar) {
        this.x = scalar;
        this.y = scalar;
        this.z = scalar;
        return this;
    }

    /**
     * Sets the vector's x component to the given value
     *
     * @param x The value to set.
     * @return A reference to this vector.
     */
    public Vector3 setX(float x) {
        this.x = x;
        return this;
    }

    /**
     * Sets the vector's y component to the given value
     *
     * @param y The value to set.
     * @return A reference to this vector.
     */
    public Vector3 setY(float y) {
        this.y = y;
        return this;
    }

    /**
     * Sets the vector's z component to the given value
     *
     * @param z The value to set.
     * @return A reference to this vector.
     */
    public Vector3 setZ(float z) {
        this.z = z;
        return this;
    }

    /**
     * Allows to set a vector component with an index.
     *
     * @param index The component index. 0 equals to x, 1 equals to y, 2 equals to z.
     * @param value The value to set.
     * @return A reference to this vector.
     */
    public Vector3 setComponent(int index, float value) {
        switch (index) {
            case 0: this.x = value; break;
            case 1: this.y = value; break;
            case 2: this.z = value; break;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
        return this;
    }

    /**
     * Returns the value of the vector component which matches the given index.
     *
     * @param index The component index. 0 equals to x, 1 equals to y, 2 equals to z.
     * @return A vector component value.
     */
    public float getComponent(int index) {
        switch (index) {
            case 0: return this.x;
            case 1: return this.y;
            case 2: return this.z;
            default: throw new IllegalArgumentException("index is out of range: " + index);
        }
    }

    /**
     * Returns a new vector with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Vector3 clone() {
        return new Vector3(this.x, this.y, this.z);
    }

    /**
     * Copies the values of the given vector to this instance.
     *
     * @param v The vector to copy.
     * @return A reference to this vector.
     */
    public Vector3 copy(Vector3 v) {
        this.x = v.x;
        this.y = v.y;
        this.z = v.z;
        return this;
    }

    /**
     * Adds the given vector to this instance.
     *
     * @param v The vector to add.
     * @return A reference to this vector.
     */
    public Vector3 add(Vector3 v) {
        this.x += v.x;
        this.y += v.y;
        this.z += v.z;
        return this;
    }

    /**
     * Adds the given scalar value to all components of this instance.
     *
     * @param s The scalar to add.
     * @return A reference to this vector.
     */
    public Vector3 addScalar(float s) {
        this.x += s;
        this.y += s;
        this.z += s;
        return this;
    }

    /**
     * Adds the given vectors and stores the result in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector3 addVectors(Vector3 a, Vector3 b) {
        this.x = a.x + b.x;
        this.y = a.y + b.y;
        this.z = a.z + b.z;
        return this;
    }

    /**
     * Adds the given vector scaled by the given factor to this instance.
     *
     * @param v The vector.
     * @param s The factor that scales v.
     * @return A reference to this vector.
     */
    public Vector3 addScaledVector(Vector3 v, float s) {
        this.x += v.x * s;
        this.y += v.y * s;
        this.z += v.z * s;
        return this;
    }

    /**
     * Subtracts the given vector from this instance.
     *
     * @param v The vector to subtract.
     * @return A reference to this vector.
     */
    public Vector3 sub(Vector3 v) {
        this.x -= v.x;
        this.y -= v.y;
        this.z -= v.z;
        return this;
    }

    /**
     * Subtracts the given scalar value from all components of this instance.
     *
     * @param s The scalar to subtract.
     * @return A reference to this vector.
     */
    public Vector3 subScalar(float s) {
        this.x -= s;
        this.y -= s;
        this.z -= s;
        return this;
    }

    /**
     * Subtracts the given vectors and stores the result in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector3 subVectors(Vector3 a, Vector3 b) {
        this.x = a.x - b.x;
        this.y = a.y - b.y;
        this.z = a.z - b.z;
        return this;
    }

    /**
     * Multiplies the given vector with this instance.
     *
     * @param v The vector to multiply.
     * @return A reference to this vector.
     */
    public Vector3 multiply(Vector3 v) {
        this.x *= v.x;
        this.y *= v.y;
        this.z *= v.z;
        return this;
    }

    /**
     * Multiplies the given scalar value with all components of this instance.
     *
     * @param scalar The scalar to multiply.
     * @return A reference to this vector.
     */
    public Vector3 multiplyScalar(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        this.z *= scalar;
        return this;
    }

    /**
     * Multiplies the given vectors and stores the result in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector3 multiplyVectors(Vector3 a, Vector3 b) {
        this.x = a.x * b.x;
        this.y = a.y * b.y;
        this.z = a.z * b.z;
        return this;
    }

    /**
     * Applies the given Euler rotation to this vector.
     *
     * @param euler The Euler angles.
     * @return A reference to this vector.
     */
    public Vector3 applyEuler(Euler euler) {
        Quaternion _quaternion = new Quaternion();
        return this.applyQuaternion(_quaternion.setFromEuler(euler));
    }

    /**
     * Applies a rotation specified by an axis and an angle to this vector.
     *
     * @param axis A normalized vector representing the rotation axis.
     * @param angle The angle in radians.
     * @return A reference to this vector.
     */
    public Vector3 applyAxisAngle(Vector3 axis, float angle) {
        Quaternion _quaternion = new Quaternion();
        return this.applyQuaternion(_quaternion.setFromAxisAngle(axis, angle));
    }

    /**
     * Multiplies this vector with the given 3x3 matrix.
     *
     * @param m The 3x3 matrix.
     * @return A reference to this vector.
     */
    public Vector3 applyMatrix3(Matrix3 m) {
        float x = this.x, y = this.y, z = this.z;
        float[] e = m.elements;

        this.x = e[0] * x + e[3] * y + e[6] * z;
        this.y = e[1] * x + e[4] * y + e[7] * z;
        this.z = e[2] * x + e[5] * y + e[8] * z;

        return this;
    }

    /**
     * Multiplies this vector by the given normal matrix and normalizes
     * the result.
     *
     * @param m The normal matrix.
     * @return A reference to this vector.
     */
    public Vector3 applyNormalMatrix(Matrix3 m) {
        return this.applyMatrix3(m).normalize();
    }

    /**
     * Multiplies this vector (with an implicit 1 in the 4th dimension) by m, and
     * divides by perspective.
     *
     * @param m The matrix to apply.
     * @return A reference to this vector.
     */
    public Vector3 applyMatrix4(Matrix4 m) {
        float x = this.x, y = this.y, z = this.z;
        float[] e = m.elements;

        float w = 1 / (e[3] * x + e[7] * y + e[11] * z + e[15]);

        this.x = (e[0] * x + e[4] * y + e[8] * z + e[12]) * w;
        this.y = (e[1] * x + e[5] * y + e[9] * z + e[13]) * w;
        this.z = (e[2] * x + e[6] * y + e[10] * z + e[14]) * w;

        return this;
    }

    /**
     * Applies the given Quaternion to this vector.
     *
     * @param q The Quaternion.
     * @return A reference to this vector.
     */
    public Vector3 applyQuaternion(Quaternion q) {
        // quaternion q is assumed to have unit length

        float vx = this.x, vy = this.y, vz = this.z;
        float qx = q.x, qy = q.y, qz = q.z, qw = q.w;

        // t = 2 * cross( q.xyz, v );
        float tx = 2 * (qy * vz - qz * vy);
        float ty = 2 * (qz * vx - qx * vz);
        float tz = 2 * (qx * vy - qy * vx);

        // v + q.w * t + cross( q.xyz, t );
        this.x = vx + qw * tx + qy * tz - qz * ty;
        this.y = vy + qw * ty + qz * tx - qx * tz;
        this.z = vz + qw * tz + qx * ty - qy * tx;

        return this;
    }

    /**
     * Transforms the direction of this vector by a matrix (the upper left 3 x 3
     * subset of the given 4x4 matrix and then normalizes the result.
     *
     * @param m The matrix.
     * @return A reference to this vector.
     */
    public Vector3 transformDirection(Matrix4 m) {
        // input: Matrix4 affine matrix
        // vector interpreted as a direction

        float x = this.x, y = this.y, z = this.z;
        float[] e = m.elements;

        this.x = e[0] * x + e[4] * y + e[8] * z;
        this.y = e[1] * x + e[5] * y + e[9] * z;
        this.z = e[2] * x + e[6] * y + e[10] * z;

        return this.normalize();
    }

    /**
     * Divides this instance by the given vector.
     *
     * @param v The vector to divide.
     * @return A reference to this vector.
     */
    public Vector3 divide(Vector3 v) {
        this.x /= v.x;
        this.y /= v.y;
        this.z /= v.z;
        return this;
    }

    /**
     * Divides this vector by the given scalar.
     *
     * @param scalar The scalar to divide.
     * @return A reference to this vector.
     */
    public Vector3 divideScalar(float scalar) {
        return this.multiplyScalar(1 / scalar);
    }

    /**
     * If this vector's x, y or z value is greater than the given vector's x, y or z
     * value, replace that value with the corresponding min value.
     *
     * @param v The vector.
     * @return A reference to this vector.
     */
    public Vector3 min(Vector3 v) {
        this.x = Math.min(this.x, v.x);
        this.y = Math.min(this.y, v.y);
        this.z = Math.min(this.z, v.z);
        return this;
    }

    /**
     * If this vector's x, y or z value is less than the given vector's x, y or z
     * value, replace that value with the corresponding max value.
     *
     * @param v The vector.
     * @return A reference to this vector.
     */
    public Vector3 max(Vector3 v) {
        this.x = Math.max(this.x, v.x);
        this.y = Math.max(this.y, v.y);
        this.z = Math.max(this.z, v.z);
        return this;
    }

    /**
     * If this vector's x, y or z value is greater than the max vector's x, y or z
     * value, it is replaced by the corresponding value.
     * If this vector's x, y or z value is less than the min vector's x, y or z value,
     * it is replaced by the corresponding value.
     *
     * @param min The minimum x, y and z values.
     * @param max The maximum x, y and z values in the desired range.
     * @return A reference to this vector.
     */
    public Vector3 clamp(Vector3 min, Vector3 max) {
        // assumes min < max, componentwise

        this.x = MathUtils.clamp(this.x, min.x, max.x);
        this.y = MathUtils.clamp(this.y, min.y, max.y);
        this.z = MathUtils.clamp(this.z, min.z, max.z);

        return this;
    }

    /**
     * If this vector's x, y or z values are greater than the max value, they are
     * replaced by the max value.
     * If this vector's x, y or z values are less than the min value, they are
     * replaced by the min value.
     *
     * @param minVal The minimum value the components will be clamped to.
     * @param maxVal The maximum value the components will be clamped to.
     * @return A reference to this vector.
     */
    public Vector3 clampScalar(float minVal, float maxVal) {
        this.x = MathUtils.clamp(this.x, minVal, maxVal);
        this.y = MathUtils.clamp(this.y, minVal, maxVal);
        this.z = MathUtils.clamp(this.z, minVal, maxVal);
        return this;
    }

    /**
     * If this vector's length is greater than the max value, it is replaced by
     * the max value.
     * If this vector's length is less than the min value, it is replaced by the
     * min value.
     *
     * @param min The minimum value the vector length will be clamped to.
     * @param max The maximum value the vector length will be clamped to.
     * @return A reference to this vector.
     */
    public Vector3 clampLength(float min, float max) {
        float length = this.length();

        return this.divideScalar(length != 0 ? length : 1).multiplyScalar(MathUtils.clamp(length, min, max));
    }

    /**
     * The components of this vector are rounded down to the nearest integer value.
     *
     * @return A reference to this vector.
     */
    public Vector3 floor() {
        this.x = (float) Math.floor(this.x);
        this.y = (float) Math.floor(this.y);
        this.z = (float) Math.floor(this.z);
        return this;
    }

    /**
     * The components of this vector are rounded up to the nearest integer value.
     *
     * @return A reference to this vector.
     */
    public Vector3 ceil() {
        this.x = (float) Math.ceil(this.x);
        this.y = (float) Math.ceil(this.y);
        this.z = (float) Math.ceil(this.z);
        return this;
    }

    /**
     * The components of this vector are rounded to the nearest integer value
     *
     * @return A reference to this vector.
     */
    public Vector3 round() {
        this.x = (float) Math.round(this.x);
        this.y = (float) Math.round(this.y);
        this.z = (float) Math.round(this.z);
        return this;
    }

    /**
     * The components of this vector are rounded towards zero (up if negative,
     * down if positive) to an integer value.
     *
     * @return A reference to this vector.
     */
    public Vector3 roundToZero() {
        this.x = (float) Math.trunc(this.x);
        this.y = (float) Math.trunc(this.y);
        this.z = (float) Math.trunc(this.z);
        return this;
    }

    /**
     * Inverts this vector - i.e. sets x = -x, y = -y and z = -z.
     *
     * @return A reference to this vector.
     */
    public Vector3 negate() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
        return this;
    }

    /**
     * Calculates the dot product of the given vector with this instance.
     *
     * @param v The vector to compute the dot product with.
     * @return The result of the dot product.
     */
    public float dot(Vector3 v) {
        return this.x * v.x + this.y * v.y + this.z * v.z;
    }

    /**
     * Computes the square of the Euclidean length (straight-line length) from
     * (0, 0, 0) to (x, y, z). If you are comparing the lengths of vectors, you should
     * compare the length squared instead as it is slightly more efficient to calculate.
     *
     * @return The square length of this vector.
     */
    public float lengthSq() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }

    /**
     * Computes the  Euclidean length (straight-line length) from (0, 0, 0) to (x, y, z).
     *
     * @return The length of this vector.
     */
    public float length() {
        return (float) Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }

    /**
     * Computes the Manhattan length of this vector.
     *
     * @return The length of this vector.
     */
    public float manhattanLength() {
        return Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.z);
    }

    /**
     * Converts this vector to a unit vector - that is, sets it equal to a vector
     * with the same direction as this one, but with a vector length of 1.
     *
     * @return A reference to this vector.
     */
    public Vector3 normalize() {
        return this.divideScalar(this.length() != 0 ? this.length() : 1);
    }

    /**
     * Sets this vector to a vector with the same direction as this one, but
     * with the specified length.
     *
     * @param length The new length of this vector.
     * @return A reference to this vector.
     */
    public Vector3 setLength(float length) {
        return this.normalize().multiplyScalar(length);
    }

    /**
     * Linearly interpolates between the given vector and this instance, where
     * alpha is the percent distance along the line - alpha = 0 will be this
     * vector, and alpha = 1 will be the given one.
     *
     * @param v The vector to interpolate towards.
     * @param alpha The interpolation factor, typically in the closed interval [0, 1].
     * @return A reference to this vector.
     */
    public Vector3 lerp(Vector3 v, float alpha) {
        this.x += (v.x - this.x) * alpha;
        this.y += (v.y - this.y) * alpha;
        this.z += (v.z - this.z) * alpha;
        return this;
    }

    /**
     * Linearly interpolates between the given vectors, where alpha is the percent
     * distance along the line - alpha = 0 will be first vector, and alpha = 1 will
     * be the second one. The result is stored in this instance.
     *
     * @param v1 The first vector.
     * @param v2 The second vector.
     * @param alpha The interpolation factor, typically in the closed interval [0, 1].
     * @return A reference to this vector.
     */
    public Vector3 lerpVectors(Vector3 v1, Vector3 v2, float alpha) {
        this.x = v1.x + (v2.x - v1.x) * alpha;
        this.y = v1.y + (v2.y - v1.y) * alpha;
        this.z = v1.z + (v2.z - v1.z) * alpha;
        return this;
    }

    /**
     * Calculates the cross product of the given vector with this instance.
     *
     * @param v The vector to compute the cross product with.
     * @return The result of the cross product.
     */
    public Vector3 cross(Vector3 v) {
        return this.crossVectors(this, v);
    }

    /**
     * Calculates the cross product of the given vectors and stores the result
     * in this instance.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return A reference to this vector.
     */
    public Vector3 crossVectors(Vector3 a, Vector3 b) {
        float ax = a.x, ay = a.y, az = a.z;
        float bx = b.x, by = b.y, bz = b.z;

        this.x = ay * bz - az * by;
        this.y = az * bx - ax * bz;
        this.z = ax * by - ay * bx;

        return this;
    }

    /**
     * Projects this vector onto the given one.
     *
     * @param v The vector to project to.
     * @return A reference to this vector.
     */
    public Vector3 projectOnVector(Vector3 v) {
        float denominator = v.lengthSq();

        if (denominator == 0) return this.set(0, 0, 0);

        float scalar = v.dot(this) / denominator;

        return this.copy(v).multiplyScalar(scalar);
    }

    /**
     * Projects this vector onto a plane by subtracting this
     * vector projected onto the plane's normal from this vector.
     *
     * @param planeNormal The plane normal.
     * @return A reference to this vector.
     */
    public Vector3 projectOnPlane(Vector3 planeNormal) {
        Vector3 _vector = new Vector3();
        _vector.copy(this).projectOnVector(planeNormal);

        return this.sub(_vector);
    }

    /**
     * Reflects this vector off a plane orthogonal to the given normal vector.
     *
     * @param normal The (normalized) normal vector.
     * @return A reference to this vector.
     */
    public Vector3 reflect(Vector3 normal) {
        Vector3 _vector = new Vector3();
        return this.sub(_vector.copy(normal).multiplyScalar(2 * this.dot(normal)));
    }

    /**
     * Returns the angle between the given vector and this instance in radians.
     *
     * @param v The vector to compute the angle with.
     * @return The angle in radians.
     */
    public float angleTo(Vector3 v) {
        float denominator = (float) Math.sqrt(this.lengthSq() * v.lengthSq());

        if (denominator == 0) return (float) Math.PI / 2;

        float theta = this.dot(v) / denominator;

        // clamp, to handle numerical problems
        return (float) Math.acos(MathUtils.clamp(theta, -1, 1));
    }

    /**
     * Computes the distance from the given vector to this instance.
     *
     * @param v The vector to compute the distance to.
     * @return The distance.
     */
    public float distanceTo(Vector3 v) {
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
    public float distanceToSquared(Vector3 v) {
        float dx = this.x - v.x, dy = this.y - v.y, dz = this.z - v.z;
        return dx * dx + dy * dy + dz * dz;
    }

    /**
     * Computes the Manhattan distance from the given vector to this instance.
     *
     * @param v The vector to compute the Manhattan distance to.
     * @return The Manhattan distance.
     */
    public float manhattanDistanceTo(Vector3 v) {
        return Math.abs(this.x - v.x) + Math.abs(this.y - v.y) + Math.abs(this.z - v.z);
    }

    /**
     * Sets the vector components from the given spherical coordinates.
     *
     * @param s The spherical coordinates.
     * @return A reference to this vector.
     */
    public Vector3 setFromSpherical(Spherical s) {
        return this.setFromSphericalCoords(s.radius, s.phi, s.theta);
    }

    /**
     * Sets the vector components from the given spherical coordinates.
     *
     * @param radius The radius.
     * @param phi The phi angle in radians.
     * @param theta The theta angle in radians.
     * @return A reference to this vector.
     */
    public Vector3 setFromSphericalCoords(float radius, float phi, float theta) {
        float sinPhiRadius = (float) Math.sin(phi) * radius;

        this.x = sinPhiRadius * (float) Math.sin(theta);
        this.y = (float) Math.cos(phi) * radius;
        this.z = sinPhiRadius * (float) Math.cos(theta);

        return this;
    }

    /**
     * Sets the vector components from the given cylindrical coordinates.
     *
     * @param c The cylindrical coordinates.
     * @return A reference to this vector.
     */
    public Vector3 setFromCylindrical(Cylindrical c) {
        return this.setFromCylindricalCoords(c.radius, c.theta, c.y);
    }

    /**
     * Sets the vector components from the given cylindrical coordinates.
     *
     * @param radius The radius.
     * @param theta The theta angle in radians.
     * @param y The y value.
     * @return A reference to this vector.
     */
    public Vector3 setFromCylindricalCoords(float radius, float theta, float y) {
        this.x = radius * (float) Math.sin(theta);
        this.y = y;
        this.z = radius * (float) Math.cos(theta);

        return this;
    }

    /**
     * Sets the vector components to the position elements of the
     * given transformation matrix.
     *
     * @param m The 4x4 matrix.
     * @return A reference to this vector.
     */
    public Vector3 setFromMatrixPosition(Matrix4 m) {
        float[] e = m.elements;

        this.x = e[12];
        this.y = e[13];
        this.z = e[14];

        return this;
    }

    /**
     * Sets the vector components to the scale elements of the
     * given transformation matrix.
     *
     * @param m The 4x4 matrix.
     * @return A reference to this vector.
     */
    public Vector3 setFromMatrixScale(Matrix4 m) {
        Vector3 temp = new Vector3();
        float sx = temp.setFromMatrixColumn(m, 0).length();
        float sy = temp.setFromMatrixColumn(m, 1).length();
        float sz = temp.setFromMatrixColumn(m, 2).length();

        this.x = sx;
        this.y = sy;
        this.z = sz;

        return this;
    }

    /**
     * Sets the vector components from the specified matrix column.
     *
     * @param m The 4x4 matrix.
     * @param index The column index.
     * @return A reference to this vector.
     */
    public Vector3 setFromMatrixColumn(Matrix4 m, int index) {
        return this.fromArray(m.elements, index * 4);
    }

    /**
     * Sets the vector components from the specified matrix column.
     *
     * @param m The 3x3 matrix.
     * @param index The column index.
     * @return A reference to this vector.
     */
    public Vector3 setFromMatrix3Column(Matrix3 m, int index) {
        return this.fromArray(m.elements, index * 3);
    }

    /**
     * Sets the vector components from the given Euler angles.
     *
     * @param e The Euler angles to set.
     * @return A reference to this vector.
     */
    public Vector3 setFromEuler(Euler e) {
        this.x = e.x;
        this.y = e.y;
        this.z = e.z;

        return this;
    }

    /**
     * Returns true if this vector is equal with the given one.
     *
     * @param v The vector to test for equality.
     * @return Whether this vector is equal with the given one.
     */
    public boolean equals(Vector3 v) {
        return (v.x == this.x) && (v.y == this.y) && (v.z == this.z);
    }

    /**
     * Sets this vector's x value to be array[ offset ], y value to be array[ offset + 1 ]
     * and z value to be array[ offset + 2 ]
     *
     * @param array An array holding the vector component values.
     * @param offset The offset into the array.
     * @return A reference to this vector.
     */
    public Vector3 fromArray(float[] array, int offset) {
        this.x = array[offset];
        this.y = array[offset + 1];
        this.z = array[offset + 2];

        return this;
    }

    /**
     * Sets this vector's x value to be array[ 0 ], y value to be array[ 1 ]
     * and z value to be array[ 2 ]
     *
     * @param array An array holding the vector component values.
     * @return A reference to this vector.
     */
    public Vector3 fromArray(float[] array) {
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
        array[offset + 2] = this.z;

        return array;
    }

    /**
     * Writes the components of this vector to a new array.
     *
     * @return The vector components.
     */
    public float[] toArray() {
        return this.toArray(new float[3], 0);
    }

    /**
     * Sets each component of this vector to a pseudo-random value between 0 and
     * 1, excluding 1.
     *
     * @return A reference to this vector.
     */
    public Vector3 random() {
        this.x = (float) Math.random();
        this.y = (float) Math.random();
        this.z = (float) Math.random();

        return this;
    }

    /**
     * Sets this vector to a uniformly random point on a unit sphere.
     *
     * @return A reference to this vector.
     */
    public Vector3 randomDirection() {
        // https://mathworld.wolfram.com/SpherePointPicking.html

        float theta = (float) (Math.random() * Math.PI * 2);
        float u = (float) (Math.random() * 2 - 1);
        float c = (float) Math.sqrt(1 - u * u);

        this.x = c * (float) Math.cos(theta);
        this.y = u;
        this.z = c * (float) Math.sin(theta);

        return this;
    }
}
