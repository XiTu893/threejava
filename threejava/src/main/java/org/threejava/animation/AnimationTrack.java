/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.animation;

import org.threejava.core.Object3D;

public abstract class AnimationTrack {

    public boolean isAnimationTrack = true;

    protected String name;
    protected double[] times;

    public AnimationTrack(String name, double[] times) {
        this.name = name;
        this.times = times;
    }

    public abstract void apply(Object3D root, double time);

    public String getName() {
        return name;
    }

    public double[] getTimes() {
        return times;
    }

    // 线性插�?    protected double interpolate(double[] values, double time, double duration) {
        int keyframe = 0;
        while (keyframe < times.length - 1 && time >= times[keyframe + 1]) {
            keyframe++;
        }

        if (keyframe >= times.length - 1) {
            return values[values.length - 1];
        }

        double t0 = times[keyframe];
        double t1 = times[keyframe + 1];
        double v0 = values[keyframe];
        double v1 = values[keyframe + 1];

        double t = (time - t0) / (t1 - t0);
        return v0 + (v1 - v0) * t;
    }

    // 静态工厂方法，用于创建不同类型的动画轨�?    public static PositionTrack createPositionTrack(String name, double[] times, float[] values) {
        return new PositionTrack(name, times, values);
    }

    public static RotationTrack createRotationTrack(String name, double[] times, float[] values) {
        return new RotationTrack(name, times, values);
    }

    public static ScaleTrack createScaleTrack(String name, double[] times, float[] values) {
        return new ScaleTrack(name, times, values);
    }

    // 位置轨道
    public static class PositionTrack extends AnimationTrack {

        private float[] values;

        public PositionTrack(String name, double[] times, float[] values) {
            super(name, times);
            this.values = values;
        }

        @Override
        public void apply(Object3D root, double time) {
            // 找到对应的对�?            Object3D object = findObject(root, name);
            if (object == null) return;

            // 计算插值后的位�?            float x = (float) interpolate(new double[]{values[0], values[3], values[6]}, time, times[times.length - 1]);
            float y = (float) interpolate(new double[]{values[1], values[4], values[7]}, time, times[times.length - 1]);
            float z = (float) interpolate(new double[]{values[2], values[5], values[8]}, time, times[times.length - 1]);

            // 设置位置
            object.position.set(x, y, z);
        }

        private Object3D findObject(Object3D root, String name) {
            if (root.name.equals(name)) {
                return root;
            }

            for (Object3D child : root.children) {
                Object3D found = findObject(child, name);
                if (found != null) {
                    return found;
                }
            }

            return null;
        }
    }

    // 旋转轨道
    public static class RotationTrack extends AnimationTrack {

        private float[] values;

        public RotationTrack(String name, double[] times, float[] values) {
            super(name, times);
            this.values = values;
        }

        @Override
        public void apply(Object3D root, double time) {
            // 找到对应的对�?            Object3D object = findObject(root, name);
            if (object == null) return;

            // 计算插值后的旋�?            float x = (float) interpolate(new double[]{values[0], values[4], values[8]}, time, times[times.length - 1]);
            float y = (float) interpolate(new double[]{values[1], values[5], values[9]}, time, times[times.length - 1]);
            float z = (float) interpolate(new double[]{values[2], values[6], values[10]}, time, times[times.length - 1]);
            float w = (float) interpolate(new double[]{values[3], values[7], values[11]}, time, times[times.length - 1]);

            // 设置旋转
            object.quaternion.set(x, y, z, w);
        }

        private Object3D findObject(Object3D root, String name) {
            if (root.name.equals(name)) {
                return root;
            }

            for (Object3D child : root.children) {
                Object3D found = findObject(child, name);
                if (found != null) {
                    return found;
                }
            }

            return null;
        }
    }

    // 缩放轨道
    public static class ScaleTrack extends AnimationTrack {

        private float[] values;

        public ScaleTrack(String name, double[] times, float[] values) {
            super(name, times);
            this.values = values;
        }

        @Override
        public void apply(Object3D root, double time) {
            // 找到对应的对�?            Object3D object = findObject(root, name);
            if (object == null) return;

            // 计算插值后的缩�?            float x = (float) interpolate(new double[]{values[0], values[3], values[6]}, time, times[times.length - 1]);
            float y = (float) interpolate(new double[]{values[1], values[4], values[7]}, time, times[times.length - 1]);
            float z = (float) interpolate(new double[]{values[2], values[5], values[8]}, time, times[times.length - 1]);

            // 设置缩放
            object.scale.set(x, y, z);
        }

        private Object3D findObject(Object3D root, String name) {
            if (root.name.equals(name)) {
                return root;
            }

            for (Object3D child : root.children) {
                Object3D found = findObject(child, name);
                if (found != null) {
                    return found;
                }
            }

            return null;
        }
    }
}
