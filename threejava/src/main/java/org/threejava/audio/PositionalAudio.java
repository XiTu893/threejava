/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.audio;

public class PositionalAudio extends Audio {

    public boolean isPositionalAudio = true;

    private double distance = 1000;
    private double refDistance = 1;
    private double rolloffFactor = 1;
    private double coneInnerAngle = 360;
    private double coneOuterAngle = 0;
    private double coneOuterGain = 0;

    public PositionalAudio(AudioListener listener) {
        super(listener);
        type = "PositionalAudio";
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setRefDistance(double refDistance) {
        this.refDistance = refDistance;
    }

    public void setRolloffFactor(double rolloffFactor) {
        this.rolloffFactor = rolloffFactor;
    }

    public void setConeInnerAngle(double coneInnerAngle) {
        this.coneInnerAngle = coneInnerAngle;
    }

    public void setConeOuterAngle(double coneOuterAngle) {
        this.coneOuterAngle = coneOuterAngle;
    }

    public void setConeOuterGain(double coneOuterGain) {
        this.coneOuterGain = coneOuterGain;
    }

    public double getDistance() {
        return distance;
    }

    public double getRefDistance() {
        return refDistance;
    }

    public double getRolloffFactor() {
        return rolloffFactor;
    }

    public double getConeInnerAngle() {
        return coneInnerAngle;
    }

    public double getConeOuterAngle() {
        return coneOuterAngle;
    }

    public double getConeOuterGain() {
        return coneOuterGain;
    }
}
