/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.lwjgl.opengl.GL20;
import org.threejava.math.Matrix4;
import org.threejava.math.Vector2;
import org.threejava.math.Vector3;
import org.threejava.math.Vector4;
import org.threejava.renderers.shaders.Shader;

import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

public class OpenGLProgram {

    private int programId;
    private int vertexShaderId;
    private int fragmentShaderId;
    private Map<String, Integer> uniformLocations = new HashMap<>();
    private Map<String, Integer> attributeLocations = new HashMap<>();

    public OpenGLProgram() {
        programId = GL20.glCreateProgram();
    }

    public OpenGLProgram(String vertexShaderSource, String fragmentShaderSource) {
        this();
        compileShader(vertexShaderSource, fragmentShaderSource);
    }

    public OpenGLProgram(Object renderer, Shader shader) {
        this(shader.vertexShader, shader.fragmentShader);
    }

    public void compileShader(String vertexShaderSource, String fragmentShaderSource) {
        // 编译顶点着色器
        vertexShaderId = compileShader(GL20.GL_VERTEX_SHADER, vertexShaderSource);
        
        // 编译片段着色器
        fragmentShaderId = compileShader(GL20.GL_FRAGMENT_SHADER, fragmentShaderSource);
        
        // 链接程序
        link();
    }

    private int compileShader(int type, String source) {
        int shaderId = GL20.glCreateShader(type);
        GL20.glShaderSource(shaderId, source);
        GL20.glCompileShader(shaderId);
        
        // 检查编译错�?
        if (GL20.glGetShaderi(shaderId, GL20.GL_COMPILE_STATUS) == 0) {
            String error = GL20.glGetShaderInfoLog(shaderId);
            GL20.glDeleteShader(shaderId);
            throw new RuntimeException("Shader compilation error: " + error);
        }
        
        return shaderId;
    }

    private void link() {
        // 附加着色器
        GL20.glAttachShader(programId, vertexShaderId);
        GL20.glAttachShader(programId, fragmentShaderId);
        
        // 链接程序
        GL20.glLinkProgram(programId);
        
        // 检查链接错�?
        if (GL20.glGetProgrami(programId, GL20.GL_LINK_STATUS) == 0) {
            String error = GL20.glGetProgramInfoLog(programId);
            GL20.glDeleteProgram(programId);
            throw new RuntimeException("Program linking error: " + error);
        }
        
        // 分离着色器
        GL20.glDetachShader(programId, vertexShaderId);
        GL20.glDetachShader(programId, fragmentShaderId);
        
        // 删除着色器
        GL20.glDeleteShader(vertexShaderId);
        GL20.glDeleteShader(fragmentShaderId);
        
        // 获取uniform和attribute位置
        int uniformCount = GL20.glGetProgrami(programId, GL20.GL_ACTIVE_UNIFORMS);
        for (int i = 0; i < uniformCount; i++) {
            String name = GL20.glGetActiveUniform(programId, i, new int[1]);
            int location = GL20.glGetUniformLocation(programId, name);
            uniformLocations.put(name, location);
        }
        
        int attributeCount = GL20.glGetProgrami(programId, GL20.GL_ACTIVE_ATTRIBUTES);
        for (int i = 0; i < attributeCount; i++) {
            String name = GL20.glGetActiveAttrib(programId, i, new int[1]);
            int location = GL20.glGetAttribLocation(programId, name);
            attributeLocations.put(name, location);
        }
    }

    public void use() {
        GL20.glUseProgram(programId);
    }

    public void unuse() {
        GL20.glUseProgram(0);
    }

    public void dispose() {
        if (programId != 0) {
            GL20.glDeleteProgram(programId);
            programId = 0;
        }
    }

    public int getProgramId() {
        return programId;
    }

    // Uniform设置方法
    public void setUniform(String name, int value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform1i(location, value);
        }
    }

    public void setUniform(String name, float value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform1f(location, value);
        }
    }

    public void setUniform(String name, boolean value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform1i(location, value ? 1 : 0);
        }
    }

    public void setUniform(String name, Vector2 value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform2f(location, (float) value.x, (float) value.y);
        }
    }

    public void setUniform(String name, Vector3 value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform3f(location, (float) value.x, (float) value.y, (float) value.z);
        }
    }

    public void setUniform(String name, Vector4 value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            GL20.glUniform4f(location, (float) value.x, (float) value.y, (float) value.z, (float) value.w);
        }
    }

    public void setUniform(String name, Matrix4 value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            FloatBuffer buffer = value.toFloatBuffer();
            GL20.glUniformMatrix4fv(location, false, buffer);
        }
    }

    public void setUniform(String name, float[] value) {
        Integer location = uniformLocations.get(name);
        if (location != null) {
            if (value.length == 1) {
                GL20.glUniform1fv(location, value);
            } else if (value.length == 2) {
                GL20.glUniform2fv(location, value);
            } else if (value.length == 3) {
                GL20.glUniform3fv(location, value);
            } else if (value.length == 4) {
                GL20.glUniform4fv(location, value);
            } else if (value.length == 16) {
                GL20.glUniformMatrix4fv(location, false, value);
            }
        }
    }

    // Attribute设置方法
    public int getAttributeLocation(String name) {
        Integer location = attributeLocations.get(name);
        return location != null ? location : -1;
    }

    public void enableAttribute(String name) {
        int location = getAttributeLocation(name);
        if (location != -1) {
            GL20.glEnableVertexAttribArray(location);
        }
    }

    public void disableAttribute(String name) {
        int location = getAttributeLocation(name);
        if (location != -1) {
            GL20.glDisableVertexAttribArray(location);
        }
    }

    public void setAttribute(String name, int size, int type, boolean normalized, int stride, long offset) {
        int location = getAttributeLocation(name);
        if (location != -1) {
            GL20.glVertexAttribPointer(location, size, type, normalized, stride, offset);
        }
    }
}
