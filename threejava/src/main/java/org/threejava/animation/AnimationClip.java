/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.animation;

import org.threejava.core.Object3D;

import java.util.ArrayList;
import java.util.List;

public class AnimationClip {

    public boolean isAnimationClip = true;

    private String name;
    private double duration;
    private List<AnimationTrack> tracks = new ArrayList<>();

    public AnimationClip(String name, double duration) {
        this.name = name;
        this.duration = duration;
    }

    public void addTrack(AnimationTrack track) {
        tracks.add(track);
    }

    public void removeTrack(AnimationTrack track) {
        tracks.remove(track);
    }

    public List<AnimationTrack> getTracks() {
        return tracks;
    }

    public void apply(Object3D root, double time) {
        for (AnimationTrack track : tracks) {
            track.apply(root, time);
        }
    }

    public String getName() {
        return name;
    }

    public double getDuration() {
        return duration;
    }
}
