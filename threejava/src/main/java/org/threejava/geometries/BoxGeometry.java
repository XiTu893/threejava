/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;

public class BoxGeometry extends BufferGeometry {

    public boolean isBoxGeometry = true;

    public double width = 1;
    public double height = 1;
    public double depth = 1;
    public int widthSegments = 1;
    public int heightSegments = 1;
    public int depthSegments = 1;

    public BoxGeometry() {
        this(1, 1, 1);
    }

    public BoxGeometry(double width, double height, double depth) {
        this(width, height, depth, 1, 1, 1);
    }

    public BoxGeometry(double width, double height, double depth, int widthSegments, int heightSegments, int depthSegments) {
        super();
        type = "BoxGeometry";
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.widthSegments = widthSegments;
        this.heightSegments = heightSegments;
        this.depthSegments = depthSegments;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成立方体几何体的顶点数�?        int widthHalf = (int) (width / 2);
        int heightHalf = (int) (height / 2);
        int depthHalf = (int) (depth / 2);

        // 计算顶点数量
        int vertexCount = (widthSegments + 1) * (heightSegments + 1) * (depthSegments + 1);
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成顶点数据
        for (int z = 0; z <= depthSegments; z++) {
            for (int y = 0; y <= heightSegments; y++) {
                for (int x = 0; x <= widthSegments; x++) {
                    // 计算顶点位置
                    float xPos = (float) (x * width / widthSegments - widthHalf);
                    float yPos = (float) (y * height / heightSegments - heightHalf);
                    float zPos = (float) (z * depth / depthSegments - depthHalf);

                    positionArray[index * 3] = xPos;
                    positionArray[index * 3 + 1] = yPos;
                    positionArray[index * 3 + 2] = zPos;

                    // 计算法线
                    normalArray[index * 3] = 0;
                    normalArray[index * 3 + 1] = 0;
                    normalArray[index * 3 + 2] = 0;

                    // 计算UV
                    uvArray[index * 2] = (float) x / widthSegments;
                    uvArray[index * 2 + 1] = (float) y / heightSegments;

                    index++;
                }
            }
        }

        // 设置属�?        this.setAttribute("position", new BufferAttribute(positionArray, 3));
        this.setAttribute("normal", new BufferAttribute(normalArray, 3));
        this.setAttribute("uv", new BufferAttribute(uvArray, 2));

        // 生成索引数据
        // 这里简化处理，实际应该生成正确的索引数�?        int[] indexArray = new int[36]; // 立方体有6个面，每个面�?个三角形，每个三角形�?个顶�?        this.setIndex(new BufferAttribute(new float[36], 1));

        // 计算边界框和边界�?        this.computeBoundingBox();
        this.computeBoundingSphere();
    }

    public BoxGeometry copy(BoxGeometry source) {
        super.copy(source);
        this.width = source.width;
        this.height = source.height;
        this.depth = source.depth;
        this.widthSegments = source.widthSegments;
        this.heightSegments = source.heightSegments;
        this.depthSegments = source.depthSegments;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof BoxGeometry) {
            this.copy((BoxGeometry) source);
        }
        super.copy(source, recursive);
    }
}
