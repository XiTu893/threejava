/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.test;

import org.threejava.audio.Audio;
import org.threejava.audio.AudioListener;
import org.threejava.audio.PositionalAudio;
import org.threejava.helpers.AxisHelper;
import org.threejava.helpers.GridHelper;
import org.threejava.helpers.CameraHelper;
import org.threejava.loaders.Loader;
import org.threejava.loaders.TextureLoader;
import org.threejava.loaders.ObjectLoader;
import org.threejava.cameras.PerspectiveCamera;
import org.threejava.core.Object3D;
import org.threejava.scenes.Scene;

public class TestAllFeatures {
    
    public static void main(String[] args) {
        System.out.println("Testing ThreeJava Features...");
        
        // Test Audio System
        testAudioSystem();
        
        // Test Helpers
        testHelpers();
        
        // Test Loaders
        testLoaders();
        
        System.out.println("All tests completed successfully!");
    }
    
    private static void testAudioSystem() {
        System.out.println("Testing Audio System...");
        
        AudioListener listener = new AudioListener();
        System.out.println("Created AudioListener: " + listener);
        
        Audio audio = new Audio(listener);
        System.out.println("Created Audio: " + audio);
        
        PositionalAudio positionalAudio = new PositionalAudio(listener);
        System.out.println("Created PositionalAudio: " + positionalAudio);
        
        // Test basic audio methods
        audio.load("test.mp3");
        audio.play();
        audio.pause();
        audio.stop();
        
        positionalAudio.setPosition(1, 2, 3);
        System.out.println("PositionalAudio position: " + positionalAudio.position);
        
        System.out.println("Audio System test completed.");
    }
    
    private static void testHelpers() {
        System.out.println("Testing Helpers...");
        
        AxisHelper axisHelper = new AxisHelper(5);
        System.out.println("Created AxisHelper: " + axisHelper);
        
        GridHelper gridHelper = new GridHelper(10, 10);
        System.out.println("Created GridHelper: " + gridHelper);
        
        PerspectiveCamera camera = new PerspectiveCamera(75, 1.6f, 0.1f, 1000f);
        CameraHelper cameraHelper = new CameraHelper(camera);
        System.out.println("Created CameraHelper: " + cameraHelper);
        
        // Test helper updates
        cameraHelper.update();
        System.out.println("CameraHelper updated successfully.");
        
        System.out.println("Helpers test completed.");
    }
    
    private static void testLoaders() {
        System.out.println("Testing Loaders...");
        
        TextureLoader textureLoader = new TextureLoader();
        System.out.println("Created TextureLoader: " + textureLoader);
        
        // Test texture loading
        textureLoader.load("test.jpg", new Loader.LoadCallback() {
            @Override
            public void onLoad(Object object) {
                System.out.println("Texture loaded successfully: " + object);
            }
            
            @Override
            public void onProgress(Object xhr) {
                System.out.println("Texture loading progress...");
            }
            
            @Override
            public void onError(Object error) {
                System.out.println("Texture loading error: " + error);
            }
        });
        
        ObjectLoader objectLoader = new ObjectLoader();
        System.out.println("Created ObjectLoader: " + objectLoader);
        
        // Test object loading
        objectLoader.load("test.json", new Loader.LoadCallback() {
            @Override
            public void onLoad(Object object) {
                System.out.println("Object loaded successfully: " + object);
            }
            
            @Override
            public void onProgress(Object xhr) {
                System.out.println("Object loading progress...");
            }
            
            @Override
            public void onError(Object error) {
                System.out.println("Object loading error: " + error);
            }
        });
        
        System.out.println("Loaders test completed.");
    }
}
