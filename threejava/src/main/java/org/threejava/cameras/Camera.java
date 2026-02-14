/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.cameras;

import org.threejava.core.Object3D;
import org.threejava.math.Matrix4;
import org.threejava.math.Vector3;

public class Camera extends Object3D {

    public boolean isCamera = true;

    public Matrix4 projectionMatrix = new Matrix4();
    public Matrix4 projectionMatrixInverse = new Matrix4();
    public Matrix4 matrixWorldInverse = new Matrix4();

    public boolean viewMatrixAutoUpdate = true;
    public boolean projectionMatrixAutoUpdate = true;

    public Camera() {
        type = "Camera";
    }

    public void updateProjectionMatrix() {
        // 由子类实�?    }

    public void updateMatrixWorld(boolean force) {
        super.updateMatrixWorld(force);
        matrixWorldInverse.copy(matrixWorld).invert();
    }

    public Vector3 getWorldDirection(Vector3 target) {
        updateMatrixWorld(true);
        Matrix4 matrixWorld = this.matrixWorld;
        return target.set(-matrixWorld.m02(), -matrixWorld.m12(), -matrixWorld.m22()).normalize();
    }

    public void lookAt(Vector3 target) {
        super.lookAt(target);
    }

    public void lookAt(double x, double y, double z) {
        super.lookAt(x, y, z);
    }
}
