/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.examples;

import org.threejava.materials.MeshBasicMaterial;
import org.threejava.materials.MeshPhongMaterial;
import org.threejava.materials.MeshStandardMaterial;
import org.threejava.materials.LineBasicMaterial;
import org.threejava.materials.PointsMaterial;
import org.threejava.renderers.OpenGLRenderer;
import org.threejava.math.Color;

public class MaterialsExample {

    public static void main(String[] args) {
        System.out.println("ThreeJava Materials Example");
        
        // 创建不同类型的材�?
        createBasicMaterials();
        createPhongMaterials();
        createStandardMaterials();
        createLineMaterials();
        createPointsMaterials();
        
        // 创建渲染�?
        createRenderer();
        
        System.out.println("Materials example completed successfully!");
    }

    private static void createBasicMaterials() {
        System.out.println("\n=== MeshBasicMaterial ===");
        
        // 创建基础材质
        MeshBasicMaterial basicMaterial = new MeshBasicMaterial();
        System.out.println("Created MeshBasicMaterial with default parameters");
        System.out.println("Color: " + basicMaterial.color.getHexString());
        System.out.println("Wireframe: " + basicMaterial.wireframe);
        
        // 创建带参数的基础材质
        MeshBasicMaterial coloredMaterial = new MeshBasicMaterial(null);
        coloredMaterial.color.set(0xff0000); // 红色
        coloredMaterial.wireframe = true;
        System.out.println("\nCreated MeshBasicMaterial with custom parameters");
        System.out.println("Color: " + coloredMaterial.color.getHexString());
        System.out.println("Wireframe: " + coloredMaterial.wireframe);
    }

    private static void createPhongMaterials() {
        System.out.println("\n=== MeshPhongMaterial ===");
        
        // 创建Phong材质
        MeshPhongMaterial phongMaterial = new MeshPhongMaterial();
        System.out.println("Created MeshPhongMaterial with default parameters");
        System.out.println("Color: " + phongMaterial.color.getHexString());
        System.out.println("Specular: " + phongMaterial.specular.getHexString());
        System.out.println("Shininess: " + phongMaterial.shininess);
        
        // 创建带参数的Phong材质
        MeshPhongMaterial shinyMaterial = new MeshPhongMaterial(null);
        shinyMaterial.color.set(0x00ff00); // 绿色
        shinyMaterial.specular.set(0xffffff); // 白色高光
        shinyMaterial.shininess = 100; // 更亮的高�?
        System.out.println("\nCreated MeshPhongMaterial with custom parameters");
        System.out.println("Color: " + shinyMaterial.color.getHexString());
        System.out.println("Specular: " + shinyMaterial.specular.getHexString());
        System.out.println("Shininess: " + shinyMaterial.shininess);
    }

    private static void createStandardMaterials() {
        System.out.println("\n=== MeshStandardMaterial ===");
        
        // 创建Standard材质
        MeshStandardMaterial standardMaterial = new MeshStandardMaterial();
        System.out.println("Created MeshStandardMaterial with default parameters");
        System.out.println("Color: " + standardMaterial.color.getHexString());
        System.out.println("Roughness: " + standardMaterial.roughness);
        System.out.println("Metalness: " + standardMaterial.metalness);
        
        // 创建带参数的Standard材质
        MeshStandardMaterial metallicMaterial = new MeshStandardMaterial(null);
        metallicMaterial.color.set(0xffffff); // 白色
        metallicMaterial.roughness = 0.2; // 较光�?
        metallicMaterial.metalness = 0.8; // 金属质感
        System.out.println("\nCreated MeshStandardMaterial with custom parameters");
        System.out.println("Color: " + metallicMaterial.color.getHexString());
        System.out.println("Roughness: " + metallicMaterial.roughness);
        System.out.println("Metalness: " + metallicMaterial.metalness);
    }

    private static void createLineMaterials() {
        System.out.println("\n=== LineBasicMaterial ===");
        
        // 创建线材�?
        LineBasicMaterial lineMaterial = new LineBasicMaterial();
        System.out.println("Created LineBasicMaterial with default parameters");
        System.out.println("Color: " + lineMaterial.color.getHexString());
        System.out.println("Linewidth: " + lineMaterial.linewidth);
        
        // 创建带参数的线材�?
        LineBasicMaterial thickLineMaterial = new LineBasicMaterial(null);
        thickLineMaterial.color.set(0x0000ff); // 蓝色
        thickLineMaterial.linewidth = 3;
        System.out.println("\nCreated LineBasicMaterial with custom parameters");
        System.out.println("Color: " + thickLineMaterial.color.getHexString());
        System.out.println("Linewidth: " + thickLineMaterial.linewidth);
    }

    private static void createPointsMaterials() {
        System.out.println("\n=== PointsMaterial ===");
        
        // 创建点材�?
        PointsMaterial pointsMaterial = new PointsMaterial();
        System.out.println("Created PointsMaterial with default parameters");
        System.out.println("Color: " + pointsMaterial.color.getHexString());
        System.out.println("Size: " + pointsMaterial.size);
        
        // 创建带参数的点材�?
        PointsMaterial bigPointsMaterial = new PointsMaterial(null);
        bigPointsMaterial.color.set(0xffff00); // 黄色
        bigPointsMaterial.size = 10;
        System.out.println("\nCreated PointsMaterial with custom parameters");
        System.out.println("Color: " + bigPointsMaterial.color.getHexString());
        System.out.println("Size: " + bigPointsMaterial.size);
    }

    private static void createRenderer() {
        System.out.println("\n=== OpenGLRenderer ===");
        
        // 创建OpenGL渲染�?
        OpenGLRenderer renderer = new OpenGLRenderer();
        System.out.println("Created OpenGLRenderer with default parameters");
        
        // 设置渲染器大�?
        renderer.setSize(800, 600);
        System.out.println("Set renderer size to 800x600");
        
        // 设置像素�?
        renderer.setPixelRatio(1.0);
        System.out.println("Set pixel ratio to 1.0");
    }
}
