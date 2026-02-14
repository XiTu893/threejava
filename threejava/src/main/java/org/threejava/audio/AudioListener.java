/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.audio;

import org.threejava.core.Object3D;

public class AudioListener extends Object3D {

    public boolean isAudioListener = true;

    private boolean enabled = true;
    private double time = 0;

    public AudioListener() {
        super();
        type = "AudioListener";
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean getEnabled() {
        return enabled;
    }

    public void update(double deltaTime) {
        if (!enabled) return;

        time += deltaTime;
        // 更新音频监听器的位置和方�?    }

    public double getTime() {
        return time;
    }
}
