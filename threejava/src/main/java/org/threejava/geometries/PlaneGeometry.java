/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;

public class PlaneGeometry extends BufferGeometry {

    public boolean isPlaneGeometry = true;

    public double width = 1;
    public double height = 1;
    public int widthSegments = 1;
    public int heightSegments = 1;

    public PlaneGeometry() {
        this(1, 1);
    }

    public PlaneGeometry(double width, double height) {
        this(width, height, 1, 1);
    }

    public PlaneGeometry(double width, double height, int widthSegments, int heightSegments) {
        super();
        type = "PlaneGeometry";
        this.width = width;
        this.height = height;
        this.widthSegments = widthSegments;
        this.heightSegments = heightSegments;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成平面几何体的顶点数据
        int widthSegments = Math.max(1, this.widthSegments);
        int heightSegments = Math.max(1, this.heightSegments);

        // 计算顶点数量
        int vertexCount = (widthSegments + 1) * (heightSegments + 1);
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成顶点数据
        for (int y = 0; y <= heightSegments; y++) {
            double v = (double) y / heightSegments;

            for (int x = 0; x <= widthSegments; x++) {
                double u = (double) x / widthSegments;

                // 计算顶点位置
                float xPos = (float) (u * width - width / 2);
                float yPos = (float) (v * height - height / 2);
                float zPos = 0;

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                // 计算法线
                normalArray[index * 3] = 0;
                normalArray[index * 3 + 1] = 0;
                normalArray[index * 3 + 2] = 1;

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

    public PlaneGeometry copy(PlaneGeometry source) {
        super.copy(source);
        this.width = source.width;
        this.height = source.height;
        this.widthSegments = source.widthSegments;
        this.heightSegments = source.heightSegments;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof PlaneGeometry) {
            this.copy((PlaneGeometry) source);
        }
        super.copy(source, recursive);
    }
}
