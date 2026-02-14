/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing a 4x4 matrix. 4x4 matrices are used to represent transformations
 * in 3D space, such as translation, rotation, scaling, and perspective projection.
 */
public class Matrix4 {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isMatrix4 = true;

    /**
     * The elements of the matrix, stored in column-major order.
     */
    public float[] elements;

    /**
     * Constructs a new identity matrix.
     */
    public Matrix4() {
        this.identity();
    }

    /**
     * Constructs a new matrix with the given elements.
     *
     * @param elements The elements of the matrix, stored in column-major order.
     */
    public Matrix4(float[] elements) {
        this.elements = elements;
    }

    /**
     * Sets this matrix to the identity matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix4 identity() {
        this.elements = new float[]{
            1, 0, 0, 0,
            0, 1, 0, 0,
            0, 0, 1, 0,
            0, 0, 0, 1
        };
        return this;
    }

    /**
     * Sets the elements of this matrix.
     *
     * @param n11 The element at row 1, column 1.
     * @param n12 The element at row 1, column 2.
     * @param n13 The element at row 1, column 3.
     * @param n14 The element at row 1, column 4.
     * @param n21 The element at row 2, column 1.
     * @param n22 The element at row 2, column 2.
     * @param n23 The element at row 2, column 3.
     * @param n24 The element at row 2, column 4.
     * @param n31 The element at row 3, column 1.
     * @param n32 The element at row 3, column 2.
     * @param n33 The element at row 3, column 3.
     * @param n34 The element at row 3, column 4.
     * @param n41 The element at row 4, column 1.
     * @param n42 The element at row 4, column 2.
     * @param n43 The element at row 4, column 3.
     * @param n44 The element at row 4, column 4.
     * @return A reference to this matrix.
     */
    public Matrix4 set(
        float n11, float n12, float n13, float n14,
        float n21, float n22, float n23, float n24,
        float n31, float n32, float n33, float n34,
        float n41, float n42, float n43, float n44
    ) {
        float[] te = this.elements;

        te[0] = n11;
        te[1] = n21;
        te[2] = n31;
        te[3] = n41;

        te[4] = n12;
        te[5] = n22;
        te[6] = n32;
        te[7] = n42;

        te[8] = n13;
        te[9] = n23;
        te[10] = n33;
        te[11] = n43;

        te[12] = n14;
        te[13] = n24;
        te[14] = n34;
        te[15] = n44;

        return this;
    }

    /**
     * Returns a new matrix with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Matrix4 clone() {
        return new Matrix4(this.elements.clone());
    }

    /**
     * Copies the values of the given matrix to this instance.
     *
     * @param m The matrix to copy.
     * @return A reference to this matrix.
     */
    public Matrix4 copy(Matrix4 m) {
        System.arraycopy(m.elements, 0, this.elements, 0, 16);
        return this;
    }

    /**
     * Multiplies this matrix by the given matrix.
     *
     * @param m The matrix to multiply by.
     * @return A reference to this matrix.
     */
    public Matrix4 multiply(Matrix4 m) {
        return this.multiplyMatrices(this, m);
    }

    /**
     * Sets this matrix to the product of the given matrices.
     *
     * @param a The first matrix.
     * @param b The second matrix.
     * @return A reference to this matrix.
     */
    public Matrix4 multiplyMatrices(Matrix4 a, Matrix4 b) {
        float[] ae = a.elements;
        float[] be = b.elements;
        float[] te = this.elements;

        float a11 = ae[0], a12 = ae[4], a13 = ae[8], a14 = ae[12];
        float a21 = ae[1], a22 = ae[5], a23 = ae[9], a24 = ae[13];
        float a31 = ae[2], a32 = ae[6], a33 = ae[10], a34 = ae[14];
        float a41 = ae[3], a42 = ae[7], a43 = ae[11], a44 = ae[15];

        float b11 = be[0], b12 = be[4], b13 = be[8], b14 = be[12];
        float b21 = be[1], b22 = be[5], b23 = be[9], b24 = be[13];
        float b31 = be[2], b32 = be[6], b33 = be[10], b34 = be[14];
        float b41 = be[3], b42 = be[7], b43 = be[11], b44 = be[15];

        te[0] = a11 * b11 + a12 * b21 + a13 * b31 + a14 * b41;
        te[1] = a21 * b11 + a22 * b21 + a23 * b31 + a24 * b41;
        te[2] = a31 * b11 + a32 * b21 + a33 * b31 + a34 * b41;
        te[3] = a41 * b11 + a42 * b21 + a43 * b31 + a44 * b41;

        te[4] = a11 * b12 + a12 * b22 + a13 * b32 + a14 * b42;
        te[5] = a21 * b12 + a22 * b22 + a23 * b32 + a24 * b42;
        te[6] = a31 * b12 + a32 * b22 + a33 * b32 + a34 * b42;
        te[7] = a41 * b12 + a42 * b22 + a43 * b32 + a44 * b42;

        te[8] = a11 * b13 + a12 * b23 + a13 * b33 + a14 * b43;
        te[9] = a21 * b13 + a22 * b23 + a23 * b33 + a24 * b43;
        te[10] = a31 * b13 + a32 * b23 + a33 * b33 + a34 * b43;
        te[11] = a41 * b13 + a42 * b23 + a43 * b33 + a44 * b43;

        te[12] = a11 * b14 + a12 * b24 + a13 * b34 + a14 * b44;
        te[13] = a21 * b14 + a22 * b24 + a23 * b34 + a24 * b44;
        te[14] = a31 * b14 + a32 * b24 + a33 * b34 + a34 * b44;
        te[15] = a41 * b14 + a42 * b24 + a43 * b34 + a44 * b44;

        return this;
    }

    /**
     * Transposes this matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix4 transpose() {
        float[] te = this.elements;
        float tmp;

        tmp = te[1]; te[1] = te[4]; te[4] = tmp;
        tmp = te[2]; te[2] = te[8]; te[8] = tmp;
        tmp = te[3]; te[3] = te[12]; te[12] = tmp;
        tmp = te[6]; te[6] = te[9]; te[9] = tmp;
        tmp = te[7]; te[7] = te[13]; te[13] = tmp;
        tmp = te[11]; te[11] = te[14]; te[14] = tmp;

        return this;
    }

    /**
     * Inverts this matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix4 invert() {
        float[] te = this.elements;
        float[] nte = new float[16];

        float n11 = te[0], n21 = te[1], n31 = te[2], n41 = te[3];
        float n12 = te[4], n22 = te[5], n32 = te[6], n42 = te[7];
        float n13 = te[8], n23 = te[9], n33 = te[10], n43 = te[11];
        float n14 = te[12], n24 = te[13], n34 = te[14], n44 = te[15];

        nte[0] = n23 * n34 * n42 - n24 * n33 * n42 + n24 * n32 * n43 - n22 * n34 * n43 - n23 * n32 * n44 + n22 * n33 * n44;
        nte[4] = n14 * n33 * n42 - n13 * n34 * n42 - n14 * n32 * n43 + n12 * n34 * n43 + n13 * n32 * n44 - n12 * n33 * n44;
        nte[8] = n13 * n24 * n42 - n14 * n23 * n42 + n14 * n22 * n43 - n12 * n24 * n43 - n13 * n22 * n44 + n12 * n23 * n44;
        nte[12] = n14 * n23 * n32 - n13 * n24 * n32 - n14 * n22 * n33 + n12 * n24 * n33 + n13 * n22 * n34 - n12 * n23 * n34;

        float determinant = n11 * nte[0] + n21 * nte[4] + n31 * nte[8] + n41 * nte[12];

        if (determinant == 0) return this.set(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);

        float invDeterminant = 1 / determinant;

        nte[0] *= invDeterminant;
        nte[4] *= invDeterminant;
        nte[8] *= invDeterminant;
        nte[12] *= invDeterminant;

        nte[1] = n24 * n33 * n41 - n23 * n34 * n41 - n24 * n31 * n43 + n21 * n34 * n43 + n23 * n31 * n44 - n21 * n33 * n44;
        nte[5] = n13 * n34 * n41 - n14 * n33 * n41 + n14 * n31 * n43 - n11 * n34 * n43 - n13 * n31 * n44 + n11 * n33 * n44;
        nte[9] = n14 * n23 * n41 - n13 * n24 * n41 - n14 * n21 * n43 + n11 * n24 * n43 + n13 * n21 * n44 - n11 * n23 * n44;
        nte[13] = n13 * n24 * n31 - n14 * n23 * n31 + n14 * n21 * n33 - n11 * n24 * n33 - n13 * n21 * n34 + n11 * n23 * n34;

        nte[1] *= invDeterminant;
        nte[5] *= invDeterminant;
        nte[9] *= invDeterminant;
        nte[13] *= invDeterminant;

        nte[2] = n22 * n34 * n41 - n24 * n32 * n41 + n24 * n31 * n42 - n21 * n34 * n42 - n22 * n31 * n44 + n21 * n32 * n44;
        nte[6] = n14 * n32 * n41 - n12 * n34 * n41 - n14 * n31 * n42 + n11 * n34 * n42 + n12 * n31 * n44 - n11 * n32 * n44;
        nte[10] = n12 * n24 * n41 - n14 * n22 * n41 + n14 * n21 * n42 - n11 * n24 * n42 - n12 * n21 * n44 + n11 * n22 * n44;
        nte[14] = n14 * n22 * n31 - n12 * n24 * n31 - n14 * n21 * n32 + n11 * n24 * n32 + n12 * n21 * n34 - n11 * n22 * n34;

        nte[2] *= invDeterminant;
        nte[6] *= invDeterminant;
        nte[10] *= invDeterminant;
        nte[14] *= invDeterminant;

        nte[3] = n23 * n32 * n41 - n22 * n33 * n41 - n23 * n31 * n42 + n21 * n33 * n42 + n22 * n31 * n43 - n21 * n32 * n43;
        nte[7] = n12 * n33 * n41 - n13 * n32 * n41 + n13 * n31 * n42 - n11 * n33 * n42 - n12 * n31 * n43 + n11 * n32 * n43;
        nte[11] = n13 * n22 * n41 - n12 * n23 * n41 - n13 * n21 * n42 + n11 * n23 * n42 + n12 * n21 * n43 - n11 * n22 * n43;
        nte[15] = n12 * n23 * n31 - n13 * n22 * n31 + n13 * n21 * n32 - n11 * n23 * n32 - n12 * n21 * n33 + n11 * n22 * n33;

        nte[3] *= invDeterminant;
        nte[7] *= invDeterminant;
        nte[11] *= invDeterminant;
        nte[15] *= invDeterminant;

        this.elements = nte;
        return this;
    }

    /**
     * Sets this matrix to the translation matrix with the given position.
     *
     * @param v The position vector.
     * @return A reference to this matrix.
     */
    public Matrix4 makeTranslation(Vector3 v) {
        return this.makeTranslation(v.x, v.y, v.z);
    }

    /**
     * Sets this matrix to the translation matrix with the given position.
     *
     * @param x The x coordinate of the position.
     * @param y The y coordinate of the position.
     * @param z The z coordinate of the position.
     * @return A reference to this matrix.
     */
    public Matrix4 makeTranslation(float x, float y, float z) {
        return this.set(
            1, 0, 0, x,
            0, 1, 0, y,
            0, 0, 1, z,
            0, 0, 0, 1
        );
    }

    /**
     * Sets this matrix to the rotation matrix with the given quaternion.
     *
     * @param q The quaternion.
     * @return A reference to this matrix.
     */
    public Matrix4 makeRotationFromQuaternion(Quaternion q) {
        float x = q.x, y = q.y, z = q.z, w = q.w;
        float x2 = x * 2, y2 = y * 2, z2 = z * 2;

        float xx = x * x2, xy = x * y2, xz = x * z2;
        float yy = y * y2, yz = y * z2, zz = z * z2;
        float wx = w * x2, wy = w * y2, wz = w * z2;

        return this.set(
            1 - (yy + zz), xy - wz, xz + wy, 0,
            xy + wz, 1 - (xx + zz), yz - wx, 0,
            xz - wy, yz + wx, 1 - (xx + yy), 0,
            0, 0, 0, 1
        );
    }

    /**
     * Sets this matrix to the scaling matrix with the given scale.
     *
     * @param v The scale vector.
     * @return A reference to this matrix.
     */
    public Matrix4 makeScale(Vector3 v) {
        return this.makeScale(v.x, v.y, v.z);
    }

    /**
     * Sets this matrix to the scaling matrix with the given scale.
     *
     * @param x The x component of the scale.
     * @param y The y component of the scale.
     * @param z The z component of the scale.
     * @return A reference to this matrix.
     */
    public Matrix4 makeScale(float x, float y, float z) {
        return this.set(
            x, 0, 0, 0,
            0, y, 0, 0,
            0, 0, z, 0,
            0, 0, 0, 1
        );
    }

    /**
     * Decomposes this matrix into position, quaternion, and scale components.
     *
     * @param position The vector to store the position in.
     * @param quaternion The quaternion to store the rotation in.
     * @param scale The vector to store the scale in.
     * @return True if the decomposition was successful, false otherwise.
     */
    public boolean decompose(Vector3 position, Quaternion quaternion, Vector3 scale) {
        float[] te = this.elements;
        float sx = new Vector3(te[0], te[1], te[2]).length();
        float sy = new Vector3(te[4], te[5], te[6]).length();
        float sz = new Vector3(te[8], te[9], te[10]).length();

        // if determinant is negative, we need to invert one scale component
        float determinant = this.determinant();
        if (determinant < 0) sx = -sx;

        position.set(te[12], te[13], te[14]);

        // scale the rotation part
        Matrix4 matrix = this.clone();
        float[] me = matrix.elements;

        float invSx = 1 / sx;
        float invSy = 1 / sy;
        float invSz = 1 / sz;

        me[0] *= invSx; me[1] *= invSx; me[2] *= invSx;
        me[4] *= invSy; me[5] *= invSy; me[6] *= invSy;
        me[8] *= invSz; me[9] *= invSz; me[10] *= invSz;

        quaternion.setFromRotationMatrix(matrix);
        scale.set(sx, sy, sz);

        return true;
    }

    /**
     * Composes this matrix from position, quaternion, and scale components.
     *
     * @param position The position vector.
     * @param quaternion The quaternion.
     * @param scale The scale vector.
     * @return A reference to this matrix.
     */
    public Matrix4 compose(Vector3 position, Quaternion quaternion, Vector3 scale) {
        this.makeRotationFromQuaternion(quaternion);
        this.elements[12] = position.x;
        this.elements[13] = position.y;
        this.elements[14] = position.z;

        float[] te = this.elements;
        float sx = scale.x, sy = scale.y, sz = scale.z;

        te[0] *= sx; te[1] *= sx; te[2] *= sx;
        te[4] *= sy; te[5] *= sy; te[6] *= sy;
        te[8] *= sz; te[9] *= sz; te[10] *= sz;

        return this;
    }

    /**
     * Computes the determinant of this matrix.
     *
     * @return The determinant.
     */
    public float determinant() {
        float[] te = this.elements;

        float n11 = te[0], n21 = te[1], n31 = te[2], n41 = te[3];
        float n12 = te[4], n22 = te[5], n32 = te[6], n42 = te[7];
        float n13 = te[8], n23 = te[9], n33 = te[10], n43 = te[11];
        float n14 = te[12], n24 = te[13], n34 = te[14], n44 = te[15];

        return n14 * n23 * n32 * n41 - n13 * n24 * n32 * n41 - n14 * n22 * n33 * n41 + n12 * n24 * n33 * n41 +
               n13 * n22 * n34 * n41 - n12 * n23 * n34 * n41 - n14 * n23 * n31 * n42 + n13 * n24 * n31 * n42 +
               n14 * n21 * n33 * n42 - n11 * n24 * n33 * n42 - n13 * n21 * n34 * n42 + n11 * n23 * n34 * n42 +
               n14 * n22 * n31 * n43 - n12 * n24 * n31 * n43 - n14 * n21 * n32 * n43 + n11 * n24 * n32 * n43 +
               n12 * n21 * n34 * n43 - n11 * n22 * n34 * n43 - n13 * n22 * n31 * n44 + n12 * n23 * n31 * n44 +
               n13 * n21 * n32 * n44 - n11 * n23 * n32 * n44 - n12 * n21 * n33 * n44 + n11 * n22 * n33 * n44;
    }

    /**
     * Extracts the rotation part of this matrix into the given matrix.
     *
     * @param m The matrix to store the rotation in.
     * @return A reference to the given matrix.
     */
    public Matrix4 extractRotation(Matrix4 m) {
        float[] te = this.elements;
        float[] me = m.elements;

        float sx = new Vector3(te[0], te[1], te[2]).length();
        float sy = new Vector3(te[4], te[5], te[6]).length();
        float sz = new Vector3(te[8], te[9], te[10]).length();

        // if determinant is negative, we need to invert one scale component
        float determinant = this.determinant();
        if (determinant < 0) sx = -sx;

        float invSx = 1 / sx;
        float invSy = 1 / sy;
        float invSz = 1 / sz;

        me[0] = te[0] * invSx; me[1] = te[1] * invSx; me[2] = te[2] * invSx; me[3] = 0;
        me[4] = te[4] * invSy; me[5] = te[5] * invSy; me[6] = te[6] * invSy; me[7] = 0;
        me[8] = te[8] * invSz; me[9] = te[9] * invSz; me[10] = te[10] * invSz; me[11] = 0;
        me[12] = 0; me[13] = 0; me[14] = 0; me[15] = 1;

        return m;
    }

    /**
     * Sets this matrix from an array.
     *
     * @param array The array containing the matrix elements.
     * @param offset The offset into the array.
     * @return A reference to this matrix.
     */
    public Matrix4 fromArray(float[] array, int offset) {
        System.arraycopy(array, offset, this.elements, 0, 16);
        return this;
    }

    /**
     * Sets this matrix from an array.
     *
     * @param array The array containing the matrix elements.
     * @return A reference to this matrix.
     */
    public Matrix4 fromArray(float[] array) {
        return this.fromArray(array, 0);
    }

    /**
     * Writes this matrix to an array.
     *
     * @param array The array to write to.
     * @param offset The offset into the array.
     * @return The array.
     */
    public float[] toArray(float[] array, int offset) {
        System.arraycopy(this.elements, 0, array, offset, 16);
        return array;
    }

    /**
     * Writes this matrix to a new array.
     *
     * @return The array.
     */
    public float[] toArray() {
        return this.toArray(new float[16], 0);
    }

    /**
     * Sets this matrix to the perspective projection matrix with the given parameters.
     *
     * @param left The left clipping plane.
     * @param right The right clipping plane.
     * @param top The top clipping plane.
     * @param bottom The bottom clipping plane.
     * @param near The near clipping plane.
     * @param far The far clipping plane.
     * @return A reference to this matrix.
     */
    public Matrix4 makePerspective(double left, double right, double top, double bottom, double near, double far) {
        double x = 2.0 * near / (right - left);
        double y = 2.0 * near / (top - bottom);
        double a = (right + left) / (right - left);
        double b = (top + bottom) / (top - bottom);
        double c = -(far + near) / (far - near);
        double d = -2.0 * far * near / (far - near);

        return this.set(
            (float) x, 0, (float) a, 0,
            0, (float) y, (float) b, 0,
            0, 0, (float) c, (float) d,
            0, 0, -1, 0
        );
    }

    /**
     * Sets this matrix to the orthographic projection matrix with the given parameters.
     *
     * @param left The left clipping plane.
     * @param right The right clipping plane.
     * @param top The top clipping plane.
     * @param bottom The bottom clipping plane.
     * @param near The near clipping plane.
     * @param far The far clipping plane.
     * @return A reference to this matrix.
     */
    public Matrix4 makeOrthographic(double left, double right, double top, double bottom, double near, double far) {
        double x = 2.0 / (right - left);
        double y = 2.0 / (top - bottom);
        double z = -2.0 / (far - near);
        double a = -(right + left) / (right - left);
        double b = -(top + bottom) / (top - bottom);
        double c = -(far + near) / (far - near);

        return this.set(
            (float) x, 0, 0, (float) a,
            0, (float) y, 0, (float) b,
            0, 0, (float) z, (float) c,
            0, 0, 0, 1
        );
    }
}
