/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.test;

import org.threejava.textures.*;
import org.threejava.core.Color;

public class TestTextures {
    
    public static void main(String[] args) {
        System.out.println("Testing ThreeJava Textures...");
        
        // Test Texture
        testTexture();
        
        // Test CanvasTexture
        testCanvasTexture();
        
        // Test WebGLRenderTarget
        testWebGLRenderTarget();
        
        // Test CubeTexture
        testCubeTexture();
        
        // Test DataTexture
        testDataTexture();
        
        System.out.println("All texture tests completed successfully!");
    }
    
    private static void testTexture() {
        System.out.println("Testing Texture...");
        Texture texture = new Texture("test.jpg");
        System.out.println("Created Texture: " + texture);
        System.out.println("Texture type: " + texture.type);
        System.out.println("Texture URL: " + texture.getUrl());
        
        // Test texture properties
        texture.setMagFilter(1006); // THREE.LinearFilter
        texture.setMinFilter(1008); // THREE.LinearMipmapLinearFilter
        texture.setWrapS(10497); // THREE.RepeatWrapping
        texture.setWrapT(10497); // THREE.RepeatWrapping
        texture.setFlipY(true);
        texture.setAnisotropy(4);
        
        System.out.println("Texture properties set successfully.");
    }
    
    private static void testCanvasTexture() {
        System.out.println("Testing CanvasTexture...");
        Object canvas = new Object(); // 模拟画布对象
        CanvasTexture texture = new CanvasTexture(canvas);
        System.out.println("Created CanvasTexture: " + texture);
        System.out.println("CanvasTexture type: " + texture.type);
        System.out.println("Is CanvasTexture: " + texture.isCanvasTexture);
    }
    
    private static void testWebGLRenderTarget() {
        System.out.println("Testing WebGLRenderTarget...");
        WebGLRenderTarget renderTarget = new WebGLRenderTarget(512, 512);
        System.out.println("Created WebGLRenderTarget: " + renderTarget);
        System.out.println("RenderTarget size: " + renderTarget.width + "x" + renderTarget.height);
        System.out.println("Has depth buffer: " + renderTarget.depthBuffer);
        System.out.println("Has stencil buffer: " + renderTarget.stencilBuffer);
        
        // Test render target properties
        renderTarget.setClearColor(new Color(0.1f, 0.2f, 0.3f), 1.0f);
        renderTarget.setSamples(4);
        
        System.out.println("RenderTarget properties set successfully.");
    }
    
    private static void testCubeTexture() {
        System.out.println("Testing CubeTexture...");
        CubeTexture texture = new CubeTexture();
        System.out.println("Created CubeTexture: " + texture);
        System.out.println("CubeTexture type: " + texture.type);
        System.out.println("Is CubeTexture: " + texture.isCubeTexture);
    }
    
    private static void testDataTexture() {
        System.out.println("Testing DataTexture...");
        Object data = new Object(); // 模拟数据对象
        DataTexture texture = new DataTexture(data, 256, 256);
        System.out.println("Created DataTexture: " + texture);
        System.out.println("DataTexture type: " + texture.type);
        System.out.println("Is DataTexture: " + texture.isDataTexture);
        System.out.println("DataTexture size: " + texture.width + "x" + texture.height);
    }
}
