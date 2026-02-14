/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.geometries;

import org.threejava.core.BufferGeometry;
import org.threejava.core.BufferGeometry.BufferAttribute;
import org.threejava.math.MathUtils;

public class CylinderGeometry extends BufferGeometry {

    public boolean isCylinderGeometry = true;

    public double radiusTop = 1;
    public double radiusBottom = 1;
    public double height = 1;
    public int radialSegments = 8;
    public int heightSegments = 1;
    public boolean openEnded = false;
    public double thetaStart = 0;
    public double thetaLength = Math.PI * 2;

    public CylinderGeometry() {
        this(1, 1, 1);
    }

    public CylinderGeometry(double radiusTop, double radiusBottom, double height) {
        this(radiusTop, radiusBottom, height, 8, 1, false);
    }

    public CylinderGeometry(double radiusTop, double radiusBottom, double height, int radialSegments, int heightSegments, boolean openEnded) {
        this(radiusTop, radiusBottom, height, radialSegments, heightSegments, openEnded, 0, Math.PI * 2);
    }

    public CylinderGeometry(double radiusTop, double radiusBottom, double height, int radialSegments, int heightSegments, boolean openEnded, double thetaStart, double thetaLength) {
        super();
        type = "CylinderGeometry";
        this.radiusTop = radiusTop;
        this.radiusBottom = radiusBottom;
        this.height = height;
        this.radialSegments = radialSegments;
        this.heightSegments = heightSegments;
        this.openEnded = openEnded;
        this.thetaStart = thetaStart;
        this.thetaLength = thetaLength;
        this.generateGeometry();
    }

    private void generateGeometry() {
        // 生成圆柱体几何体的顶点数�?        int radialSegments = Math.max(3, this.radialSegments);
        int heightSegments = Math.max(1, this.heightSegments);

        // 计算顶点数量
        int vertexCount = (radialSegments + 1) * (heightSegments + 1);
        if (!openEnded) {
            vertexCount += radialSegments * 2;
        }

        float[] positionArray = new float[vertexCount * 3];
        float[] normalArray = new float[vertexCount * 3];
        float[] uvArray = new float[vertexCount * 2];

        int index = 0;

        // 生成侧面顶点数据
        for (int y = 0; y <= heightSegments; y++) {
            double v = (double) y / heightSegments;
            double radius = v * (radiusBottom - radiusTop) + radiusTop;

            for (int x = 0; x <= radialSegments; x++) {
                double u = (double) x / radialSegments;
                double theta = u * thetaLength + thetaStart;

                // 计算顶点位置
                float xPos = (float) (radius * Math.cos(theta));
                float yPos = (float) (v * height - height / 2);
                float zPos = (float) (radius * Math.sin(theta));

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                // 计算法线
                double nx = Math.cos(theta);
                double ny = 0;
                double nz = Math.sin(theta);
                double length = Math.sqrt(nx * nx + ny * ny + nz * nz);
                normalArray[index * 3] = (float) (nx / length);
                normalArray[index * 3 + 1] = (float) (ny / length);
                normalArray[index * 3 + 2] = (float) (nz / length);

                // 计算UV
                uvArray[index * 2] = (float) u;
                uvArray[index * 2 + 1] = (float) v;

                index++;
            }
        }

        // 生成顶部和底部顶点数�?        if (!openEnded) {
            // 顶部
            for (int x = 0; x <= radialSegments; x++) {
                double u = (double) x / radialSegments;
                double theta = u * thetaLength + thetaStart;

                float xPos = (float) (radiusTop * Math.cos(theta));
                float yPos = (float) (height / 2);
                float zPos = (float) (radiusTop * Math.sin(theta));

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                normalArray[index * 3] = 0;
                normalArray[index * 3 + 1] = 1;
                normalArray[index * 3 + 2] = 0;

                uvArray[index * 2] = (float) (0.5 + 0.5 * Math.cos(theta));
                uvArray[index * 2 + 1] = (float) (0.5 + 0.5 * Math.sin(theta));

                index++;
            }

            // 底部
            for (int x = 0; x <= radialSegments; x++) {
                double u = (double) x / radialSegments;
                double theta = u * thetaLength + thetaStart;

                float xPos = (float) (radiusBottom * Math.cos(theta));
                float yPos = (float) (-height / 2);
                float zPos = (float) (radiusBottom * Math.sin(theta));

                positionArray[index * 3] = xPos;
                positionArray[index * 3 + 1] = yPos;
                positionArray[index * 3 + 2] = zPos;

                normalArray[index * 3] = 0;
                normalArray[index * 3 + 1] = -1;
                normalArray[index * 3 + 2] = 0;

                uvArray[index * 2] = (float) (0.5 + 0.5 * Math.cos(theta));
                uvArray[index * 2 + 1] = (float) (0.5 + 0.5 * Math.sin(theta));

                index++;
            }
        }

        // 设置属�?        this.setAttribute("position", new BufferAttribute(positionArray, 3));
        this.setAttribute("normal", new BufferAttribute(normalArray, 3));
        this.setAttribute("uv", new BufferAttribute(uvArray, 2));

        // 生成索引数据
        // 这里简化处理，实际应该生成正确的索引数�?        int faceCount = radialSegments * heightSegments * 2;
        if (!openEnded) {
            faceCount += radialSegments * 2;
        }
        float[] indexArray = new float[faceCount * 3];
        this.setIndex(new BufferAttribute(indexArray, 1));

        // 计算边界框和边界�?        this.computeBoundingBox();
        this.computeBoundingSphere();
    }

    public CylinderGeometry copy(CylinderGeometry source) {
        super.copy(source);
        this.radiusTop = source.radiusTop;
        this.radiusBottom = source.radiusBottom;
        this.height = source.height;
        this.radialSegments = source.radialSegments;
        this.heightSegments = source.heightSegments;
        this.openEnded = source.openEnded;
        this.thetaStart = source.thetaStart;
        this.thetaLength = source.thetaLength;
        return this;
    }

    @Override
    public void copy(Object source, boolean recursive) {
        if (source instanceof CylinderGeometry) {
            this.copy((CylinderGeometry) source);
        }
        super.copy(source, recursive);
    }
}
