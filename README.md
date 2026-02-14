# ThreeJava

ThreeJava是一个基于three.js设计的Java 3D库，使用OpenGL和OpenGL ES进行渲染。该库保持了three.js清晰明了的类设计，方便开发者在Java项目中使用。

## 项目简介

ThreeJava旨在为Java开发者提供一个与three.js API风格一致的3D库，使开发者能够在Java环境中轻松创建和管理3D场景。该库支持OpenGL和OpenGL ES渲染，可用于桌面和移动设备。

## 已实现功能

### 核心系统
- **核心类**：EventDispatcher, Layers, Object3D, BufferGeometry, Scene
- **数学工具**：Vector2, Vector3, Vector4, Matrix3, Matrix4, Quaternion, Euler, Spherical, Cylindrical, MathUtils
- **事件系统**：支持自定义事件和监听器
- **物体层级**：支持复杂的3D场景构建

### 渲染系统
- **OpenGLRenderer**：基于OpenGL的渲染器
- **OpenGLESRenderer**：基于OpenGL ES的渲染器
- **着色器系统**：支持GLSL着色器文件

### 相机系统
- **Camera**：相机基类
- **PerspectiveCamera**：透视相机
- **OrthographicCamera**：正交相机

### 几何体系统
- **BoxGeometry**：立方体几何体
- **SphereGeometry**：球体几何体
- **PlaneGeometry**：平面几何体
- **CylinderGeometry**：圆柱体几何体
- **ConeGeometry**：圆锥体几何体
- **TorusGeometry**：圆环几何体
- **TorusKnotGeometry**： torus knot几何体
- **PolyhedronGeometry**：多面体几何体
- **TetrahedronGeometry**：四面体几何体
- **OctahedronGeometry**：八面体几何体
- **IcosahedronGeometry**：二十面体几何体

### 材质系统
- **Material**：材质基类
- **MeshBasicMaterial**：基础网格材质
- **MeshPhongMaterial**：Phong光照材质
- **MeshStandardMaterial**：PBR材质
- **LineBasicMaterial**：基础线条材质
- **PointsMaterial**：点材质

### 灯光系统
- **Light**：灯光基类
- **AmbientLight**：环境光
- **DirectionalLight**：方向光
- **PointLight**：点光源
- **SpotLight**：聚光灯

### 纹理系统
- **Texture**：纹理基类
- **CanvasTexture**：画布纹理
- **CubeTexture**：立方体贴图
- **DataTexture**：数据纹理
- **WebGLRenderTarget**：渲染目标

### 加载器系统
- **Loader**：加载器基类
- **TextureLoader**：纹理加载器
- **ObjectLoader**：对象加载器

### 动画系统
- **AnimationMixer**：动画混合器
- **AnimationAction**：动画动作
- **AnimationClip**：动画剪辑
- **AnimationTrack**：动画轨道

### 音频系统
- **Audio**：音频基类
- **AudioListener**：音频监听器
- **PositionalAudio**：位置音频

### 辅助工具
- **AxisHelper**：坐标轴辅助
- **GridHelper**：网格辅助
- **CameraHelper**：相机辅助

### 曲线系统
- **Curve**：曲线基类
- **CurvePath**：曲线路径
- **Path**：路径
- **Shape**：形状
- **各种曲线实现**：ArcCurve, CatmullRomCurve3, CubicBezierCurve, 等

## 项目结构

```
threejava/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/
│   │   │       └── threejava/
│   │   │           ├── animation/     # 动画系统
│   │   │           ├── audio/         # 音频系统
│   │   │           ├── cameras/       # 相机系统
│   │   │           ├── core/          # 核心类
│   │   │           ├── examples/      # 示例代码
│   │   │           ├── extras/        # 额外功能
│   │   │           ├── geometries/     # 几何体系统
│   │   │           ├── helpers/        # 辅助工具
│   │   │           ├── lights/         # 灯光系统
│   │   │           ├── loaders/        # 加载器系统
│   │   │           ├── materials/      # 材质系统
│   │   │           ├── math/           # 数学工具
│   │   │           ├── renderers/      # 渲染系统
│   │   │           ├── test/           # 测试代码
│   │   │           └── textures/       # 纹理系统
│   │   └── resources/
│   └── test/
├── doc/                  # 文档和three.js源码参考
│   └── three.js-master/
├── examples/              # 示例代码
├── pom.xml               # Maven配置文件
└── README.md             # 项目说明文件
```

## 技术栈

- **Java 11+**：基础编程语言
- **LWJGL 3.3.3**：Lightweight Java Game Library，提供OpenGL和OpenGL ES绑定
- **Maven**：项目构建和依赖管理
- **OpenGL/OpenGL ES**：图形渲染API
- **GLSL**：着色器语言

## 依赖项

- **JUnit 4.13.2**：用于单元测试
- **LWJGL 3.3.3**：提供OpenGL和OpenGL ES绑定
  - lwjgl
  - lwjgl-glfw
  - lwjgl-opengl
  - lwjgl-opengles
  - lwjgl-stb
  - lwjgl-assimp

## 构建项目

```bash
# 编译项目
mvn compile

# 运行测试
mvn test

# 构建JAR包
mvn package

# 安装到本地仓库
mvn install
```

## 使用示例

### 基本场景创建

```java
import org.threejava.core.Scene;
import org.threejava.cameras.PerspectiveCamera;
import org.threejava.geometries.BoxGeometry;
import org.threejava.materials.MeshBasicMaterial;
import org.threejava.objects.Mesh;
import org.threejava.renderers.OpenGLRenderer;
import org.threejava.math.Color;
import org.threejava.math.Vector3;

public class BasicExample {
    public static void main(String[] args) {
        // 初始化渲染器
        OpenGLRenderer renderer = new OpenGLRenderer();
        renderer.setSize(800, 600);
        renderer.setClearColor(new Color(0x222222));
        
        // 创建场景
        Scene scene = new Scene();
        
        // 创建相机
        PerspectiveCamera camera = new PerspectiveCamera(75, 800.0f / 600.0f, 0.1f, 1000.0f);
        camera.position.set(5, 5, 5);
        camera.lookAt(new Vector3(0, 0, 0));
        
        // 创建几何体和材质
        BoxGeometry geometry = new BoxGeometry(1, 1, 1);
        MeshBasicMaterial material = new MeshBasicMaterial();
        material.color.set(0xff0000);
        material.wireframe = true;
        
        // 创建网格并添加到场景
        Mesh cube = new Mesh(geometry, material);
        scene.add(cube);
        
        // 渲染场景
        renderer.render(scene, camera);
    }
}
```

### 几何体示例

```java
import org.threejava.core.Scene;
import org.threejava.cameras.PerspectiveCamera;
import org.threejava.geometries.*;
import org.threejava.materials.MeshBasicMaterial;
import org.threejava.objects.Mesh;
import org.threejava.renderers.OpenGLRenderer;
import org.threejava.math.Color;
import org.threejava.math.Vector3;

public class GeometriesExample {
    public static void main(String[] args) {
        // 初始化渲染器
        OpenGLRenderer renderer = new OpenGLRenderer();
        renderer.setSize(800, 600);
        renderer.setClearColor(new Color(0x222222));
        
        // 创建场景
        Scene scene = new Scene();
        
        // 创建相机
        PerspectiveCamera camera = new PerspectiveCamera(75, 800.0f / 600.0f, 0.1f, 1000.0f);
        camera.position.set(10, 10, 10);
        camera.lookAt(new Vector3(0, 0, 0));
        
        // 创建立方体
        BoxGeometry boxGeometry = new BoxGeometry(1, 1, 1);
        MeshBasicMaterial boxMaterial = new MeshBasicMaterial();
        boxMaterial.color.set(0xff0000);
        boxMaterial.wireframe = true;
        Mesh box = new Mesh(boxGeometry, boxMaterial);
        box.position.set(-3, 1.5, 0);
        scene.add(box);
        
        // 创建球体
        SphereGeometry sphereGeometry = new SphereGeometry(0.5, 32, 32);
        MeshBasicMaterial sphereMaterial = new MeshBasicMaterial();
        sphereMaterial.color.set(0x00ff00);
        sphereMaterial.wireframe = true;
        Mesh sphere = new Mesh(sphereGeometry, sphereMaterial);
        sphere.position.set(0, 1.5, 0);
        scene.add(sphere);
        
        // 创建 torus
        TorusGeometry torusGeometry = new TorusGeometry(0.5, 0.2, 16, 100);
        MeshBasicMaterial torusMaterial = new MeshBasicMaterial();
        torusMaterial.color.set(0x0000ff);
        torusMaterial.wireframe = true;
        Mesh torus = new Mesh(torusGeometry, torusMaterial);
        torus.position.set(3, 1.5, 0);
        scene.add(torus);
        
        // 渲染场景
        renderer.render(scene, camera);
    }
}
```

### 灯光和材质示例

```java
import org.threejava.core.Scene;
import org.threejava.cameras.PerspectiveCamera;
import org.threejava.geometries.SphereGeometry;
import org.threejava.materials.MeshPhongMaterial;
import org.threejava.objects.Mesh;
import org.threejava.renderers.OpenGLRenderer;
import org.threejava.lights.DirectionalLight;
import org.threejava.math.Color;
import org.threejava.math.Vector3;

public class LightsExample {
    public static void main(String[] args) {
        // 初始化渲染器
        OpenGLRenderer renderer = new OpenGLRenderer();
        renderer.setSize(800, 600);
        renderer.setClearColor(new Color(0x222222));
        
        // 创建场景
        Scene scene = new Scene();
        
        // 创建相机
        PerspectiveCamera camera = new PerspectiveCamera(75, 800.0f / 600.0f, 0.1f, 1000.0f);
        camera.position.set(5, 5, 5);
        camera.lookAt(new Vector3(0, 0, 0));
        
        // 创建方向光
        DirectionalLight light = new DirectionalLight(new Color(0xffffff), 1.0f);
        light.position.set(5, 5, 5);
        scene.add(light);
        
        // 创建球体
        SphereGeometry geometry = new SphereGeometry(1, 32, 32);
        MeshPhongMaterial material = new MeshPhongMaterial();
        material.color.set(0xff0000);
        Mesh sphere = new Mesh(geometry, material);
        scene.add(sphere);
        
        // 渲染场景
        renderer.render(scene, camera);
    }
}
```

## 示例目录

项目包含以下示例：

### ShapesExample.java

该示例展示了如何创建和渲染各种几何体，包括立方体、平面、球体、圆环、圆锥、圆柱、 torus knot 和圆形。

**运行方式**：
```bash
# 编译并运行示例
mvn compile exec:java -Dexec.mainClass="org.threejava.examples.ShapesExample"
```

## 设计理念

ThreeJava遵循three.js的设计理念，保持了以下特点：

1. **清晰的类结构**：采用面向对象的设计，类职责明确，层次清晰
2. **流畅的API**：支持方法链式调用，提高代码可读性
3. **高效的数学运算**：优化了向量、矩阵等数学运算的性能
4. **灵活的物体层级**：支持复杂的3D场景构建
5. **事件驱动**：提供事件分发系统，支持自定义事件
6. **跨平台渲染**：支持OpenGL和OpenGL ES，可在不同设备上运行

## 许可证

```
/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
```

本项目采用GPL v2许可证。

## 参考资料

- [three.js官方文档](https://threejs.org/docs/)
- [three.js源码](https://github.com/mrdoob/three.js)
- [LWJGL文档](https://www.lwjgl.org/documentation)

## 联系方式

- GitHub: [https://github.com/XiTu893/threejava](https://github.com/XiTu893/threejava)
- 邮箱: 28491599@qq.com