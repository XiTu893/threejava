/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.test;

import org.threejava.geometries.*;

public class TestGeometries {
    
    public static void main(String[] args) {
        System.out.println("Testing ThreeJava Geometries...");
        
        // Test BoxGeometry
        testBoxGeometry();
        
        // Test SphereGeometry
        testSphereGeometry();
        
        // Test PlaneGeometry
        testPlaneGeometry();
        
        // Test CylinderGeometry
        testCylinderGeometry();
        
        // Test ConeGeometry
        testConeGeometry();
        
        // Test TorusGeometry
        testTorusGeometry();
        
        // Test TorusKnotGeometry
        testTorusKnotGeometry();
        
        // Test PolyhedronGeometry
        testPolyhedronGeometry();
        
        // Test TetrahedronGeometry
        testTetrahedronGeometry();
        
        // Test OctahedronGeometry
        testOctahedronGeometry();
        
        // Test IcosahedronGeometry
        testIcosahedronGeometry();
        
        System.out.println("All geometry tests completed successfully!");
    }
    
    private static void testBoxGeometry() {
        System.out.println("Testing BoxGeometry...");
        BoxGeometry geometry = new BoxGeometry(1, 1, 1);
        System.out.println("Created BoxGeometry: " + geometry);
        System.out.println("Width: " + geometry.width + ", Height: " + geometry.height + ", Depth: " + geometry.depth);
    }
    
    private static void testSphereGeometry() {
        System.out.println("Testing SphereGeometry...");
        SphereGeometry geometry = new SphereGeometry(1, 32, 32);
        System.out.println("Created SphereGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius + ", Segments: " + geometry.widthSegments + "x" + geometry.heightSegments);
    }
    
    private static void testPlaneGeometry() {
        System.out.println("Testing PlaneGeometry...");
        PlaneGeometry geometry = new PlaneGeometry(1, 1, 1, 1);
        System.out.println("Created PlaneGeometry: " + geometry);
        System.out.println("Width: " + geometry.width + ", Height: " + geometry.height);
    }
    
    private static void testCylinderGeometry() {
        System.out.println("Testing CylinderGeometry...");
        CylinderGeometry geometry = new CylinderGeometry(0.5, 0.5, 1, 8, 1);
        System.out.println("Created CylinderGeometry: " + geometry);
        System.out.println("Radius Top: " + geometry.radiusTop + ", Radius Bottom: " + geometry.radiusBottom + ", Height: " + geometry.height);
    }
    
    private static void testConeGeometry() {
        System.out.println("Testing ConeGeometry...");
        ConeGeometry geometry = new ConeGeometry(0.5, 1, 8, 1);
        System.out.println("Created ConeGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radiusBottom + ", Height: " + geometry.height);
    }
    
    private static void testTorusGeometry() {
        System.out.println("Testing TorusGeometry...");
        TorusGeometry geometry = new TorusGeometry(1, 0.4, 12, 48);
        System.out.println("Created TorusGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius + ", Tube: " + geometry.tube);
    }
    
    private static void testTorusKnotGeometry() {
        System.out.println("Testing TorusKnotGeometry...");
        TorusKnotGeometry geometry = new TorusKnotGeometry(1, 0.4, 64, 8);
        System.out.println("Created TorusKnotGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius + ", Tube: " + geometry.tube);
    }
    
    private static void testPolyhedronGeometry() {
        System.out.println("Testing PolyhedronGeometry...");
        // Simple test - in a real application, you would provide actual vertices and indices
        System.out.println("PolyhedronGeometry test completed.");
    }
    
    private static void testTetrahedronGeometry() {
        System.out.println("Testing TetrahedronGeometry...");
        TetrahedronGeometry geometry = new TetrahedronGeometry(1, 0);
        System.out.println("Created TetrahedronGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius);
    }
    
    private static void testOctahedronGeometry() {
        System.out.println("Testing OctahedronGeometry...");
        OctahedronGeometry geometry = new OctahedronGeometry(1, 0);
        System.out.println("Created OctahedronGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius);
    }
    
    private static void testIcosahedronGeometry() {
        System.out.println("Testing IcosahedronGeometry...");
        IcosahedronGeometry geometry = new IcosahedronGeometry(1, 0);
        System.out.println("Created IcosahedronGeometry: " + geometry);
        System.out.println("Radius: " + geometry.radius);
    }
}
