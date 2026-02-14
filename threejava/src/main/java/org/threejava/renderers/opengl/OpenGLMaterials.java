/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.threejava.core.Scene;
import org.threejava.materials.Material;

public class OpenGLMaterials {

    private OpenGLRenderer renderer;
    private OpenGLProperties properties;

    public OpenGLMaterials(OpenGLRenderer renderer, OpenGLProperties properties) {
        this.renderer = renderer;
        this.properties = properties;
    }

    public void setUniforms(OpenGLProgram program, Material material, Scene scene) {
        // 设置材质的uniforms
    }
}
