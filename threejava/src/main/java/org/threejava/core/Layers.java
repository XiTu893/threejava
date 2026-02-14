/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.core;

/**
 * Class representing layers. Layers are used to filter objects during rendering and raycasting.
 * An object can be assigned to one or more layers, and a camera can be set to render one or more layers.
 */
public class Layers {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isLayers = true;

    /**
     * The bitmask representing the layers.
     */
    public int mask;

    /**
     * Constructs a new layers object with the default layer (0) enabled.
     */
    public Layers() {
        this.set(0);
    }

    /**
     * Sets this layers object to the given layer.
     *
     * @param layer The layer index.
     * @return A reference to this layers object.
     */
    public Layers set(int layer) {
        this.mask = 1 << layer;
        return this;
    }

    /**
     * Enables the given layer.
     *
     * @param layer The layer index.
     * @return A reference to this layers object.
     */
    public Layers enable(int layer) {
        this.mask |= 1 << layer;
        return this;
    }

    /**
     * Disables the given layer.
     *
     * @param layer The layer index.
     * @return A reference to this layers object.
     */
    public Layers disable(int layer) {
        this.mask &= ~(1 << layer);
        return this;
    }

    /**
     * Toggles the given layer.
     *
     * @param layer The layer index.
     * @return A reference to this layers object.
     */
    public Layers toggle(int layer) {
        this.mask ^= 1 << layer;
        return this;
    }

    /**
     * Checks if the given layer is enabled.
     *
     * @param layer The layer index.
     * @return True if the layer is enabled, false otherwise.
     */
    public boolean test(int layer) {
        return (this.mask & (1 << layer)) != 0;
    }

    /**
     * Checks if this layers object intersects with the given layers object.
     *
     * @param layers The layers object to test against.
     * @return True if there is an intersection, false otherwise.
     */
    public boolean test(Layers layers) {
        return (this.mask & layers.mask) != 0;
    }

    /**
     * Returns a new layers object with copied values from this instance.
     *
     * @return A clone of this instance.
     */
    public Layers clone() {
        Layers layers = new Layers();
        layers.mask = this.mask;
        return layers;
    }

    /**
     * Copies the values of the given layers object to this instance.
     *
     * @param layers The layers object to copy.
     * @return A reference to this layers object.
     */
    public Layers copy(Layers layers) {
        this.mask = layers.mask;
        return this;
    }
}
