/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers;

import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;
import org.threejava.core.Object3D;
import org.threejava.core.Scene;
import org.threejava.cameras.Camera;
import org.threejava.geometries.BufferGeometry;
import org.threejava.materials.Material;
import org.threejava.math.Color;
import org.threejava.math.Matrix4;
import org.threejava.math.Vector4;
import org.threejava.renderers.opengl.OpenGLState;
import org.threejava.renderers.opengl.OpenGLExtensions;
import org.threejava.renderers.opengl.OpenGLInfo;
import org.threejava.renderers.opengl.OpenGLProperties;
import org.threejava.renderers.opengl.OpenGLProgram;
import org.threejava.renderers.opengl.OpenGLTextures;
import org.threejava.renderers.opengl.OpenGLGeometries;
import org.threejava.renderers.opengl.OpenGLObjects;
import org.threejava.renderers.opengl.OpenGLPrograms;
import org.threejava.renderers.opengl.OpenGLMaterials;
import org.threejava.renderers.opengl.OpenGLRenderLists;
import org.threejava.renderers.opengl.OpenGLRenderStates;
import org.threejava.renderers.opengl.OpenGLShadowMap;
import org.threejava.renderers.opengl.OpenGLBackground;

import java.util.ArrayList;
import java.util.List;

public class OpenGLRenderer {

    public boolean isOpenGLRenderer = true;
    public String type = "OpenGLRenderer";

    // 渲染器参�?
    private boolean antialias = false;
    private boolean alpha = false;
    private boolean depth = true;
    private boolean stencil = false;
    private boolean powerPreference = false;
    private boolean premultipliedAlpha = true;
    private boolean preserveDrawingBuffer = false;
    private boolean failIfMajorPerformanceCaveat = false;

    // 渲染器状�?
    private boolean localClippingEnabled = false;
    private boolean autoClear = true;
    private boolean autoClearColor = true;
    private boolean autoClearDepth = true;
    private boolean autoClearStencil = true;
    private boolean sortObjects = true;

    // 渲染器属�?
    private int width = 800;
    private int height = 600;
    private double pixelRatio = 1.0;
    private List<Object> clippingPlanes = new ArrayList<>();
    private int toneMapping = 0; // NoToneMapping
    private double toneMappingExposure = 1.0;
    private double transmissionResolutionScale = 1.0;

    // 内部状�?
    private boolean isContextLost = false;
    private Vector4 viewport = new Vector4(0, 0, width, height);
    private Vector4 scissor = new Vector4(0, 0, width, height);
    private boolean scissorTest = false;
    private Color clearColor = new Color(0x000000);
    private double clearAlpha = 0.0;

    // 缓存
    private Camera currentCamera = null;
    private Object currentRenderTarget = null;
    private int currentActiveCubeFace = 0;
    private int currentActiveMipmapLevel = 0;
    private int currentMaterialId = -1;

    // 辅助对象
    private MemoryStack stack;
    private OpenGLState state;
    private OpenGLExtensions extensions;
    private OpenGLInfo info;
    private OpenGLProperties properties;
    private OpenGLTextures textures;
    private OpenGLGeometries geometries;
    private OpenGLObjects objects;
    private OpenGLPrograms programs;
    private OpenGLMaterials materials;
    private OpenGLRenderLists renderLists;
    private OpenGLRenderStates renderStates;
    private Object clipping;
    private OpenGLShadowMap shadowMap;
    private OpenGLBackground background;

    public OpenGLRenderer() {
        this(null);
    }

    public OpenGLRenderer(Object parameters) {
        // 初始化渲染器参数
        if (parameters != null) {
            // 设置参数
        }
        // 初始化OpenGL上下�?
        initOpenGL();
    }

    private void initOpenGL() {
        // 初始化OpenGL上下�?
        try {
            // 初始化OpenGL
            GL.createCapabilities();
            
            // 初始化辅助对�?
            initGLObjects();
            
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize OpenGL context", e);
        }
    }

    private void initGLObjects() {
        // 初始化辅助对�?
        stack = MemoryStack.stackPush();
        extensions = new OpenGLExtensions();
        state = new OpenGLState(extensions);
        info = new OpenGLInfo();
        properties = new OpenGLProperties();
        
        // 初始化其他辅助对�?
        textures = new OpenGLTextures(extensions, state, properties, info);
        geometries = new OpenGLGeometries(extensions, state, properties, info);
        objects = new OpenGLObjects(extensions, state, properties, info, geometries);
        programs = new OpenGLPrograms(this, extensions, state, properties);
        materials = new OpenGLMaterials(this, properties);
        renderLists = new OpenGLRenderLists();
        renderStates = new OpenGLRenderStates(extensions);
        clipping = null; // 暂时未实�?
        shadowMap = new OpenGLShadowMap(this, objects);
        background = new OpenGLBackground(this, state, objects, alpha, premultipliedAlpha);
    }

    public void setSize(int width, int height) {
        setSize(width, height, true);
    }

    public void setSize(int width, int height, boolean updateStyle) {
        this.width = width;
        this.height = height;
        
        // 设置视口
        setViewport(0, 0, width, height);
    }

    public void setPixelRatio(double pixelRatio) {
        if (pixelRatio <= 0) pixelRatio = 1.0;
        this.pixelRatio = pixelRatio;
        setSize(width, height, false);
    }

    public double getPixelRatio() {
        return pixelRatio;
    }

    public Vector4 getSize(Vector4 target) {
        if (target == null) target = new Vector4();
        return target.set(width, height, 0, 0);
    }

    public Vector4 getDrawingBufferSize(Vector4 target) {
        if (target == null) target = new Vector4();
        return target.set(width * pixelRatio, height * pixelRatio, 0, 0);
    }

    public void setDrawingBufferSize(int width, int height, double pixelRatio) {
        this.width = width;
        this.height = height;
        this.pixelRatio = pixelRatio;
        setViewport(0, 0, width, height);
    }

    public void setViewport(int x, int y, int width, int height) {
        viewport.set(x, y, width, height);
        int px = (int) (x * pixelRatio);
        int py = (int) (y * pixelRatio);
        int pwidth = (int) (width * pixelRatio);
        int pheight = (int) (height * pixelRatio);
        GL11.glViewport(px, py, pwidth, pheight);
    }

    public void setViewport(Vector4 v) {
        setViewport((int) v.x, (int) v.y, (int) v.z, (int) v.w);
    }

    public Vector4 getViewport(Vector4 target) {
        if (target == null) target = new Vector4();
        return target.copy(viewport);
    }

    public void setScissor(int x, int y, int width, int height) {
        scissor.set(x, y, width, height);
        int px = (int) (x * pixelRatio);
        int py = (int) (y * pixelRatio);
        int pwidth = (int) (width * pixelRatio);
        int pheight = (int) (height * pixelRatio);
        GL11.glScissor(px, py, pwidth, pheight);
    }

    public void setScissor(Vector4 v) {
        setScissor((int) v.x, (int) v.y, (int) v.z, (int) v.w);
    }

    public Vector4 getScissor(Vector4 target) {
        if (target == null) target = new Vector4();
        return target.copy(scissor);
    }

    public void setScissorTest(boolean enabled) {
        scissorTest = enabled;
        if (enabled) {
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
        } else {
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
        }
    }

    public boolean getScissorTest() {
        return scissorTest;
    }

    public void setClearColor(Color color, double alpha) {
        clearColor.copy(color);
        clearAlpha = alpha;
        GL11.glClearColor((float) color.r, (float) color.g, (float) color.b, (float) alpha);
    }

    public void setClearColor(Color color) {
        setClearColor(color, 1.0);
    }

    public Color getClearColor(Color target) {
        if (target == null) target = new Color();
        return target.copy(clearColor);
    }

    public double getClearAlpha() {
        return clearAlpha;
    }

    public void setClearAlpha(double alpha) {
        clearAlpha = alpha;
        GL11.glClearColor((float) clearColor.r, (float) clearColor.g, (float) clearColor.b, (float) alpha);
    }

    public void clear() {
        clear(autoClearColor, autoClearDepth, autoClearStencil);
    }

    public void clear(boolean color, boolean depth, boolean stencil) {
        int bits = 0;
        if (color) bits |= GL11.GL_COLOR_BUFFER_BIT;
        if (depth) bits |= GL11.GL_DEPTH_BUFFER_BIT;
        if (stencil) bits |= GL11.GL_STENCIL_BUFFER_BIT;
        GL11.glClear(bits);
    }

    public void clearColor() {
        clear(true, false, false);
    }

    public void clearDepth() {
        clear(false, true, false);
    }

    public void clearStencil() {
        clear(false, false, true);
    }

    public void render(Object scene, Object camera) {
        if (!(camera instanceof Camera)) {
            System.err.println("OpenGLRenderer.render: camera is not an instance of Camera.");
            return;
        }

        if (isContextLost) return;

        Camera cam = (Camera) camera;

        // 更新场景�?
        if (scene instanceof Object3D) {
            Object3D obj = (Object3D) scene;
            if (obj.matrixWorldAutoUpdate) obj.updateMatrixWorld();
        }

        // 更新相机矩阵
        if (cam.parent == null && cam.matrixWorldAutoUpdate) {
            cam.updateMatrixWorld();
        }

        // 渲染场景
        renderScene((Scene) scene, cam);
    }

    private void renderScene(Scene scene, Camera camera) {
        // 初始化渲染状�?
        OpenGLRenderStates.OpenGLRenderState renderState = renderStates.get(scene);
        renderState.init(camera);

        // 初始化渲染列�?
        OpenGLRenderList renderList = renderLists.get(scene);
        renderList.init();

        // 遍历场景对象
        projectObject(scene, camera, 0, sortObjects, renderList, renderState);

        // 完成渲染列表
        renderList.finish();

        // 排序对象
        if (sortObjects) {
            renderList.sort();
        }

        // 渲染背景
        background.render(scene);

        // 渲染阴影
        shadowMap.render(scene, camera);

        // 渲染对象
        renderObjects(renderList, scene, camera);

        // 重置状�?
        resetState();
    }

    private void projectObject(Object3D object, Camera camera, int groupOrder, boolean sortObjects, OpenGLRenderList renderList, OpenGLRenderStates.OpenGLRenderState renderState) {
        if (!object.visible) return;

        // 检查图层可见�?
        if (!object.layers.test(camera.layers)) return;

        // 处理不同类型的对�?
        if (object instanceof Scene) {
            // 处理场景
        } else if (object instanceof org.threejava.lights.Light) {
            // 处理光源
            renderState.pushLight((org.threejava.lights.Light) object);
        } else if (object instanceof org.threejava.objects.Mesh || object instanceof org.threejava.objects.Line || object instanceof org.threejava.objects.Points) {
            // 处理可渲染对�?
            BufferGeometry geometry = objects.update(object);
            Material material = object.material;

            if (material != null && material.visible) {
                // 计算排序距离
                double sortDistance = 0;
                if (sortObjects) {
                    // 计算对象到相机的距离
                    Vector4 position = new Vector4();
                    position.setFromMatrixPosition(object.matrixWorld);
                    sortDistance = position.distanceToSquared(new Vector4(camera.position.x, camera.position.y, camera.position.z, 1.0));
                }

                renderList.push(object, geometry, material, groupOrder, sortDistance, null);
            }
        }

        // 递归处理子对�?
        for (Object3D child : object.children) {
            projectObject(child, camera, groupOrder, sortObjects, renderList, renderState);
        }
    }

    private void renderObjects(OpenGLRenderList renderList, Scene scene, Camera camera) {
        // 渲染不透明对象
        for (OpenGLRenderList.OpenGLRenderItem item : renderList.getOpaque()) {
            renderObject(item, scene, camera);
        }

        // 渲染 transmissive 对象
        for (OpenGLRenderList.OpenGLRenderItem item : renderList.getTransmissive()) {
            renderObject(item, scene, camera);
        }

        // 渲染半透明对象
        for (OpenGLRenderList.OpenGLRenderItem item : renderList.getTransparent()) {
            renderObject(item, scene, camera);
        }
    }

    private void renderObject(OpenGLRenderList.OpenGLRenderItem item, Scene scene, Camera camera) {
        Object3D object = item.object;
        BufferGeometry geometry = item.geometry;
        Material material = item.material;

        // 更新模型视图矩阵
        object.modelViewMatrix.multiplyMatrices(camera.matrixWorldInverse, object.matrixWorld);
        object.normalMatrix.getNormalMatrix(object.modelViewMatrix);

        // 渲染对象
        renderBufferDirect(camera, scene, geometry, material, object, item.group);
    }

    public void renderBufferDirect(Camera camera, Scene scene, BufferGeometry geometry, Material material, Object3D object, Object group) {
        // 设置材质
        state.setMaterial(material);

        // 设置程序
        OpenGLProgram program = programs.getProgram(material, scene, object);
        state.useProgram(program);

        // 设置 uniforms
        setProgramUniforms(program, camera, object, material, scene);

        // 设置属�?
        setGeometryAttributes(geometry);

        // 绘制
        drawGeometry(geometry, object, material);
    }

    private void setProgramUniforms(OpenGLProgram program, Camera camera, Object3D object, Material material, Scene scene) {
        // 设置相机 uniforms
        program.setUniform("projectionMatrix", camera.projectionMatrix);
        program.setUniform("viewMatrix", camera.matrixWorldInverse);
        program.setUniform("modelMatrix", object.matrixWorld);
        program.setUniform("modelViewMatrix", object.modelViewMatrix);
        program.setUniform("normalMatrix", object.normalMatrix);

        // 设置材质 uniforms
        materials.setUniforms(program, material, scene);

        // 设置其他 uniforms
        program.setUniform("toneMappingExposure", toneMappingExposure);
    }

    private void setGeometryAttributes(BufferGeometry geometry) {
        // 设置几何体属�?
        // 这里需要根据几何体的属性设置相应的顶点属�?
        // 例如：位置、法线、颜色、UV等属�?
    }

    private void drawGeometry(BufferGeometry geometry, Object3D object, Material material) {
        // 根据对象类型设置绘制模式
        int drawMode = GL11.GL_TRIANGLES;
        if (object instanceof org.threejava.objects.Line) {
            drawMode = GL11.GL_LINE_STRIP;
        } else if (object instanceof org.threejava.objects.Points) {
            drawMode = GL11.GL_POINTS;
        }

        // 绘制几何�?
        // 这里需要根据几何体的类型执行相应的绘制命令
        // 例如：使用glDrawArrays或glDrawElements
    }

    public void resetState() {
        // 重置渲染器状�?
        state.reset();
    }

    public void dispose() {
        // 释放资源
        if (background != null) {
            background.dispose();
        }
        if (renderLists != null) {
            renderLists.dispose();
        }
        if (renderStates != null) {
            renderStates.dispose();
        }
        if (properties != null) {
            properties.dispose();
        }
        if (textures != null) {
            textures.dispose();
        }
        if (geometries != null) {
            geometries.dispose();
        }
        if (objects != null) {
            objects.dispose();
        }
        if (programs != null) {
            programs.dispose();
        }
        if (materials != null) {
            // materials.dispose();
        }
        if (clipping != null) {
            // clipping.dispose();
        }
        if (shadowMap != null) {
            shadowMap.dispose();
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void setAnimationLoop(Runnable callback) {
        // 设置动画循环
        // 这里需要与窗口系统集成
    }

    public boolean getLocalClippingEnabled() {
        return localClippingEnabled;
    }

    public void setLocalClippingEnabled(boolean enabled) {
        localClippingEnabled = enabled;
    }

    public Object getContext() {
        // 获取OpenGL上下�?
        return GL.getCapabilities();
    }

    public OpenGLExtensions getExtensions() {
        return extensions;
    }

    public OpenGLInfo getInfo() {
        return info;
    }

    public OpenGLState getState() {
        return state;
    }

    public OpenGLShadowMap getShadowMap() {
        return shadowMap;
    }

    // 编译场景中的所有材�?
    public java.util.Set<Material> compile(Object scene, Camera camera, Scene targetScene) {
        if (targetScene == null) targetScene = (Scene) scene;

        // 初始化渲染状�?
        OpenGLRenderStates.OpenGLRenderState renderState = renderStates.get(targetScene);
        renderState.init(camera);

        // 收集场景中的光源
        if (scene instanceof Object3D) {
            Object3D obj = (Object3D) scene;
            obj.traverseVisible(object -> {
                if (object instanceof org.threejava.lights.Light) {
                    org.threejava.lights.Light light = (org.threejava.lights.Light) object;
                    if (light.layers.test(camera.layers)) {
                        renderState.pushLight(light);
                    }
                }
            });
        }

        renderState.setupLights();

        // 初始化材�?
        java.util.Set<Material> materialsSet = new java.util.HashSet<>();
        if (scene instanceof Object3D) {
            Object3D obj = (Object3D) scene;
            obj.traverse(object -> {
                if (object instanceof org.threejava.objects.Mesh || object instanceof org.threejava.objects.Line || object instanceof org.threejava.objects.Points) {
                    Material material = object.material;
                    if (material != null) {
                        prepareMaterial(material, targetScene, object);
                        materialsSet.add(material);
                    }
                }
            });
        }

        return materialsSet;
    }

    // 异步编译场景中的所有材�?
    public java.util.concurrent.CompletableFuture<Object> compileAsync(Object scene, Camera camera, Scene targetScene) {
        java.util.Set<Material> materials = compile(scene, camera, targetScene);
        return java.util.concurrent.CompletableFuture.completedFuture(scene);
    }

    // 准备材质
    private void prepareMaterial(Material material, Scene scene, Object3D object) {
        programs.getProgram(material, scene, object);
    }

    // 强制上下文丢�?
    public void forceContextLoss() {
        // 实现上下文丢�?
    }

    // 强制上下文恢�?
    public void forceContextRestore() {
        // 实现上下文恢�?
    }

    // 获取当前视口
    public Vector4 getCurrentViewport(Vector4 target) {
        if (target == null) target = new Vector4();
        return target.copy(viewport);
    }

    // 获取当前剪刀测试状�?
    public boolean getScissorTest() {
        return scissorTest;
    }

    // 设置不透明对象排序函数
    public void setOpaqueSort(java.util.Comparator<OpenGLRenderList.OpenGLRenderItem> method) {
        // 实现排序函数设置
    }

    // 设置透明对象排序函数
    public void setTransparentSort(java.util.Comparator<OpenGLRenderList.OpenGLRenderItem> method) {
        // 实现排序函数设置
    }
}
