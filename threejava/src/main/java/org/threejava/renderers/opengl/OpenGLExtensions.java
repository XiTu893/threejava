/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;

import java.util.HashMap;
import java.util.Map;

public class OpenGLExtensions {

    private GLCapabilities capabilities;
    private Map<String, Object> extensions = new HashMap<>();

    public OpenGLExtensions() {
        this.capabilities = GL.getCapabilities();
        init();
    }

    public void init() {
        // 初始化所有支持的扩展
        // 这里可以添加对各种OpenGL扩展的检测和初始�?
    }

    public boolean has(String extension) {
        // 检查扩展是否支�?
        switch (extension) {
            case "WEBGL_lose_context":
                return capabilities.GL_EXT_blend_minmax != 0;
            case "EXT_color_buffer_half_float":
                return capabilities.GL_EXT_color_buffer_float != 0;
            case "EXT_color_buffer_float":
                return capabilities.GL_EXT_color_buffer_float != 0;
            case "WEBGL_multisampled_render_to_texture":
                return capabilities.GL_EXT_framebuffer_multisample != 0;
            case "KHR_parallel_shader_compile":
                return capabilities.GL_KHR_parallel_shader_compile != 0;
            case "WEBGL_multi_draw":
                return capabilities.GL_ARB_multi_draw_indirect != 0;
            default:
                return false;
        }
    }

    public Object get(String extension) {
        // 获取扩展对象
        if (!extensions.containsKey(extension)) {
            // 尝试初始化扩�?
            Object ext = null;
            // 这里可以根据扩展类型创建相应的扩展对�?
            extensions.put(extension, ext);
        }
        return extensions.get(extension);
    }

    public boolean isWebGL2() {
        // 检查是否支持WebGL 2.0
        return capabilities.OpenGL30;
    }

    public int getMaxTextureSize() {
        // 获取最大纹理大�?
        int[] maxSize = new int[1];
        org.lwjgl.opengl.GL11.glGetIntegerv(org.lwjgl.opengl.GL11.GL_MAX_TEXTURE_SIZE, maxSize);
        return maxSize[0];
    }

    public int getMaxViewportDims() {
        // 获取最大视口尺�?
        int[] maxDims = new int[2];
        org.lwjgl.opengl.GL11.glGetIntegerv(org.lwjgl.opengl.GL11.GL_MAX_VIEWPORT_DIMS, maxDims);
        return maxDims[0];
    }

    public int getMaxVertexAttributes() {
        // 获取最大顶点属性数�?
        int[] maxAttributes = new int[1];
        org.lwjgl.opengl.GL20.glGetIntegerv(org.lwjgl.opengl.GL20.GL_MAX_VERTEX_ATTRIBS, maxAttributes);
        return maxAttributes[0];
    }

    public int getMaxVertexUniforms() {
        // 获取最大顶�?uniform 数量
        int[] maxUniforms = new int[1];
        org.lwjgl.opengl.GL20.glGetIntegerv(org.lwjgl.opengl.GL20.GL_MAX_VERTEX_UNIFORM_COMPONENTS, maxUniforms);
        return maxUniforms[0];
    }

    public int getMaxFragmentUniforms() {
        // 获取最大片�?uniform 数量
        int[] maxUniforms = new int[1];
        org.lwjgl.opengl.GL20.glGetIntegerv(org.lwjgl.opengl.GL20.GL_MAX_FRAGMENT_UNIFORM_COMPONENTS, maxUniforms);
        return maxUniforms[0];
    }

    public int getMaxTextureImageUnits() {
        // 获取最大纹理图像单元数�?
        int[] maxUnits = new int[1];
        org.lwjgl.opengl.GL13.glGetIntegerv(org.lwjgl.opengl.GL13.GL_MAX_TEXTURE_IMAGE_UNITS, maxUnits);
        return maxUnits[0];
    }
}
