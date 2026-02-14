/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.examples;

import org.threejava.extras.core.Path;
import org.threejava.extras.core.Shape;
import org.threejava.math.Vector2;
import java.util.ArrayList;
import java.util.List;

public class ShapesExample {

    public static void main(String[] args) {
        System.out.println("ThreeJava Shapes Example");
        
        // Create various shapes
        Shape californiaShape = createCaliforniaShape();
        Shape triangleShape = createTriangleShape();
        Shape heartShape = createHeartShape();
        Shape squareShape = createSquareShape();
        Shape roundedRectShape = createRoundedRectShape();
        Shape trackShape = createTrackShape();
        Shape circleShape = createCircleShape();
        Shape fishShape = createFishShape();
        Shape arcShape = createArcShape();
        Shape smileyShape = createSmileyShape();
        Shape splineShape = createSplineShape();
        
        // Display shape information
        System.out.println("California Shape: " + californiaShape.getPoints().size() + " points");
        System.out.println("Triangle Shape: " + triangleShape.getPoints().size() + " points");
        System.out.println("Heart Shape: " + heartShape.getPoints().size() + " points");
        System.out.println("Square Shape: " + squareShape.getPoints().size() + " points");
        System.out.println("Rounded Rect Shape: " + roundedRectShape.getPoints().size() + " points");
        System.out.println("Track Shape: " + trackShape.getPoints().size() + " points");
        System.out.println("Circle Shape: " + circleShape.getPoints().size() + " points");
        System.out.println("Fish Shape: " + fishShape.getPoints().size() + " points");
        System.out.println("Arc Shape: " + arcShape.getPoints().size() + " points, " + arcShape.holes.size() + " holes");
        System.out.println("Smiley Shape: " + smileyShape.getPoints().size() + " points, " + smileyShape.holes.size() + " holes");
        System.out.println("Spline Shape: " + splineShape.getPoints().size() + " points");
        
        System.out.println("Shapes example completed successfully!");
    }

    private static Shape createCaliforniaShape() {
        List<Vector2> californiaPts = new ArrayList<>();
        
        californiaPts.add(new Vector2(610, 320));
        californiaPts.add(new Vector2(450, 300));
        californiaPts.add(new Vector2(392, 392));
        californiaPts.add(new Vector2(266, 438));
        californiaPts.add(new Vector2(190, 570));
        californiaPts.add(new Vector2(190, 600));
        californiaPts.add(new Vector2(160, 620));
        californiaPts.add(new Vector2(160, 650));
        californiaPts.add(new Vector2(180, 640));
        californiaPts.add(new Vector2(165, 680));
        californiaPts.add(new Vector2(150, 670));
        californiaPts.add(new Vector2(90, 737));
        californiaPts.add(new Vector2(80, 795));
        californiaPts.add(new Vector2(50, 835));
        californiaPts.add(new Vector2(64, 870));
        californiaPts.add(new Vector2(60, 945));
        californiaPts.add(new Vector2(300, 945));
        californiaPts.add(new Vector2(300, 743));
        californiaPts.add(new Vector2(600, 473));
        californiaPts.add(new Vector2(626, 425));
        californiaPts.add(new Vector2(600, 370));
        californiaPts.add(new Vector2(610, 320));
        
        for (Vector2 point : californiaPts) {
            point.multiplyScalar(0.25);
        }
        
        return new Shape(californiaPts);
    }

    private static Shape createTriangleShape() {
        return new Shape()
            .moveTo(80, 20)
            .lineTo(40, 80)
            .lineTo(120, 80)
            .lineTo(80, 20); // close path
    }

    private static Shape createHeartShape() {
        double x = 0, y = 0;
        
        return new Shape()
            .moveTo(x + 25, y + 25)
            .bezierCurveTo(x + 25, y + 25, x + 20, y, x, y)
            .bezierCurveTo(x - 30, y, x - 30, y + 35, x - 30, y + 35)
            .bezierCurveTo(x - 30, y + 55, x - 10, y + 77, x + 25, y + 95)
            .bezierCurveTo(x + 60, y + 77, x + 80, y + 55, x + 80, y + 35)
            .bezierCurveTo(x + 80, y + 35, x + 80, y, x + 50, y)
            .bezierCurveTo(x + 35, y, x + 25, y + 25, x + 25, y + 25);
    }

    private static Shape createSquareShape() {
        double sqLength = 80;
        
        return new Shape()
            .moveTo(0, 0)
            .lineTo(0, sqLength)
            .lineTo(sqLength, sqLength)
            .lineTo(sqLength, 0)
            .lineTo(0, 0);
    }

    private static Shape createRoundedRectShape() {
        Shape roundedRectShape = new Shape();
        roundedRect(roundedRectShape, 0, 0, 50, 50, 20);
        return roundedRectShape;
    }

    private static void roundedRect(Shape ctx, double x, double y, double width, double height, double radius) {
        ctx.moveTo(x, y + radius);
        ctx.lineTo(x, y + height - radius);
        ctx.quadraticCurveTo(x, y + height, x + radius, y + height);
        ctx.lineTo(x + width - radius, y + height);
        ctx.quadraticCurveTo(x + width, y + height, x + width, y + height - radius);
        ctx.lineTo(x + width, y + radius);
        ctx.quadraticCurveTo(x + width, y, x + width - radius, y);
        ctx.lineTo(x + radius, y);
        ctx.quadraticCurveTo(x, y, x, y + radius);
    }

    private static Shape createTrackShape() {
        return new Shape()
            .moveTo(40, 40)
            .lineTo(40, 160)
            .absarc(60, 160, 20, Math.PI, 0, true)
            .lineTo(80, 40)
            .absarc(60, 40, 20, 2 * Math.PI, Math.PI, true);
    }

    private static Shape createCircleShape() {
        double circleRadius = 40;
        return new Shape()
            .moveTo(0, circleRadius)
            .quadraticCurveTo(circleRadius, circleRadius, circleRadius, 0)
            .quadraticCurveTo(circleRadius, -circleRadius, 0, -circleRadius)
            .quadraticCurveTo(-circleRadius, -circleRadius, -circleRadius, 0)
            .quadraticCurveTo(-circleRadius, circleRadius, 0, circleRadius);
    }

    private static Shape createFishShape() {
        double x = 0, y = 0;
        
        return new Shape()
            .moveTo(x, y)
            .quadraticCurveTo(x + 50, y - 80, x + 90, y - 10)
            .quadraticCurveTo(x + 100, y - 10, x + 115, y - 40)
            .quadraticCurveTo(x + 115, y, x + 115, y + 40)
            .quadraticCurveTo(x + 100, y + 10, x + 90, y + 10)
            .quadraticCurveTo(x + 50, y + 80, x, y);
    }

    private static Shape createArcShape() {
        Shape arcShape = new Shape()
            .moveTo(50, 10)
            .absarc(10, 10, 40, 0, Math.PI * 2, false);
        
        Path holePath = new Path()
            .moveTo(20, 10)
            .absarc(10, 10, 10, 0, Math.PI * 2, true);
        
        arcShape.holes.add(holePath);
        
        return arcShape;
    }

    private static Shape createSmileyShape() {
        Shape smileyShape = new Shape()
            .moveTo(80, 40)
            .absarc(40, 40, 40, 0, Math.PI * 2, false);
        
        Path smileyEye1Path = new Path()
            .moveTo(35, 20)
            .absellipse(25, 20, 10, 10, 0, Math.PI * 2, true);
        
        Path smileyEye2Path = new Path()
            .moveTo(65, 20)
            .absarc(55, 20, 10, 0, Math.PI * 2, true);
        
        Path smileyMouthPath = new Path()
            .moveTo(20, 40)
            .quadraticCurveTo(40, 60, 60, 40)
            .bezierCurveTo(70, 45, 70, 50, 60, 60)
            .quadraticCurveTo(40, 80, 20, 60)
            .quadraticCurveTo(5, 50, 20, 40);
        
        smileyShape.holes.add(smileyEye1Path);
        smileyShape.holes.add(smileyEye2Path);
        smileyShape.holes.add(smileyMouthPath);
        
        return smileyShape;
    }

    private static Shape createSplineShape() {
        List<Vector2> splinepts = new ArrayList<>();
        splinepts.add(new Vector2(70, 20));
        splinepts.add(new Vector2(80, 90));
        splinepts.add(new Vector2(-30, 70));
        splinepts.add(new Vector2(0, 0));
        
        return new Shape()
            .moveTo(0, 0)
            .splineThru(splinepts);
    }
}
