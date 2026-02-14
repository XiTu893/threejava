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
import org.threejava.math.Vector3;
import org.threejava.core.Color;

public class AxisHelper extends Object3D {
    
    public AxisHelper() {
        this(1);
    }
    
    public AxisHelper(float size) {
        BufferGeometry geometry = new BufferGeometry();
        
        float[] positions = new float[] {
            0, 0, 0, size, 0, 0,
            0, 0, 0, 0, size, 0,
            0, 0, 0, 0, 0, size
        };
        
        geometry.setAttribute("position", positions);
        
        LineBasicMaterial xMaterial = new LineBasicMaterial(new Color(1, 0, 0));
        LineBasicMaterial yMaterial = new LineBasicMaterial(new Color(0, 1, 0));
        LineBasicMaterial zMaterial = new LineBasicMaterial(new Color(0, 0, 1));
        
        Line xAxis = new Line(geometry, xMaterial);
        xAxis.drawRangeStart = 0;
        xAxis.drawRangeCount = 2;
        add(xAxis);
        
        Line yAxis = new Line(geometry, yMaterial);
        yAxis.drawRangeStart = 2;
        yAxis.drawRangeCount = 2;
        add(yAxis);
        
        Line zAxis = new Line(geometry, zMaterial);
        zAxis.drawRangeStart = 4;
        zAxis.drawRangeCount = 2;
        add(zAxis);
    }
    
    public void setSize(float size) {
        BufferGeometry geometry = (BufferGeometry) ((Line) children.get(0)).geometry;
        
        float[] positions = new float[] {
            0, 0, 0, size, 0, 0,
            0, 0, 0, 0, size, 0,
            0, 0, 0, 0, 0, size
        };
        
        geometry.setAttribute("position", positions);
    }
}
