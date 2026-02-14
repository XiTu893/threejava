/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.animation;

public class AnimationAction {

    public boolean isAnimationAction = true;

    private AnimationMixer mixer;
    private AnimationClip clip;
    private boolean enabled = true;
    private boolean playing = false;
    private boolean paused = false;
    private boolean loop = true;
    private double time = 0;
    private double timeScale = 1;

    public AnimationAction(AnimationMixer mixer, AnimationClip clip) {
        this.mixer = mixer;
        this.clip = clip;
    }

    public AnimationAction play() {
        playing = true;
        paused = false;
        return this;
    }

    public AnimationAction pause() {
        paused = true;
        return this;
    }

    public AnimationAction stop() {
        playing = false;
        paused = false;
        time = 0;
        return this;
    }

    public AnimationAction setEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public AnimationAction setLoop(boolean loop) {
        this.loop = loop;
        return this;
    }

    public AnimationAction setTimeScale(double timeScale) {
        this.timeScale = timeScale;
        return this;
    }

    public void update(double deltaTime) {
        if (!enabled || !playing || paused) {
            return;
        }

        double scaledDeltaTime = deltaTime * timeScale;
        time += scaledDeltaTime;

        // 处理循环
        if (loop && time >= clip.getDuration()) {
            time %= clip.getDuration();
        }

        // 应用动画
        clip.apply(mixer.getRoot(), time);
    }

    public boolean isRunning() {
        return enabled && playing && !paused;
    }

    public boolean isPaused() {
        return paused;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public AnimationMixer getMixer() {
        return mixer;
    }

    public AnimationClip getClip() {
        return clip;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public double getTimeScale() {
        return timeScale;
    }
}
