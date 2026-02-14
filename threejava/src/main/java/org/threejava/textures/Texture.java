/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.textures;

import org.threejava.core.Color;

public class Texture {
    
    public String type = "Texture";
    private String url = "";
    private int format = 1;
    private int internalFormat = -1;
    private int anisotropy = 1;
    private boolean flipY = true;
    private int magFilter = 1006;
    private int minFilter = 1008;
    private int wrapS = 10497;
    private int wrapT = 10497;
    private Color color = new Color(1, 1, 1);
    private float opacity = 1;
    private boolean transparent = false;
    
    public Texture() {
    }
    
    public Texture(String url) {
        this.url = url;
    }
    
    public void setUrl(String url) {
        this.url = url;
    }
    
    public String getUrl() {
        return url;
    }
    
    public void setFormat(int format) {
        this.format = format;
    }
    
    public int getFormat() {
        return format;
    }
    
    public void setInternalFormat(int internalFormat) {
        this.internalFormat = internalFormat;
    }
    
    public int getInternalFormat() {
        return internalFormat;
    }
    
    public void setAnisotropy(int anisotropy) {
        this.anisotropy = anisotropy;
    }
    
    public int getAnisotropy() {
        return anisotropy;
    }
    
    public void setFlipY(boolean flipY) {
        this.flipY = flipY;
    }
    
    public boolean getFlipY() {
        return flipY;
    }
    
    public void setMagFilter(int magFilter) {
        this.magFilter = magFilter;
    }
    
    public int getMagFilter() {
        return magFilter;
    }
    
    public void setMinFilter(int minFilter) {
        this.minFilter = minFilter;
    }
    
    public int getMinFilter() {
        return minFilter;
    }
    
    public void setWrapS(int wrapS) {
        this.wrapS = wrapS;
    }
    
    public int getWrapS() {
        return wrapS;
    }
    
    public void setWrapT(int wrapT) {
        this.wrapT = wrapT;
    }
    
    public int getWrapT() {
        return wrapT;
    }
    
    public void setColor(Color color) {
        this.color = color;
    }
    
    public Color getColor() {
        return color;
    }
    
    public void setOpacity(float opacity) {
        this.opacity = opacity;
    }
    
    public float getOpacity() {
        return opacity;
    }
    
    public void setTransparent(boolean transparent) {
        this.transparent = transparent;
    }
    
    public boolean getTransparent() {
        return transparent;
    }
    
    public void copy(Object source) {
        if (source instanceof Texture) {
            Texture texture = (Texture) source;
            this.type = texture.type;
            this.url = texture.url;
            this.format = texture.format;
            this.internalFormat = texture.internalFormat;
            this.anisotropy = texture.anisotropy;
            this.flipY = texture.flipY;
            this.magFilter = texture.magFilter;
            this.minFilter = texture.minFilter;
            this.wrapS = texture.wrapS;
            this.wrapT = texture.wrapT;
            this.color = new Color(texture.color);
            this.opacity = texture.opacity;
            this.transparent = texture.transparent;
        }
    }
}
