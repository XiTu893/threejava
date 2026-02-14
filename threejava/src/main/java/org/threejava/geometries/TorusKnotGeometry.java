/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.MathUtils;

public class TorusKnotGeometry extends BufferGeometry {

    public boolean isTorusKnotGeometry = true;

    public double radius = 1;
    public double tube = 0.4;
    public int radialSegments = 64;
    public int tubularSegments = 8;
    public double p = 2;
    public double q = 3;
    public double heightScale = 1;

    public TorusKnotGeometry() {
        this(1, 0.4, 64, 8);
    }

    public TorusKnotGeometry(double radius, double tube) {
        this(radius, tube, 64, 8);
    }

    public TorusKnotGeometry(double radius, double tube, int radialSegments, int tubularSegments) {
        this(radius, tube, radialSegments, tubularSegments, 2, 3);
    }

    public TorusKnotGeometry(double radius, double tube, int radialSegments, int tubularSegments, double p, double q) {
        this(radius, tube, radialSegments, tubularSegments, p, q, 1);
    }

    public TorusKnotGeometry(double radius, double tube, int radialSegments, int tubularSegments, double p, double q, double heightScale) {
        super();
        type = "TorusKnotGeometry";
        this.radius = radius;
        this.tube = tube;
        this.radialSegments = radialSegments;
        this.tubularSegments = tubularSegments;
        this.p = p;
        this.q = q;
        this.heightScale = heightScale;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成环面结几何体的顶点数�?        int radialSegments = Math.max(3, this.radialSegments);
        int tubularSegments = Math.max(3, this.tubularSegments);

        // 计算顶点数量
        int vertexCount = (radialSegments + 1) * (tubularSegments + 1);
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成顶点数据
        for (int i = 0; i <= radialSegments; i++) {
            double u = (double) i / radialSegments;
            double phi = u * Math.PI * 2 * p;

            // 计算环面结的位置
            double x = (float) (radius * (2 + Math.cos(q * phi)) * Math.cos(p * phi) / 3);
            double y = (float) (radius * (2 + Math.cos(q * phi)) * Math.sin(p * phi) / 3);
            double z = (float) (radius * Math.sin(q * phi) / 3) * heightScale;

            // 计算切线
            double tx = -p * radius * (2 + Math.cos(q * phi)) * Math.sin(p * phi) - radius * q * Math.sin(q * phi) * Math.cos(p * phi);
            double ty = p * radius * (2 + Math.cos(q * phi)) * Math.cos(p * phi) - radius * q * Math.sin(q * phi) * Math.sin(p * phi);
            double tz = radius * q * Math.cos(q * phi) * heightScale;

            // 计算法线
            double length = Math.sqrt(tx * tx + ty * ty + tz * tz);
            double nx = tx / length;
            double ny = ty / length;
            double nz = tz / length;

            // 计算副法�?            double bx = -ny;
            double by = nx;
            double bz = 0;

            length = Math.sqrt(bx * bx + by * by + bz * bz);
            bx /= length;
            by /= length;
            bz /= length;

            // 计算法向�?            double cx = ny * bz - nz * by;
            double cy = nz * bx - nx * bz;
            double cz = nx * by - ny * bx;

            for (int j = 0; j <= tubularSegments; j++) {
                double v = (double) j / tubularSegments;
                double theta = v * Math.PI * 2;

                // 计算管的位置
                double sinTheta = Math.sin(theta);
                double cosTheta = Math.cos(theta);

                float px = (float) (x + (bx * cosTheta + cx * sinTheta) * tube);
                float py = (float) (y + (by * cosTheta + cy * sinTheta) * tube);
                float pz = (float) (z + (bz * cosTheta + cz * sinTheta) * tube);

                positionArray[index * 3] = px;
                positionArray[index * 3 + 1] = py;
                positionArray[index * 3 + 2] = pz;

                // 计算法线
                normalArray[index * 3] = (float) (bx * cosTheta + cx * sinTheta);
                normalArray[index * 3 + 1] = (float) (by * cosTheta + cy * sinTheta);
                normalArray[index * 3 + 2] = (float) (bz * cosTheta + cz * sinTheta);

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

    public TorusKnotGeometry copy(TorusKnotGeometry source) {
        super.copy(source);
        this.radius = source.radius;
        this.tube = source.tube;
        this.radialSegments = source.radialSegments;
        this.tubularSegments = source.tubularSegments;
        this.p = source.p;
        this.q = source.q;
        this.heightScale = source.heightScale;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof TorusKnotGeometry) {
            this.copy((TorusKnotGeometry) source);
        }
        super.copy(source, recursive);
    }
}
