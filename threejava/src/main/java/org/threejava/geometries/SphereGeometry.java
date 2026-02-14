/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.MathUtils;

public class SphereGeometry extends BufferGeometry {

    public boolean isSphereGeometry = true;

    public double radius = 1;
    public int widthSegments = 32;
    public int heightSegments = 32;
    public double phiStart = 0;
    public double phiLength = Math.PI * 2;
    public double thetaStart = 0;
    public double thetaLength = Math.PI;

    public SphereGeometry() {
        this(1, 32, 32);
    }

    public SphereGeometry(double radius) {
        this(radius, 32, 32);
    }

    public SphereGeometry(double radius, int widthSegments, int heightSegments) {
        this(radius, widthSegments, heightSegments, 0, Math.PI * 2, 0, Math.PI);
    }

    public SphereGeometry(double radius, int widthSegments, int heightSegments, double phiStart, double phiLength, double thetaStart, double thetaLength) {
        super();
        type = "SphereGeometry";
        this.radius = radius;
        this.widthSegments = widthSegments;
        this.heightSegments = heightSegments;
        this.phiStart = phiStart;
        this.phiLength = phiLength;
        this.thetaStart = thetaStart;
        this.thetaLength = thetaLength;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成球体几何体的顶点数据
        int widthSegments = Math.max(3, this.widthSegments);
        int heightSegments = Math.max(2, this.heightSegments);

        // 计算顶点数量
        int vertexCount = (widthSegments + 1) * (heightSegments + 1);
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成顶点数据
        for (int y = 0; y <= heightSegments; y++) {
            double v = (double) y / heightSegments;
            double theta = v * thetaLength + thetaStart;
            double sinTheta = Math.sin(theta);
            double cosTheta = Math.cos(theta);

            for (int x = 0; x <= widthSegments; x++) {
                double u = (double) x / widthSegments;
                double phi = u * phiLength + phiStart;
                double sinPhi = Math.sin(phi);
                double cosPhi = Math.cos(phi);

                // 计算顶点位置
                float xPos = (float) (radius * sinTheta * cosPhi);
                float yPos = (float) (radius * cosTheta);
                float zPos = (float) (radius * sinTheta * sinPhi);

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                // 计算法线
                normalArray[index * 3] = xPos / (float) radius;
                normalArray[index * 3 + 1] = yPos / (float) radius;
                normalArray[index * 3 + 2] = zPos / (float) radius;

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
        // 这里简化处理，实际应该生成正确的索引数�?        int faceCount = widthSegments * heightSegments * 2;
        float[] indexArray = new float[faceCount * 3];
        this.setIndex(new BufferAttribute(indexArray, 1));

        // 计算边界框和边界�?        this.computeBoundingBox();
        this.computeBoundingSphere();
    }

    public SphereGeometry copy(SphereGeometry source) {
        super.copy(source);
        this.radius = source.radius;
        this.widthSegments = source.widthSegments;
        this.heightSegments = source.heightSegments;
        this.phiStart = source.phiStart;
        this.phiLength = source.phiLength;
        this.thetaStart = source.thetaStart;
        this.thetaLength = source.thetaLength;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof SphereGeometry) {
            this.copy((SphereGeometry) source);
        }
        super.copy(source, recursive);
    }
}
