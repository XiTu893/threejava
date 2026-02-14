/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.Vector3;

import java.util.ArrayList;
import java.util.List;

public class PolyhedronGeometry extends BufferGeometry {

    public boolean isPolyhedronGeometry = true;

    public List<Vector3> vertices = new ArrayList<>();
    public List<Integer> indices = new ArrayList<>();
    public double radius = 1;
    public int detail = 0;

    public PolyhedronGeometry(List<Vector3> vertices, List<Integer> indices) {
        this(vertices, indices, 1, 0);
    }

    public PolyhedronGeometry(List<Vector3> vertices, List<Integer> indices, double radius, int detail) {
        super();
        type = "PolyhedronGeometry";
        this.vertices = vertices;
        this.indices = indices;
        this.radius = radius;
        this.detail = detail;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成多面体几何体的顶点数�?        List<Vector3> vertices = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();

        // 复制原始顶点
        for (Vector3 vertex : this.vertices) {
            vertices.add(vertex.clone());
        }

        // 应用细分
        if (detail > 0) {
            List<Vector3> newVertices = new ArrayList<>();
            List<Integer> newIndices = new ArrayList<>();

            for (int i = 0; i < this.indices.size(); i += 3) {
                Vector3 a = vertices.get(this.indices.get(i));
                Vector3 b = vertices.get(this.indices.get(i + 1));
                Vector3 c = vertices.get(this.indices.get(i + 2));

                // 细分三角�?                List<Vector3>细分顶点 = subdivide(a, b, c, detail);
                newVertices.addAll(subdivide顶点);

                // 生成新的索引
                int offset = newVertices.size() - subdivide顶点.size();
                for (int j = 0; j < subdivide顶点.size() - 2; j++) {
                    newIndices.add(offset);
                    newIndices.add(offset + j + 1);
                    newIndices.add(offset + j + 2);
                }
            }

            vertices = newVertices;
            indices = newIndices;
        } else {
            indices.addAll(this.indices);
        }

        // 应用半径
        for (Vector3 vertex : vertices) {
            vertex.normalize().multiplyScalar((float) radius);
        }

        // 计算顶点数量
        int vertexCount = vertices.size();
        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        // 生成顶点数据
        for (int i = 0; i < vertices.size(); i++) {
            Vector3 vertex = vertices.get(i);

            positionArray[i * 3] = vertex.x;
            positionArray[i * 3 + 1] = vertex.y;
            positionArray[i * 3 + 2] = vertex.z;

            normalArray[i * 3] = vertex.x / (float) radius;
            normalArray[i * 3 + 1] = vertex.y / (float) radius;
            normalArray[i * 3 + 2] = vertex.z / (float) radius;

            // 计算UV
            double u = 0.5 + Math.atan2(vertex.z, vertex.x) / (Math.PI * 2);
            double v = 0.5 - Math.asin(vertex.y / radius) / Math.PI;
            uvArray[i * 2] = (float) u;
            uvArray[i * 2 + 1] = (float) v;
        }

        // 设置属�?        this.setAttribute("position", new BufferAttribute(positionArray, 3));
        this.setAttribute("normal", new BufferAttribute(normalArray, 3));
        this.setAttribute("uv", new BufferAttribute(uvArray, 2));

        // 生成索引数据
        float[] indexArray = new float[indices.size()];
        for (int i = 0; i < indices.size(); i++) {
            indexArray[i] = indices.get(i);
        }
        this.setIndex(new BufferAttribute(indexArray, 1));

        // 计算边界框和边界�?        this.computeBoundingBox();
        this.computeBoundingSphere();
    }

    private List<Vector3> subdivide(Vector3 a, Vector3 b, Vector3 c, int detail) {
        List<Vector3> vertices = new ArrayList<>();

        if (detail == 0) {
            vertices.add(a);
            vertices.add(b);
            vertices.add(c);
        } else {
            // 计算边的中点
            Vector3 ab = new Vector3((a.x + b.x) / 2, (a.y + b.y) / 2, (a.z + b.z) / 2);
            Vector3 bc = new Vector3((b.x + c.x) / 2, (b.y + c.y) / 2, (b.z + c.z) / 2);
            Vector3 ca = new Vector3((c.x + a.x) / 2, (c.y + a.y) / 2, (c.z + a.z) / 2);

            // 递归细分
            vertices.addAll(subdivide(a, ab, ca, detail - 1));
            vertices.addAll(subdivide(ab, b, bc, detail - 1));
            vertices.addAll(subdivide(bc, c, ca, detail - 1));
            vertices.addAll(subdivide(ab, bc, ca, detail - 1));
        }

        return vertices;
    }

    public PolyhedronGeometry copy(PolyhedronGeometry source) {
        super.copy(source);
        this.vertices = source.vertices;
        this.indices = source.indices;
        this.radius = source.radius;
        this.detail = source.detail;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof PolyhedronGeometry) {
            this.copy((PolyhedronGeometry) source);
        }
        super.copy(source, recursive);
    }
}
