/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.cameras;

import org.threejava.math.MathUtils;

public class PerspectiveCamera extends Camera {

    public boolean isPerspectiveCamera = true;

    public double fov;
    public double aspect = 1;
    public double near = 0.1;
    public double far = 2000;

    public PerspectiveCamera() {
        this(50, 1, 0.1, 2000);
    }

    public PerspectiveCamera(double fov, double aspect, double near, double far) {
        super();
        type = "PerspectiveCamera";
        this.fov = fov;
        this.aspect = aspect;
        this.near = near;
        this.far = far;
        updateProjectionMatrix();
    }

    public void setFov(double fov) {
        this.fov = fov;
        if (projectionMatrixAutoUpdate) {
            updateProjectionMatrix();
        }
    }

    public void setAspect(double aspect) {
        this.aspect = aspect;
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

    @Override
    public void updateProjectionMatrix() {
        double fovRad = MathUtils.degToRad(fov);
        double tanHalfFov = Math.tan(fovRad / 2.0);
        double top = near * tanHalfFov;
        double bottom = -top;
        double right = top * aspect;
        double left = -right;

        projectionMatrix.makePerspective(left, right, top, bottom, near, far);
        projectionMatrixInverse.copy(projectionMatrix).invert();
    }

    public PerspectiveCamera clone() {
        PerspectiveCamera camera = new PerspectiveCamera();
        camera.copy(this);
        return camera;
    }

    public void copy(PerspectiveCamera source) {
        super.copy(source);
        fov = source.fov;
        aspect = source.aspect;
        near = source.near;
        far = source.far;
        projectionMatrix.copy(source.projectionMatrix);
        projectionMatrixInverse.copy(source.projectionMatrixInverse);
    }
}
