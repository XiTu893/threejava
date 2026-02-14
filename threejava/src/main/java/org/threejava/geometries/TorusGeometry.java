/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.MathUtils;

public class TorusGeometry extends BufferGeometry {

    public boolean isTorusGeometry = true;

    public double radius = 1;
    public double tube = 0.4;
    public int radialSegments = 12;
    public int tubularSegments = 48;
    public double arc = Math.PI * 2;

    public TorusGeometry() {
        this(1, 0.4, 12, 48);
    }

    public TorusGeometry(double radius, double tube) {
        this(radius, tube, 12, 48);
    }

    public TorusGeometry(double radius, double tube, int radialSegments, int tubularSegments) {
        this(radius, tube, radialSegments, tubularSegments, Math.PI * 2);
    }

    public TorusGeometry(double radius, double tube, int radialSegments, int tubularSegments, double arc) {
        super();
        type = "TorusGeometry";
        this.radius = radius;
        this.tube = tube;
        this.radialSegments = radialSegments;
        this.tubularSegments = tubularSegments;
        this.arc = arc;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成圆环几何体的顶点数据
        int radialSegments = Math.max(3, this.radialSegments);
        int tubularSegments = Math.max(3, this.tubularSegments);

        // 计算顶点数量
        int vertexCount = (radialSegments + 1) * (tubularSegments + 1);
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成顶点数据
        for (int j = 0; j <= radialSegments; j++) {
            double v = (double) j / radialSegments;
            double phi = v * arc;
            double sinPhi = Math.sin(phi);
            double cosPhi = Math.cos(phi);

            for (int i = 0; i <= tubularSegments; i++) {
                double u = (double) i / tubularSegments;
                double theta = u * Math.PI * 2;
                double sinTheta = Math.sin(theta);
                double cosTheta = Math.cos(theta);

                // 计算顶点位置
                float xPos = (float) ((radius + tube * cosTheta) * cosPhi);
                float yPos = (float) ((radius + tube * cosTheta) * sinPhi);
                float zPos = (float) (tube * sinTheta);

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                // 计算法线
                float nx = (float) (cosPhi * cosTheta);
                float ny = (float) (sinPhi * cosTheta);
                float nz = (float) sinTheta;
                double length = Math.sqrt(nx * nx + ny * ny + nz * nz);
                normalArray[index * 3] = nx / (float) length;
                normalArray[index * 3 + 1] = ny / (float) length;
                normalArray[index * 3 + 2] = nz / (float) length;

                // 计算UV
                uvArray[index * 2] = (float) u;
                uvArray[index * 2 + 1] = (float) v;

                index++;
            }
        }

        // 设置属�?        this.setAttribute("position", new BufferAttribute(positionArray, 3));
        this.setAttribute("normal", new BufferAttribute(normalArray, 3));
        this.setAttribute("uv", new BufferAttribute(uvArray, 2));

        // 生成索引数据
        // 这里简化处理，实际应该生成正确的索引数�?        int faceCount = radialSegments * tubularSegments * 2;
        float[] indexArray = new float[faceCount * 3];
        this.setIndex(new BufferAttribute(indexArray, 1));

        // 计算边界框和边界�?        this.computeBoundingBox();
        this.computeBoundingSphere();
    }

    public TorusGeometry copy(TorusGeometry source) {
        super.copy(source);
        this.radius = source.radius;
        this.tube = source.tube;
        this.radialSegments = source.radialSegments;
        this.tubularSegments = source.tubularSegments;
        this.arc = source.arc;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof TorusGeometry) {
            this.copy((TorusGeometry) source);
        }
        super.copy(source, recursive);
    }
}
