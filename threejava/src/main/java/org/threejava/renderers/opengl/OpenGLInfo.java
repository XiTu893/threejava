/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

public class OpenGLInfo {

    public int frame = 0;
    public int calls = 0;
    public int triangles = 0;
    public int lines = 0;
    public int points = 0;
    public boolean autoReset = true;

    public void reset() {
        calls = 0;
        triangles = 0;
        lines = 0;
        points = 0;
    }

    public void incrementFrame() {
        frame++;
        if (autoReset) {
            reset();
        }
    }

    public void incrementCalls() {
        calls++;
    }

    public void addTriangles(int count) {
        triangles += count;
    }

    public void addLines(int count) {
        lines += count;
    }

    public void addPoints(int count) {
        points += count;
    }

    @Override
    public String toString() {
        return "OpenGLInfo {\n" +
                "  frame: " + frame + ",\n" +
                "  calls: " + calls + ",\n" +
                "  triangles: " + triangles + ",\n" +
                "  lines: " + lines + ",\n" +
                "  points: " + points + ",\n" +
                "  autoReset: " + autoReset + "\n" +
                "}";
    }
}
