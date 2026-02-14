/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.cameras;

public class OrthographicCamera extends Camera {

    public boolean isOrthographicCamera = true;

    public double left;
    public double right;
    public double top;
    public double bottom;
    public double near = 0.1;
    public double far = 2000;

    public OrthographicCamera() {
        this(-1, 1, 1, -1, 0.1, 2000);
    }

    public OrthographicCamera(double left, double right, double top, double bottom, double near, double far) {
        super();
        type = "OrthographicCamera";
        this.left = left;
        this.right = right;
        this.top = top;
        this.bottom = bottom;
        this.near = near;
        this.far = far;
        updateProjectionMatrix();
    }

    public void setLeft(double left) {
        this.left = left;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setRight(double right) {
        this.right = right;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setTop(double top) {
        this.top = top;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setBottom(double bottom) {
        this.bottom = bottom;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setNear(double near) {
        this.near = near;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setFar(double far) {
        this.far = far;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setZoom(double zoom) {
        // 实现缩放功能
    }

    @Override
    public void updateProjectionMatrix() {
        projectionMatrix.makeOrthographic(left, right, top, bottom, near, far);
        projectionMatrixInverse.copy(projectionMatrix).invert();
    }

    public OrthographicCamera clone() {
        OrthographicCamera camera = new OrthographicCamera();
        camera.copy(this);
        return camera;
    }

    public void copy(OrthographicCamera source) {
        super.copy(source);
        left = source.left;
        right = source.right;
        top = source.top;
        bottom = source.bottom;
        near = source.near;
        far = source.far;
        projectionMatrix.copy(source.projectionMatrix);
        projectionMatrixInverse.copy(source.projectionMatrixInverse);
    }
}
