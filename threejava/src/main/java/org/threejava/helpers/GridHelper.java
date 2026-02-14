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
import org.threejava.core.Color;

public class GridHelper extends Object3D {
    
    public GridHelper() {
        this(10, 10);
    }
    
    public GridHelper(float size, int divisions) {
        this(size, divisions, new Color(0x444444), new Color(0x888888));
    }
    
    public GridHelper(float size, int divisions, Color color1, Color color2) {
        BufferGeometry geometry = new BufferGeometry();
        
        int halfSize = (int)(size / 2);
        float step = size / divisions;
        
        float[] positions = new float[(divisions + 1) * 4 * 3];
        int index = 0;
        
        for (int i = -halfSize; i <= halfSize; i += step) {
            positions[index++] = i;
            positions[index++] = 0;
            positions[index++] = -halfSize;
            positions[index++] = i;
            positions[index++] = 0;
            positions[index++] = halfSize;
            
            positions[index++] = -halfSize;
            positions[index++] = 0;
            positions[index++] = i;
            positions[index++] = halfSize;
            positions[index++] = 0;
            positions[index++] = i;
        }
        
        geometry.setAttribute("position", positions);
        
        LineBasicMaterial material = new LineBasicMaterial(color1);
        
        Line grid = new Line(geometry, material);
        add(grid);
        
        // Center line
        BufferGeometry centerGeometry = new BufferGeometry();
        float[] centerPositions = new float[] {
            -halfSize, 0, 0,
            halfSize, 0, 0,
            0, 0, -halfSize,
            0, 0, halfSize
        };
        centerGeometry.setAttribute("position", centerPositions);
        
        LineBasicMaterial centerMaterial = new LineBasicMaterial(color2);
        Line centerLine = new Line(centerGeometry, centerMaterial);
        add(centerLine);
    }
}
