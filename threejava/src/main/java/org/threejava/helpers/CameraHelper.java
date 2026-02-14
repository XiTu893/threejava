/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.helpers;

import org.threejava.core.Object3D;
import org.threejava.geometries.BufferGeometry;
import org.threejava.materials.LineBasicMaterial;
import org.threejava.objects.Line;
import org.threejava.cameras.Camera;
import org.threejava.math.Vector3;
import org.threejava.core.Color;

public class CameraHelper extends Object3D {
    
    private Camera camera;
    private Line line;
    
    public CameraHelper(Camera camera) {
        this.camera = camera;
        
        BufferGeometry geometry = new BufferGeometry();
        LineBasicMaterial material = new LineBasicMaterial(new Color(0xffffff));
        
        line = new Line(geometry, material);
        add(line);
        
        update();
    }
    
    public void update() {
        if (camera == null) return;
        
        // Simple implementation - in a real 3D engine, this would draw the camera's frustum
        // For now, we'll just draw a simple representation
        BufferGeometry geometry = (BufferGeometry) line.geometry;
        
        float[] positions = new float[] {
            0, 0, 0, 1, 0, 0,
            0, 0, 0, 0, 1, 0,
            0, 0, 0, 0, 0, -1
        };
        
        geometry.setAttribute("position", positions);
        
        // Match the helper's position and rotation to the camera
        position.copy(camera.position);
        rotation.copy(camera.rotation);
    }
    
    public void setCamera(Camera camera) {
        this.camera = camera;
        update();
    }
    
    public Camera getCamera() {
        return camera;
    }
}
