/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Object3D;
import org.threejava.core.Scene;
import org.threejava.materials.Material;
import org.threejava.materials.MeshBasicMaterial;
import org.threejava.materials.MeshPhongMaterial;
import org.threejava.materials.MeshStandardMaterial;
import org.threejava.materials.LineBasicMaterial;
import org.threejava.materials.PointsMaterial;
import org.threejava.renderers.shaders.ShaderLib;
import org.threejava.renderers.shaders.Shader;

import java.util.HashMap;
import java.util.Map;

public class OpenGLPrograms {

    private OpenGLRenderer renderer;
    private OpenGLExtensions extensions;
    private OpenGLState state;
    private OpenGLProperties properties;
    private Map<String, OpenGLProgram> programCache = new HashMap<>();

    public OpenGLPrograms(OpenGLRenderer renderer, OpenGLExtensions extensions, OpenGLState state, OpenGLProperties properties) {
        this.renderer = renderer;
        this.extensions = extensions;
        this.state = state;
        this.properties = properties;
    }

    public void dispose() {
        // 释放程序资源
        for (OpenGLProgram program : programCache.values()) {
            program.dispose();
        }
        programCache.clear();
    }

    public OpenGLProgram getProgram(Material material, Scene scene, Object3D object) {
        // 根据材质类型获取着色器类型
        String shaderType = getShaderType(material);
        String cacheKey = shaderType;
        
        // 检查缓存中是否已有该程�?
        if (programCache.containsKey(cacheKey)) {
            return programCache.get(cacheKey);
        }
        
        // 获取着色器
        Shader shader = ShaderLib.getShader(shaderType);
        if (shader == null) {
            // 默认使用basic着色器
            shader = ShaderLib.getShader("basic");
        }
        
        // 创建新的OpenGLProgram
        OpenGLProgram program = new OpenGLProgram(renderer, shader);
        programCache.put(cacheKey, program);
        
        return program;
    }

    private String getShaderType(Material material) {
        if (material instanceof MeshBasicMaterial) {
            return "basic";
        } else if (material instanceof MeshPhongMaterial) {
            return "phong";
        } else if (material instanceof MeshStandardMaterial) {
            return "standard";
        } else if (material instanceof LineBasicMaterial) {
            return "lines";
        } else if (material instanceof PointsMaterial) {
            return "points";
        } else {
            return "basic";
        }
    }

    public void releaseProgram(OpenGLProgram program) {
        // 释放程序
    }

    public void releaseShaderCache(Material material) {
        // 释放着色器缓存
    }
}
