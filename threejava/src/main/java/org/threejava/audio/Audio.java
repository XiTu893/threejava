/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.audio;

import org.threejava.core.Object3D;

public class Audio extends Object3D {

    public boolean isAudio = true;

    protected AudioListener listener;
    protected boolean autoplay = false;
    protected boolean loop = false;
    protected double volume = 1;
    protected double playbackRate = 1;
    protected boolean isPlaying = false;

    public Audio(AudioListener listener) {
        super();
        type = "Audio";
        this.listener = listener;
    }

    public void play() {
        isPlaying = true;
    }

    public void pause() {
        isPlaying = false;
    }

    public void stop() {
        isPlaying = false;
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public void setPlaybackRate(double playbackRate) {
        this.playbackRate = playbackRate;
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public AudioListener getListener() {
        return listener;
    }

    public double getVolume() {
        return volume;
    }

    public double getPlaybackRate() {
        return playbackRate;
    }

    public boolean getLoop() {
        return loop;
    }
}
