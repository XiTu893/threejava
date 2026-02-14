/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.examples;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;
import org.threejava.cameras.PerspectiveCamera;
import org.threejava.core.Scene;
import org.threejava.geometries.BoxGeometry;
import org.threejava.geometries.CircleGeometry;
import org.threejava.geometries.ConeGeometry;
import org.threejava.geometries.CylinderGeometry;
import org.threejava.geometries.PlaneGeometry;
import org.threejava.geometries.SphereGeometry;
import org.threejava.geometries.TorusGeometry;
import org.threejava.geometries.TorusKnotGeometry;
import org.threejava.materials.MeshBasicMaterial;
import org.threejava.objects.Mesh;
import org.threejava.renderers.OpenGLRenderer;
import org.threejava.math.Color;
import org.threejava.math.Vector3;

import java.nio.IntBuffer;

public class ShapesExample {

    private long window;
    private OpenGLRenderer renderer;
    private Scene scene;
    private PerspectiveCamera camera;

    public void run() {
        try {
            init();
            loop();
            cleanup();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 释放GLFW资源
            GLFW.glfwTerminate();
            GLFW.glfwSetErrorCallback(null).free();
        }
    }

    private void init() {
        // 设置错误回调
        GLFWErrorCallback.createPrint(System.err).set();

        // 初始化GLFW
        if (!GLFW.glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        // 配置GLFW窗口
        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_TRUE);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);

        // 创建窗口
        window = GLFW.glfwCreateWindow(800, 600, "ThreeJava Shapes Example", 0, 0);
        if (window == 0) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        // 设置窗口位置
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer pWidth = stack.mallocInt(1);
            IntBuffer pHeight = stack.mallocInt(1);
            GLFW.glfwGetWindowSize(window, pWidth, pHeight);
            GLFWVidMode vidmode = GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor());
            GLFW.glfwSetWindowPos(
                window,
                (vidmode.width() - pWidth.get(0)) / 2,
                (vidmode.height() - pHeight.get(0)) / 2
            );
        }

        // 创建OpenGL上下�?
        GLFW.glfwMakeContextCurrent(window);
        GLFW.glfwSwapInterval(1);
        GLFW.glfwShowWindow(window);

        // 初始化OpenGL
        GL.createCapabilities();

        // 初始化渲染器
        renderer = new OpenGLRenderer();
        renderer.setSize(800, 600);
        renderer.setClearColor(new Color(0x222222));

        // 初始化场�?
        scene = new Scene();

        // 初始化相�?
        camera = new PerspectiveCamera(75, 800.0f / 600.0f, 0.1f, 1000.0f);
        camera.position.set(5, 5, 5);
        camera.lookAt(new Vector3(0, 0, 0));

        // 创建几何�?
        createGeometries();
    }

    private void createGeometries() {
        // 立方�?
        BoxGeometry boxGeometry = new BoxGeometry(1, 1, 1);
        MeshBasicMaterial boxMaterial = new MeshBasicMaterial();
        boxMaterial.color.set(0xff0000);
        boxMaterial.wireframe = true;
        Mesh box = new Mesh(boxGeometry, boxMaterial);
        box.position.set(-3, 1.5, 0);
        scene.add(box);

        // 平面
        PlaneGeometry planeGeometry = new PlaneGeometry(1, 1);
        MeshBasicMaterial planeMaterial = new MeshBasicMaterial();
        planeMaterial.color.set(0x00ff00);
        planeMaterial.wireframe = true;
        Mesh plane = new Mesh(planeGeometry, planeMaterial);
        plane.position.set(-1, 1.5, 0);
        scene.add(plane);

        // 球体
        SphereGeometry sphereGeometry = new SphereGeometry(0.5, 32, 32);
        MeshBasicMaterial sphereMaterial = new MeshBasicMaterial();
        sphereMaterial.color.set(0x0000ff);
        sphereMaterial.wireframe = true;
        Mesh sphere = new Mesh(sphereGeometry, sphereMaterial);
        sphere.position.set(1, 1.5, 0);
        scene.add(sphere);

        // 圆环
        TorusGeometry torusGeometry = new TorusGeometry(0.5, 0.2, 16, 100);
        MeshBasicMaterial torusMaterial = new MeshBasicMaterial();
        torusMaterial.color.set(0xffff00);
        torusMaterial.wireframe = true;
        Mesh torus = new Mesh(torusGeometry, torusMaterial);
        torus.position.set(3, 1.5, 0);
        scene.add(torus);

        // 圆锥
        ConeGeometry coneGeometry = new ConeGeometry(0.5, 1, 32);
        MeshBasicMaterial coneMaterial = new MeshBasicMaterial();
        coneMaterial.color.set(0xff00ff);
        coneMaterial.wireframe = true;
        Mesh cone = new Mesh(coneGeometry, coneMaterial);
        cone.position.set(-3, -1.5, 0);
        scene.add(cone);

        // 圆柱�?
        CylinderGeometry cylinderGeometry = new CylinderGeometry(0.5, 0.5, 1, 32);
        MeshBasicMaterial cylinderMaterial = new MeshBasicMaterial();
        cylinderMaterial.color.set(0x00ffff);
        cylinderMaterial.wireframe = true;
        Mesh cylinder = new Mesh(cylinderGeometry, cylinderMaterial);
        cylinder.position.set(-1, -1.5, 0);
        scene.add(cylinder);

        // 圆环�?
        TorusKnotGeometry torusKnotGeometry = new TorusKnotGeometry(0.5, 0.15, 100, 16);
        MeshBasicMaterial torusKnotMaterial = new MeshBasicMaterial();
        torusKnotMaterial.color.set(0x800080);
        torusKnotMaterial.wireframe = true;
        Mesh torusKnot = new Mesh(torusKnotGeometry, torusKnotMaterial);
        torusKnot.position.set(1, -1.5, 0);
        scene.add(torusKnot);

        // �?
        CircleGeometry circleGeometry = new CircleGeometry(0.5, 32);
        MeshBasicMaterial circleMaterial = new MeshBasicMaterial();
        circleMaterial.color.set(0x808000);
        circleMaterial.wireframe = true;
        Mesh circle = new Mesh(circleGeometry, circleMaterial);
        circle.position.set(3, -1.5, 0);
        scene.add(circle);
    }

    private void loop() {
        // 渲染循环
        while (!GLFW.glfwWindowShouldClose(window)) {
            // 清除屏幕
            renderer.clear();

            // 渲染场景
            renderer.render(scene, camera);

            // 交换缓冲�?
            GLFW.glfwSwapBuffers(window);

            // 处理事件
            GLFW.glfwPollEvents();
        }
    }

    private void cleanup() {
        // 释放资源
        renderer.dispose();
    }

    public static void main(String[] args) {
        new ShapesExample().run();
    }
}
