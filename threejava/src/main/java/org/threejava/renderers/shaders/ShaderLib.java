/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * 
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */

package org.threejava.renderers.shaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class ShaderLib {
    
    public static Map<String, Shader> shaders = new HashMap<>();
    
    static {
        // 初始化各种着色器
        shaders.put("basic", createShaderFromFiles("basic"));
        shaders.put("phong", createShaderFromFiles("phong"));
        shaders.put("standard", createShaderFromFiles("standard"));
        shaders.put("lines", createShaderFromFiles("lines"));
        shaders.put("points", createShaderFromFiles("points"));
    }
    
    private static Shader createShaderFromFiles(String shaderType) {
        String vertexShader = loadShaderFile("/glsl/" + shaderType + ".vert.glsl");
        String fragmentShader = loadShaderFile("/glsl/" + shaderType + ".frag.glsl");
        
        Map<String, Object> uniforms = new HashMap<>();
        // 这里简化处理，实际应该创建Uniform对象
        
        return new Shader(vertexShader, fragmentShader, uniforms);
    }
    
    private static String loadShaderFile(String fileName) {
        StringBuilder content = new StringBuilder();
        
        try {
            // 尝试从类路径加载
            InputStream inputStream = ShaderLib.class.getResourceAsStream(fileName);
            
            if (inputStream != null) {
                // 从类路径加载
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                }
            } else {
                // 尝试从文件系统加�?                try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            // 如果加载失败，返回空字符�?            return "";
        }
        
        return content.toString();
    }
    
    public static Shader getShader(String name) {
        return shaders.get(name);
    }
    
    // 获取适合OpenGL ES的着色器
    public static Shader getOpenGLESShader(String name) {
        Shader shader = shaders.get(name);
        if (shader == null) return null;
        
        // 为OpenGL ES修改着色器代码
        String vertexShader = shader.vertexShader;
        String fragmentShader = shader.fragmentShader;
        
        // 添加精度声明
        fragmentShader = "precision mediump float;\n" + fragmentShader;
        
        return new Shader(vertexShader, fragmentShader, shader.uniforms);
    }
}
