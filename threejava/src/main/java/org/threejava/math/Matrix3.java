/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * Class representing a 3x3 matrix. 3x3 matrices are used to represent transformations
 * in 2D space, such as rotation, scaling, and shearing. They are also used as normal matrices
 * in 3D rendering.
 */
public class Matrix3 {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isMatrix3 = true;

    /**
     * The elements of the matrix, stored in column-major order.
     */
    public float[] elements;

    /**
     * Constructs a new identity matrix.
     */
    public Matrix3() {
        this.identity();
    }

    /**
     * Constructs a new matrix with the given elements.
     *
     * @param elements The elements of the matrix, stored in column-major order.
     */
    public Matrix3(float[] elements) {
        this.elements = elements;
    }

    /**
     * Sets this matrix to the identity matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix3 identity() {
        this.elements = new float[]{
            1, 0, 0,
            0, 1, 0,
            0, 0, 1
        };
        return this;
    }

    /**
     * Sets the elements of this matrix.
     *
     * @param n11 The element at row 1, column 1.
     * @param n12 The element at row 1, column 2.
     * @param n13 The element at row 1, column 3.
     * @param n21 The element at row 2, column 1.
     * @param n22 The element at row 2, column 2.
     * @param n23 The element at row 2, column 3.
     * @param n31 The element at row 3, column 1.
     * @param n32 The element at row 3, column 2.
     * @param n33 The element at row 3, column 3.
     * @return A reference to this matrix.
     */
    public Matrix3 set(
        float n11, float n12, float n13,
        float n21, float n22, float n23,
        float n31, float n32, float n33
    ) {
        float[] te = this.elements;

        te[0] = n11;
        te[1] = n21;
        te[2] = n31;

        te[3] = n12;
        te[4] = n22;
        te[5] = n32;

        te[6] = n13;
        te[7] = n23;
        te[8] = n33;

        return this;
    }

    /**
     * Returns a new matrix with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Matrix3 clone() {
        return new Matrix3(this.elements.clone());
    }

    /**
     * Copies the values of the given matrix to this instance.
     *
     * @param m The matrix to copy.
     * @return A reference to this matrix.
     */
    public Matrix3 copy(Matrix3 m) {
        System.arraycopy(m.elements, 0, this.elements, 0, 9);
        return this;
    }

    /**
     * Multiplies this matrix by the given matrix.
     *
     * @param m The matrix to multiply by.
     * @return A reference to this matrix.
     */
    public Matrix3 multiply(Matrix3 m) {
        return this.multiplyMatrices(this, m);
    }

    /**
     * Sets this matrix to the product of the given matrices.
     *
     * @param a The first matrix.
     * @param b The second matrix.
     * @return A reference to this matrix.
     */
    public Matrix3 multiplyMatrices(Matrix3 a, Matrix3 b) {
        float[] ae = a.elements;
        float[] be = b.elements;
        float[] te = this.elements;

        float a11 = ae[0], a12 = ae[3], a13 = ae[6];
        float a21 = ae[1], a22 = ae[4], a23 = ae[7];
        float a31 = ae[2], a32 = ae[5], a33 = ae[8];

        float b11 = be[0], b12 = be[3], b13 = be[6];
        float b21 = be[1], b22 = be[4], b23 = be[7];
        float b31 = be[2], b32 = be[5], b33 = be[8];

        te[0] = a11 * b11 + a12 * b21 + a13 * b31;
        te[1] = a21 * b11 + a22 * b21 + a23 * b31;
        te[2] = a31 * b11 + a32 * b21 + a33 * b31;

        te[3] = a11 * b12 + a12 * b22 + a13 * b32;
        te[4] = a21 * b12 + a22 * b22 + a23 * b32;
        te[5] = a31 * b12 + a32 * b22 + a33 * b32;

        te[6] = a11 * b13 + a12 * b23 + a13 * b33;
        te[7] = a21 * b13 + a22 * b23 + a23 * b33;
        te[8] = a31 * b13 + a32 * b23 + a33 * b33;

        return this;
    }

    /**
     * Transposes this matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix3 transpose() {
        float[] te = this.elements;
        float tmp;

        tmp = te[1]; te[1] = te[3]; te[3] = tmp;
        tmp = te[2]; te[2] = te[6]; te[6] = tmp;
        tmp = te[5]; te[5] = te[7]; te[7] = tmp;

        return this;
    }

    /**
     * Inverts this matrix.
     *
     * @return A reference to this matrix.
     */
    public Matrix3 invert() {
        float[] te = this.elements;
        float[] nte = new float[9];

        float n11 = te[0], n21 = te[1], n31 = te[2];
        float n12 = te[3], n22 = te[4], n32 = te[5];
        float n13 = te[6], n23 = te[7], n33 = te[8];

        float determinant = n11 * (n22 * n33 - n23 * n32) - n21 * (n12 * n33 - n13 * n32) + n31 * (n12 * n23 - n13 * n22);

        if (determinant == 0) return this.set(0, 0, 0, 0, 0, 0, 0, 0, 0);

        float invDeterminant = 1 / determinant;

        nte[0] = (n22 * n33 - n23 * n32) * invDeterminant;
        nte[1] = (n23 * n31 - n21 * n33) * invDeterminant;
        nte[2] = (n21 * n32 - n22 * n31) * invDeterminant;

        nte[3] = (n13 * n32 - n12 * n33) * invDeterminant;
        nte[4] = (n11 * n33 - n13 * n31) * invDeterminant;
        nte[5] = (n12 * n31 - n11 * n32) * invDeterminant;

        nte[6] = (n12 * n23 - n13 * n22) * invDeterminant;
        nte[7] = (n13 * n21 - n11 * n23) * invDeterminant;
        nte[8] = (n11 * n22 - n12 * n21) * invDeterminant;

        this.elements = nte;
        return this;
    }

    /**
     * Computes the determinant of this matrix.
     *
     * @return The determinant.
     */
    public float determinant() {
        float[] te = this.elements;

        float n11 = te[0], n21 = te[1], n31 = te[2];
        float n12 = te[3], n22 = te[4], n32 = te[5];
        float n13 = te[6], n23 = te[7], n33 = te[8];

        return n11 * (n22 * n33 - n23 * n32) - n21 * (n12 * n33 - n13 * n32) + n31 * (n12 * n23 - n13 * n22);
    }

    /**
     * Sets this matrix from the upper 3x3 part of the given 4x4 matrix.
     *
     * @param m The 4x4 matrix.
     * @return A reference to this matrix.
     */
    public Matrix3 setFromMatrix4(Matrix4 m) {
        float[] me = m.elements;

        return this.set(
            me[0], me[4], me[8],
            me[1], me[5], me[9],
            me[2], me[6], me[10]
        );
    }

    /**
     * Sets this matrix to the normal matrix of the given 4x4 matrix.
     * The normal matrix is the inverse transpose of the upper 3x3 part of the model-view matrix.
     *
     * @param m The 4x4 matrix.
     * @return A reference to this matrix.
     */
    public Matrix3 getNormalMatrix(Matrix4 m) {
        return this.setFromMatrix4(m).invert().transpose();
    }

    /**
     * Sets this matrix to the rotation matrix with the given angle.
     *
     * @param theta The angle in radians.
     * @return A reference to this matrix.
     */
    public Matrix3 makeRotation(float theta) {
        float c = (float) Math.cos(theta);
        float s = (float) Math.sin(theta);

        return this.set(
            c, -s, 0,
            s, c, 0,
            0, 0, 1
        );
    }

    /**
     * Sets this matrix to the scaling matrix with the given scale factors.
     *
     * @param x The x scale factor.
     * @param y The y scale factor.
     * @return A reference to this matrix.
     */
    public Matrix3 makeScale(float x, float y) {
        return this.set(
            x, 0, 0,
            0, y, 0,
            0, 0, 1
        );
    }

    /**
     * Sets this matrix to the translation matrix with the given translation.
     * Note: This is a 3x3 matrix, so translation is only possible in 2D.
     *
     * @param x The x translation.
     * @param y The y translation.
     * @return A reference to this matrix.
     */
    public Matrix3 makeTranslation(float x, float y) {
        return this.set(
            1, 0, x,
            0, 1, y,
            0, 0, 1
        );
    }

    /**
     * Sets this matrix from an array.
     *
     * @param array The array containing the matrix elements.
     * @param offset The offset into the array.
     * @return A reference to this matrix.
     */
    public Matrix3 fromArray(float[] array, int offset) {
        System.arraycopy(array, offset, this.elements, 0, 9);
        return this;
    }

    /**
     * Sets this matrix from an array.
     *
     * @param array The array containing the matrix elements.
     * @return A reference to this matrix.
     */
    public Matrix3 fromArray(float[] array) {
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
        System.arraycopy(this.elements, 0, array, offset, 9);
        return array;
    }

    /**
     * Writes this matrix to a new array.
     *
     * @return The array.
     */
    public float[] toArray() {
        return this.toArray(new float[9], 0);
    }
}
