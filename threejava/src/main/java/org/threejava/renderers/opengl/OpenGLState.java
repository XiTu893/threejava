/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.renderers.opengl;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.threejava.materials.Material;

public class OpenGLState {

    private OpenGLExtensions extensions;
    private boolean scissorTest = false;
    private int lineWidth = 1;
    private int polygonMode = GL11.GL_FILL;
    private boolean depthTest = true;
    private boolean depthMask = true;
    private int depthFunc = GL11.GL_LESS;
    private boolean blend = false;
    private int blendSrc = GL11.GL_ONE;
    private int blendDst = GL11.GL_ZERO;
    private int blendEquation = GL11.GL_FUNC_ADD;
    private boolean cullFace = true;
    private int frontFace = GL11.GL_CCW;
    private int cullFaceMode = GL11.GL_BACK;
    private boolean polygonOffset = false;
    private float polygonOffsetFactor = 0;
    private float polygonOffsetUnits = 0;

    public OpenGLState(OpenGLExtensions extensions) {
        this.extensions = extensions;
        reset();
    }

    public void reset() {
        // 重置所有状态到默认�?
        setScissorTest(false);
        setLineWidth(1);
        setPolygonMode(GL11.GL_FILL);
        setDepthTest(true);
        setDepthMask(true);
        setDepthFunc(GL11.GL_LESS);
        setBlend(false);
        setBlendFunc(GL11.GL_ONE, GL11.GL_ZERO);
        setBlendEquation(GL11.GL_FUNC_ADD);
        setCullFace(true);
        setFrontFace(GL11.GL_CCW);
        setCullFaceMode(GL11.GL_BACK);
        setPolygonOffset(false, 0, 0);
    }

    public void setMaterial(Material material) {
        // 设置材质相关的状�?
        if (material.wireframe) {
            setPolygonMode(GL11.GL_LINE);
            setLineWidth(material.wireframeLinewidth);
        } else {
            setPolygonMode(GL11.GL_FILL);
        }

        if (material.transparent) {
            setBlend(true);
            setBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        } else {
            setBlend(false);
        }

        if (material.side == Material.FRONT_SIDE) {
            setCullFace(true);
            setCullFaceMode(GL11.GL_BACK);
        } else if (material.side == Material.BACK_SIDE) {
            setCullFace(true);
            setCullFaceMode(GL11.GL_FRONT);
        } else if (material.side == Material.DOUBLE_SIDE) {
            setCullFace(false);
        }
    }

    public void useProgram(OpenGLProgram program) {
        // 使用着色器程序
        if (program != null) {
            GL20.glUseProgram(program.getProgramId());
        } else {
            GL20.glUseProgram(0);
        }
    }

    public void setScissorTest(boolean enabled) {
        if (scissorTest != enabled) {
            scissorTest = enabled;
            if (enabled) {
                GL11.glEnable(GL11.GL_SCISSOR_TEST);
            } else {
                GL11.glDisable(GL11.GL_SCISSOR_TEST);
            }
        }
    }

    public void setLineWidth(float width) {
        if (lineWidth != width) {
            lineWidth = (int) width;
            GL11.glLineWidth(width);
        }
    }

    public void setPolygonMode(int mode) {
        if (polygonMode != mode) {
            polygonMode = mode;
            GL11.glPolygonMode(GL11.GL_FRONT_AND_BACK, mode);
        }
    }

    public void setDepthTest(boolean enabled) {
        if (depthTest != enabled) {
            depthTest = enabled;
            if (enabled) {
                GL11.glEnable(GL11.GL_DEPTH_TEST);
            } else {
                GL11.glDisable(GL11.GL_DEPTH_TEST);
            }
        }
    }

    public void setDepthMask(boolean enabled) {
        if (depthMask != enabled) {
            depthMask = enabled;
            GL11.glDepthMask(enabled);
        }
    }

    public void setDepthFunc(int func) {
        if (depthFunc != func) {
            depthFunc = func;
            GL11.glDepthFunc(func);
        }
    }

    public void setBlend(boolean enabled) {
        if (blend != enabled) {
            blend = enabled;
            if (enabled) {
                GL11.glEnable(GL11.GL_BLEND);
            } else {
                GL11.glDisable(GL11.GL_BLEND);
            }
        }
    }

    public void setBlendFunc(int src, int dst) {
        if (blendSrc != src || blendDst != dst) {
            blendSrc = src;
            blendDst = dst;
            GL11.glBlendFunc(src, dst);
        }
    }

    public void setBlendEquation(int equation) {
        if (blendEquation != equation) {
            blendEquation = equation;
            GL14.glBlendEquation(equation);
        }
    }

    public void setCullFace(boolean enabled) {
        if (cullFace != enabled) {
            cullFace = enabled;
            if (enabled) {
                GL11.glEnable(GL11.GL_CULL_FACE);
            } else {
                GL11.glDisable(GL11.GL_CULL_FACE);
            }
        }
    }

    public void setFrontFace(int mode) {
        if (frontFace != mode) {
            frontFace = mode;
            GL11.glFrontFace(mode);
        }
    }

    public void setCullFaceMode(int mode) {
        if (cullFaceMode != mode) {
            cullFaceMode = mode;
            GL11.glCullFace(mode);
        }
    }

    public void setPolygonOffset(boolean enabled, float factor, float units) {
        if (polygonOffset != enabled || polygonOffsetFactor != factor || polygonOffsetUnits != units) {
            polygonOffset = enabled;
            polygonOffsetFactor = factor;
            polygonOffsetUnits = units;
            if (enabled) {
                GL11.glEnable(GL11.GL_POLYGON_OFFSET_FILL);
                GL11.glPolygonOffset(factor, units);
            } else {
                GL11.glDisable(GL11.GL_POLYGON_OFFSET_FILL);
            }
        }
    }

    public void setViewport(int x, int y, int width, int height) {
        GL11.glViewport(x, y, width, height);
    }

    public void setScissor(int x, int y, int width, int height) {
        GL11.glScissor(x, y, width, height);
    }

    public void bindFramebuffer(int target, int framebuffer) {
        GL30.glBindFramebuffer(target, framebuffer);
    }

    public void bindTexture(int target, int texture) {
        GL11.glBindTexture(target, texture);
    }

    public void bindBuffer(int target, int buffer) {
        GL15.glBindBuffer(target, buffer);
    }

    public void activeTexture(int texture) {
        GL13.glActiveTexture(texture);
    }
}
