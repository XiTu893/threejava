/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.math;

import org.junit.Test;
import static org.junit.Assert.*;

public class MathTest {

    @Test
    public void testVector3() {
        Vector3 v1 = new Vector3(1, 2, 3);
        Vector3 v2 = new Vector3(4, 5, 6);
        Vector3 v3 = new Vector3();

        // Test addition
        v3.copy(v1).add(v2);
        assertEquals(5, v3.x, 0.0001);
        assertEquals(7, v3.y, 0.0001);
        assertEquals(9, v3.z, 0.0001);

        // Test multiplication
        v3.copy(v1).multiplyScalar(2);
        assertEquals(2, v3.x, 0.0001);
        assertEquals(4, v3.y, 0.0001);
        assertEquals(6, v3.z, 0.0001);

        // Test dot product
        float dot = v1.dot(v2);
        assertEquals(32, dot, 0.0001);

        // Test cross product
        v3.copy(v1).cross(v2);
        assertEquals(-3, v3.x, 0.0001);
        assertEquals(6, v3.y, 0.0001);
        assertEquals(-3, v3.z, 0.0001);

        // Test length
        assertEquals(Math.sqrt(14), v1.length(), 0.0001);

        // Test normalization
        Vector3 normalized = v1.clone().normalize();
        assertEquals(1, normalized.length(), 0.0001);
    }

    @Test
    public void testQuaternion() {
        Quaternion q1 = new Quaternion();
        Quaternion q2 = new Quaternion(0, 0, 0, 1);
        Quaternion q3 = new Quaternion(0.5f, 0, 0, (float) Math.sqrt(3)/2); // 60 degrees around x-axis

        // Test identity
        assertEquals(q1.x, q2.x, 0.0001);
        assertEquals(q1.y, q2.y, 0.0001);
        assertEquals(q1.z, q2.z, 0.0001);
        assertEquals(q1.w, q2.w, 0.0001);

        // Test length
        assertEquals(1, q3.length(), 0.0001);

        // Test multiplication
        Quaternion q4 = q3.clone().multiply(q3); // 120 degrees around x-axis
        assertEquals(0.8660f, q4.x, 0.0001);
        assertEquals(0, q4.y, 0.0001);
        assertEquals(0, q4.z, 0.0001);
        assertEquals(0.5f, q4.w, 0.0001);

        // Test conjugate
        Quaternion q5 = q3.clone().conjugate();
        assertEquals(-0.5f, q5.x, 0.0001);
        assertEquals(0, q5.y, 0.0001);
        assertEquals(0, q5.z, 0.0001);
        assertEquals((float) Math.sqrt(3)/2, q5.w, 0.0001);
    }

    @Test
    public void testEuler() {
        Euler e1 = new Euler(0, 0, 0);
        Euler e2 = new Euler((float) Math.PI/2, 0, 0, "XYZ");

        // Test conversion to quaternion
        Quaternion q = new Quaternion().setFromEuler(e2);
        assertEquals(0.7071f, q.x, 0.0001);
        assertEquals(0, q.y, 0.0001);
        assertEquals(0, q.z, 0.0001);
        assertEquals(0.7071f, q.w, 0.0001);

        // Test conversion back to Euler
        Euler e3 = new Euler().setFromQuaternion(q);
        assertEquals((float) Math.PI/2, e3.x, 0.0001);
        assertEquals(0, e3.y, 0.0001);
        assertEquals(0, e3.z, 0.0001);
    }

    @Test
    public void testMatrix4() {
        Matrix4 m1 = new Matrix4();
        Matrix4 m2 = new Matrix4().makeTranslation(1, 2, 3);
        Matrix4 m3 = new Matrix4().makeRotationFromQuaternion(new Quaternion(0.5f, 0, 0, (float) Math.sqrt(3)/2));
        Matrix4 m4 = new Matrix4().makeScale(2, 2, 2);

        // Test identity matrix
        assertEquals(1, m1.elements[0], 0.0001);
        assertEquals(1, m1.elements[5], 0.0001);
        assertEquals(1, m1.elements[10], 0.0001);
        assertEquals(1, m1.elements[15], 0.0001);

        // Test translation matrix
        assertEquals(1, m2.elements[12], 0.0001);
        assertEquals(2, m2.elements[13], 0.0001);
        assertEquals(3, m2.elements[14], 0.0001);

        // Test matrix multiplication
        Matrix4 m5 = m2.clone().multiply(m3).multiply(m4);
        Vector3 v = new Vector3(1, 0, 0).applyMatrix4(m5);
        assertEquals(3, v.x, 0.0001);
        assertEquals(2, v.y, 0.0001);
        assertEquals(3, v.z, 0.0001);

        // Test matrix decomposition
        Vector3 position = new Vector3();
        Quaternion quaternion = new Quaternion();
        Vector3 scale = new Vector3();
        m5.decompose(position, quaternion, scale);
        assertEquals(1, position.x, 0.0001);
        assertEquals(2, position.y, 0.0001);
        assertEquals(3, position.z, 0.0001);
        assertEquals(2, scale.x, 0.0001);
        assertEquals(2, scale.y, 0.0001);
        assertEquals(2, scale.z, 0.0001);
    }

    @Test
    public void testObject3D() {
        Object3D obj1 = new Object3D();
        Object3D obj2 = new Object3D();

        // Test position
        obj1.position.set(1, 2, 3);
        assertEquals(1, obj1.position.x, 0.0001);
        assertEquals(2, obj1.position.y, 0.0001);
        assertEquals(3, obj1.position.z, 0.0001);

        // Test rotation
        obj1.rotation.set((float) Math.PI/2, 0, 0);
        assertEquals((float) Math.PI/2, obj1.rotation.x, 0.0001);

        // Test scale
        obj1.scale.set(2, 2, 2);
        assertEquals(2, obj1.scale.x, 0.0001);
        assertEquals(2, obj1.scale.y, 0.0001);
        assertEquals(2, obj1.scale.z, 0.0001);

        // Test hierarchy
        obj1.add(obj2);
        obj2.position.set(0, 1, 0);
        obj1.updateMatrixWorld(true);

        Vector3 worldPosition = new Vector3();
        obj2.getWorldPosition(worldPosition);
        assertEquals(1, worldPosition.x, 0.0001);
        assertEquals(4, worldPosition.y, 0.0001); // obj1.position.y (2) + obj2.position.y (1) * obj1.scale.y (2)
        assertEquals(3, worldPosition.z, 0.0001);
    }

    @Test
    public void testMathUtils() {
        // Test clamp
        assertEquals(5, MathUtils.clamp(5, 0, 10), 0.0001);
        assertEquals(0, MathUtils.clamp(-5, 0, 10), 0.0001);
        assertEquals(10, MathUtils.clamp(15, 0, 10), 0.0001);

        // Test lerp
        assertEquals(7.5, MathUtils.lerp(5, 10, 0.5), 0.0001);

        // Test degToRad
        assertEquals(Math.PI/2, MathUtils.degToRad(90), 0.0001);

        // Test radToDeg
        assertEquals(90, MathUtils.radToDeg((float) Math.PI/2), 0.0001);

        // Test generateUUID
        String uuid1 = MathUtils.generateUUID();
        String uuid2 = MathUtils.generateUUID();
        assertNotEquals(uuid1, uuid2);
        assertEquals(36, uuid1.length());
    }

    @Test
    public void testLayers() {
        Layers layers1 = new Layers();
        Layers layers2 = new Layers();

        // Test set
        layers1.set(1);
        assertTrue(layers1.test(1));
        assertFalse(layers1.test(0));

        // Test enable
        layers1.enable(2);
        assertTrue(layers1.test(1));
        assertTrue(layers1.test(2));

        // Test disable
        layers1.disable(1);
        assertFalse(layers1.test(1));
        assertTrue(layers1.test(2));

        // Test toggle
        layers1.toggle(2);
        assertFalse(layers1.test(2));
        layers1.toggle(2);
        assertTrue(layers1.test(2));

        // Test test with another Layers object
        layers2.set(2);
        assertTrue(layers1.test(layers2));
        layers2.set(3);
        assertFalse(layers1.test(layers2));
    }

    @Test
    public void testEventDispatcher() {
        EventDispatcher dispatcher = new EventDispatcher();
        final boolean[] eventFired = {false};

        // Test addEventListener and dispatchEvent
        EventDispatcher.EventListener listener = event -> {
            eventFired[0] = true;
            assertEquals("test", event.type);
        };

        dispatcher.addEventListener("test", listener);
        EventDispatcher.Event event = new EventDispatcher.Event("test");
        dispatcher.dispatchEvent(event);
        assertTrue(eventFired[0]);

        // Test removeEventListener
        eventFired[0] = false;
        dispatcher.removeEventListener("test", listener);
        dispatcher.dispatchEvent(event);
        assertFalse(eventFired[0]);

        // Test hasEventListener
        assertFalse(dispatcher.hasEventListener("test", listener));
        dispatcher.addEventListener("test", listener);
        assertTrue(dispatcher.hasEventListener("test", listener));
    }
}
