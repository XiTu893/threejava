/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.animation;

import org.threejava.core.Object3D;

import java.util.ArrayList;
import java.util.List;

public class AnimationMixer {

    public boolean isAnimationMixer = true;

    private Object3D root;
    private List<AnimationAction> actions = new ArrayList<>();
    private double time = 0;
    private double timeScale = 1;

    public AnimationMixer(Object3D root) {
        this.root = root;
    }

    public AnimationAction clipAction(AnimationClip clip) {
        AnimationAction action = new AnimationAction(this, clip);
        actions.add(action);
        return action;
    }

    public void update(double deltaTime) {
        double scaledDeltaTime = deltaTime * timeScale;
        time += scaledDeltaTime;

        for (AnimationAction action : actions) {
            if (action.isRunning()) {
                action.update(scaledDeltaTime);
            }
        }
    }

    public void stopAllAction() {
        for (AnimationAction action : actions) {
            action.stop();
        }
    }

    public void setTimeScale(double timeScale) {
        this.timeScale = timeScale;
    }

    public double getTimeScale() {
        return timeScale;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public Object3D getRoot() {
        return root;
    }
}
