/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.materials;

import org.threejava.core.EventDispatcher;
import org.threejava.math.Color;
import org.threejava.math.MathUtils;

public class Material extends EventDispatcher {

    public boolean isMaterial = true;
    private static int _materialId = 0;
    public final int id;
    public final String uuid;
    public String name = "";
    public String type = "Material";
    public int blending = NormalBlending;
    public int side = FrontSide;
    public boolean vertexColors = false;
    public double opacity = 1;
    public boolean transparent = false;
    public boolean alphaHash = false;
    public int blendSrc = SrcAlphaFactor;
    public int blendDst = OneMinusSrcAlphaFactor;
    public int blendEquation = AddEquation;
    public Integer blendSrcAlpha = null;
    public Integer blendDstAlpha = null;
    public Integer blendEquationAlpha = null;
    public Color blendColor = new Color(0, 0, 0);
    public double blendAlpha = 0;
    public int depthFunc = LessEqualDepth;
    public boolean depthTest = true;
    public boolean depthWrite = true;
    public int stencilWriteMask = 0xff;
    public int stencilFunc = AlwaysStencilFunc;
    public int stencilRef = 0;
    public int stencilFuncMask = 0xff;
    public int stencilFail = KeepStencilOp;
    public int stencilZFail = KeepStencilOp;
    public int stencilZPass = KeepStencilOp;
    public boolean stencilWrite = false;
    public Object clippingPlanes = null;
    public boolean clipIntersection = false;
    public boolean clipShadows = false;
    public Integer shadowSide = null;
    public boolean colorWrite = true;
    public String precision = null;
    public boolean polygonOffset = false;
    public double polygonOffsetFactor = 0;
    public double polygonOffsetUnits = 0;
    public boolean dithering = false;
    public boolean alphaToCoverage = false;
    public boolean premultipliedAlpha = false;
    public boolean forceSinglePass = false;
    public boolean allowOverride = true;
    public boolean visible = true;
    public boolean toneMapped = true;
    public Object userData = new Object();
    public int version = 0;
    private double _alphaTest = 0;

    // Constants
    public static final int NoBlending = 0;
    public static final int NormalBlending = 1;
    public static final int AdditiveBlending = 2;
    public static final int SubtractiveBlending = 3;
    public static final int MultiplyBlending = 4;
    public static final int CustomBlending = 5;

    public static final int FrontSide = 0;
    public static final int BackSide = 1;
    public static final int DoubleSide = 2;

    public static final int ZeroFactor = 0;
    public static final int OneFactor = 1;
    public static final int SrcColorFactor = 2;
    public static final int OneMinusSrcColorFactor = 3;
    public static final int SrcAlphaFactor = 4;
    public static final int OneMinusSrcAlphaFactor = 5;
    public static final int DstAlphaFactor = 6;
    public static final int OneMinusDstAlphaFactor = 7;

    public static final int AddEquation = 100;
    public static final int SubtractEquation = 101;
    public static final int ReverseSubtractEquation = 102;

    public static final int NeverDepth = 0;
    public static final int AlwaysDepth = 1;
    public static final int LessDepth = 2;
    public static final int LessEqualDepth = 3;
    public static final int EqualDepth = 4;
    public static final int GreaterEqualDepth = 5;
    public static final int GreaterDepth = 6;
    public static final int NotEqualDepth = 7;

    public static final int NeverStencilFunc = 0;
    public static final int LessStencilFunc = 1;
    public static final int EqualStencilFunc = 2;
    public static final int LessEqualStencilFunc = 3;
    public static final int GreaterStencilFunc = 4;
    public static final int NotEqualStencilFunc = 5;
    public static final int GreaterEqualStencilFunc = 6;
    public static final int AlwaysStencilFunc = 7;

    public static final int KeepStencilOp = 0;
    public static final int ZeroStencilOp = 1;
    public static final int ReplaceStencilOp = 2;
    public static final int IncrementStencilOp = 3;
    public static final int DecrementStencilOp = 4;
    public static final int IncrementWrapStencilOp = 5;
    public static final int DecrementWrapStencilOp = 6;
    public static final int InvertStencilOp = 7;

    public Material() {
        super();
        this.id = _materialId++;
        this.uuid = MathUtils.generateUUID();
    }

    public double getAlphaTest() {
        return _alphaTest;
    }

    public void setAlphaTest(double value) {
        if ((_alphaTest > 0) != (value > 0)) {
            version++;
        }
        _alphaTest = value;
    }

    public void onBeforeRender(Object... args) {
        // Default implementation
    }

    public void onBeforeCompile(Object... args) {
        // Default implementation
    }

    public String customProgramCacheKey() {
        return this.onBeforeCompile.toString();
    }

    public void setValues(Object values) {
        // Implementation similar to three.js
    }

    public Object toJSON(Object meta) {
        // Implementation similar to three.js
        return null;
    }

    public Material clone() {
        return new Material().copy(this);
    }

    public Material copy(Material source) {
        this.name = source.name;
        this.blending = source.blending;
        this.side = source.side;
        this.vertexColors = source.vertexColors;
        this.opacity = source.opacity;
        this.transparent = source.transparent;
        this.blendSrc = source.blendSrc;
        this.blendDst = source.blendDst;
        this.blendEquation = source.blendEquation;
        this.blendSrcAlpha = source.blendSrcAlpha;
        this.blendDstAlpha = source.blendDstAlpha;
        this.blendEquationAlpha = source.blendEquationAlpha;
        this.blendColor.copy(source.blendColor);
        this.blendAlpha = source.blendAlpha;
        this.depthFunc = source.depthFunc;
        this.depthTest = source.depthTest;
        this.depthWrite = source.depthWrite;
        this.stencilWriteMask = source.stencilWriteMask;
        this.stencilFunc = source.stencilFunc;
        this.stencilRef = source.stencilRef;
        this.stencilFuncMask = source.stencilFuncMask;
        this.stencilFail = source.stencilFail;
        this.stencilZFail = source.stencilZFail;
        this.stencilZPass = source.stencilZPass;
        this.stencilWrite = source.stencilWrite;
        this.clippingPlanes = source.clippingPlanes;
        this.clipIntersection = source.clipIntersection;
        this.clipShadows = source.clipShadows;
        this.shadowSide = source.shadowSide;
        this.colorWrite = source.colorWrite;
        this.precision = source.precision;
        this.polygonOffset = source.polygonOffset;
        this.polygonOffsetFactor = source.polygonOffsetFactor;
        this.polygonOffsetUnits = source.polygonOffsetUnits;
        this.dithering = source.dithering;
        setAlphaTest(source.getAlphaTest());
        this.alphaHash = source.alphaHash;
        this.alphaToCoverage = source.alphaToCoverage;
        this.premultipliedAlpha = source.premultipliedAlpha;
        this.forceSinglePass = source.forceSinglePass;
        this.visible = source.visible;
        this.toneMapped = source.toneMapped;
        // Copy userData
        return this;
    }

    public void dispose() {
        this.dispatchEvent("dispose", new Object());
    }

    public void setNeedsUpdate(boolean value) {
        if (value) {
            version++;
        }
    }
}
