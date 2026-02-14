/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

/**
 * A set of utility functions for mathematical operations.
 */
public class MathUtils {

    /**
     * Clamps the given value between the given minimum and maximum values.
     *
     * @param value The value to clamp.
     * @param min The minimum value.
     * @param max The maximum value.
     * @return The clamped value.
     */
    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    /**
     * Clamps the given value between the given minimum and maximum values.
     *
     * @param value The value to clamp.
     * @param min The minimum value.
     * @param max The maximum value.
     * @return The clamped value.
     */
    public static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    /**
     * Linear interpolation between two values.
     *
     * @param start The start value.
     * @param end The end value.
     * @param t The interpolation factor (typically in the range [0, 1]).
     * @return The interpolated value.
     */
    public static float lerp(float start, float end, float t) {
        return start + (end - start) * t;
    }

    /**
     * Converts degrees to radians.
     *
     * @param degrees The angle in degrees.
     * @return The angle in radians.
     */
    public static float degToRad(float degrees) {
        return degrees * ((float) Math.PI / 180f);
    }

    /**
     * Converts radians to degrees.
     *
     * @param radians The angle in radians.
     * @return The angle in degrees.
     */
    public static float radToDeg(float radians) {
        return radians * (180f / (float) Math.PI);
    }

    /**
     * Generates a UUID (Universally Unique Identifier).
     *
     * @return A UUID string.
     */
    public static String generateUUID() {
        // Simple UUID generation for demonstration purposes
        // In a real implementation, consider using java.util.UUID
        return "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx".replaceAll("[xy]", (match) -> {
            int v = (int) (Math.random() * 16);
            int c = match.charAt(0) == 'x' ? v : (v & 0x3 | 0x8);
            return Integer.toHexString(c);
        });
    }

    /**
     * Checks if two floating point numbers are approximately equal.
     *
     * @param a The first number.
     * @param b The second number.
     * @param epsilon The tolerance.
     * @return True if the numbers are approximately equal, false otherwise.
     */
    public static boolean approximately(float a, float b, float epsilon) {
        return Math.abs(a - b) < epsilon;
    }

    /**
     * Checks if two floating point numbers are approximately equal
     * with a default epsilon of 0.000001.
     *
     * @param a The first number.
     * @param b The second number.
     * @return True if the numbers are approximately equal, false otherwise.
     */
    public static boolean approximately(float a, float b) {
        return approximately(a, b, 0.000001f);
    }

    /**
     * Returns the next power of two greater than or equal to the given value.
     *
     * @param value The value.
     * @return The next power of two.
     */
    public static int nextPowerOfTwo(int value) {
        value--;
        value |= value >> 1;
        value |= value >> 2;
        value |= value >> 4;
        value |= value >> 8;
        value |= value >> 16;
        value++;
        return value;
    }

    /**
     * Checks if the given value is a power of two.
     *
     * @param value The value to check.
     * @return True if the value is a power of two, false otherwise.
     */
    public static boolean isPowerOfTwo(int value) {
        return value > 0 && (value & (value - 1)) == 0;
    }
}
