/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.core;

import org.threejava.math.Quaternion;
import org.threejava.math.Vector3;
import org.threejava.math.Matrix4;
import org.threejava.math.Euler;
import org.threejava.math.MathUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * This is the base class for most objects in threejava and provides a set of
 * properties and methods for manipulating objects in 3D space.
 */
public class Object3D extends EventDispatcher {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isObject3D = true;

    /**
     * The ID of the 3D object.
     */
    public final int id;

    /**
     * The UUID of the 3D object.
     */
    public final String uuid;

    /**
     * The name of the 3D object.
     */
    public String name;

    /**
     * The type property is used for detecting the object type
     * in context of serialization/deserialization.
     */
    public String type;

    /**
     * A reference to the parent object.
     */
    public Object3D parent;

    /**
     * An array holding the child 3D objects of this instance.
     */
    public List<Object3D> children;

    /**
     * Defines the `up` direction of the 3D object which influences
     * the orientation via methods like {@link Object3D#lookAt}.-
     * <p>
     * The default values for all 3D objects is defined by `Object3D.DEFAULT_UP`.
     */
    public Vector3 up;

    /**
     * Represents the object's local position.
     */
    public Vector3 position;

    /**
     * Represents the object's local rotation as Euler angles, in radians.
     */
    public Euler rotation;

    /**
     * Represents the object's local rotation as Quaternions.
     */
    public Quaternion quaternion;

    /**
     * Represents the object's local scale.
     */
    public Vector3 scale;

    /**
     * Represents the object's transformation matrix in local space.
     */
    public Matrix4 matrix;

    /**
     * Represents the object's transformation matrix in world space.
     * If the 3D object has no parent, then it's identical to the local transformation matrix
     */
    public Matrix4 matrixWorld;

    /**
     * When set to `true`, the engine automatically computes the local matrix from position,
     * rotation and scale every frame.
     * <p>
     * The default values for all 3D objects is defined by `Object3D.DEFAULT_MATRIX_AUTO_UPDATE`.
     */
    public boolean matrixAutoUpdate;

    /**
     * When set to `true`, the engine automatically computes the world matrix from the current local
     * matrix and the object's transformation hierarchy.
     * <p>
     * The default values for all 3D objects is defined by `Object3D.DEFAULT_MATRIX_WORLD_AUTO_UPDATE`.
     */
    public boolean matrixWorldAutoUpdate;

    /**
     * When set to `true`, it calculates the world matrix in that frame and resets this property
     * to `false`.
     */
    public boolean matrixWorldNeedsUpdate;

    /**
     * The layer membership of the 3D object. The 3D object is only visible if it has
     * at least one layer in common with the camera in use. This property can also be
     * used to filter out unwanted objects in ray-intersection tests when using {@link Raycaster}.
     */
    public Layers layers;

    /**
     * When set to `true`, the 3D object gets rendered.
     */
    public boolean visible;

    /**
     * When set to `true`, the 3D object gets rendered into shadow maps.
     */
    public boolean castShadow;

    /**
     * When set to `true`, the 3D object is affected by shadows in the scene.
     */
    public boolean receiveShadow;

    /**
     * When set to `true`, the 3D object is honored by view frustum culling.
     */
    public boolean frustumCulled;

    /**
     * This value allows the default rendering order of scene graph objects to be
     * overridden although opaque and transparent objects remain sorted independently.
     * When this property is set for an instance of {@link Group},all descendants
     * objects will be sorted and rendered together. Sorting is from lowest to highest
     * render order.
     */
    public int renderOrder;

    /**
     * An array holding the animation clips of the 3D object.
     */
    public List<Object> animations;

    /**
     * Custom depth material to be used when rendering to the depth map. Can only be used
     * in context of meshes. When shadow-casting with a {@link DirectionalLight} or {@link SpotLight},
     * if you are modifying vertex positions in the vertex shader you must specify a custom depth
     * material for proper shadows.
     */
    public Object customDepthMaterial;

    /**
     * Same as {@link Object3D#customDepthMaterial}, but used with {@link PointLight}.
     */
    public Object customDistanceMaterial;

    /**
     * An object that can be used to store custom data about the 3D object. It
     * should not hold references to functions as these will not be cloned.
     */
    public Object userData;

    /**
     * The default up direction for objects, also used as the default
     * position for {@link DirectionalLight} and {@link HemisphereLight}.
     */
    public static final Vector3 DEFAULT_UP = new Vector3(0, 1, 0);

    /**
     * The default setting for {@link Object3D#matrixAutoUpdate} for
     * newly created 3D objects.
     */
    public static final boolean DEFAULT_MATRIX_AUTO_UPDATE = true;

    /**
     * The default setting for {@link Object3D#matrixWorldAutoUpdate} for
     * newly created 3D objects.
     */
    public static final boolean DEFAULT_MATRIX_WORLD_AUTO_UPDATE = true;

    /**
     * Counter for generating unique IDs.
     */
    private static int _object3DId = 0;

    /**
     * Temporary vectors used for calculations.
     */
    private static final Vector3 _v1 = new Vector3();
    private static final Quaternion _q1 = new Quaternion();
    private static final Matrix4 _m1 = new Matrix4();
    private static final Vector3 _target = new Vector3();
    private static final Vector3 _position = new Vector3();
    private static final Vector3 _scale = new Vector3();
    private static final Quaternion _quaternion = new Quaternion();
    private static final Vector3 _xAxis = new Vector3(1, 0, 0);
    private static final Vector3 _yAxis = new Vector3(0, 1, 0);
    private static final Vector3 _zAxis = new Vector3(0, 0, 1);

    /**
     * Events
     */
    private static final Event _addedEvent = new Event("added");
    private static final Event _removedEvent = new Event("removed");
    private static final Event _childaddedEvent = new Event("childadded");
    private static final Event _childremovedEvent = new Event("childremoved");

    /**
     * Constructs a new 3D object.
     */
    public Object3D() {
        this.id = _object3DId++;
        this.uuid = MathUtils.generateUUID();
        this.name = "";
        this.type = "Object3D";
        this.parent = null;
        this.children = new ArrayList<>();
        this.up = DEFAULT_UP.clone();

        this.position = new Vector3();
        this.rotation = new Euler();
        this.quaternion = new Quaternion();
        this.scale = new Vector3(1, 1, 1);

        // Set up rotation-quaternion synchronization
        this.rotation._onChange(() -> {
            this.quaternion.setFromEuler(this.rotation, false);
        });

        this.quaternion._onChange(() -> {
            this.rotation.setFromQuaternion(this.quaternion, null, false);
        });

        this.matrix = new Matrix4();
        this.matrixWorld = new Matrix4();
        this.matrixAutoUpdate = DEFAULT_MATRIX_AUTO_UPDATE;
        this.matrixWorldAutoUpdate = DEFAULT_MATRIX_WORLD_AUTO_UPDATE;
        this.matrixWorldNeedsUpdate = false;
        this.layers = new Layers();
        this.visible = true;
        this.castShadow = false;
        this.receiveShadow = false;
        this.frustumCulled = true;
        this.renderOrder = 0;
        this.animations = new ArrayList<>();
        this.customDepthMaterial = null;
        this.customDistanceMaterial = null;
        this.userData = new Object();
    }

    /**
     * A callback that is executed immediately before a 3D object is rendered to a shadow map.
     *
     * @param renderer The renderer.
     * @param object The 3D object.
     * @param camera The camera that is used to render the scene.
     * @param shadowCamera The shadow camera.
     * @param geometry The 3D object's geometry.
     * @param depthMaterial The depth material.
     * @param group The geometry group data.
     */
    public void onBeforeShadow(Object renderer, Object3D object, Object camera, Object shadowCamera, Object geometry, Object depthMaterial, Object group) {
    }

    /**
     * A callback that is executed immediately after a 3D object is rendered to a shadow map.
     *
     * @param renderer The renderer.
     * @param object The 3D object.
     * @param camera The camera that is used to render the scene.
     * @param shadowCamera The shadow camera.
     * @param geometry The 3D object's geometry.
     * @param depthMaterial The depth material.
     * @param group The geometry group data.
     */
    public void onAfterShadow(Object renderer, Object3D object, Object camera, Object shadowCamera, Object geometry, Object depthMaterial, Object group) {
    }

    /**
     * A callback that is executed immediately before a 3D object is rendered.
     *
     * @param renderer The renderer.
     * @param object The 3D object.
     * @param camera The camera that is used to render the scene.
     * @param geometry The 3D object's geometry.
     * @param material The 3D object's material.
     * @param group The geometry group data.
     */
    public void onBeforeRender(Object renderer, Object3D object, Object camera, Object geometry, Object material, Object group) {
    }

    /**
     * A callback that is executed immediately after a 3D object is rendered.
     *
     * @param renderer The renderer.
     * @param object The 3D object.
     * @param camera The camera that is used to render the scene.
     * @param geometry The 3D object's geometry.
     * @param material The 3D object's material.
     * @param group The geometry group data.
     */
    public void onAfterRender(Object renderer, Object3D object, Object camera, Object geometry, Object material, Object group) {
    }

    /**
     * Applies the given transformation matrix to the object and updates the object's position,
     * rotation and scale.
     *
     * @param matrix The transformation matrix.
     */
    public void applyMatrix4(Matrix4 matrix) {
        if (this.matrixAutoUpdate) this.updateMatrix();
        this.matrix.premultiply(matrix);
        this.matrix.decompose(this.position, this.quaternion, this.scale);
    }

    /**
     * Applies a rotation represented by given the quaternion to the 3D object.
     *
     * @param q The quaternion.
     * @return A reference to this instance.
     */
    public Object3D applyQuaternion(Quaternion q) {
        this.quaternion.premultiply(q);
        return this;
    }

    /**
     * Sets the given rotation represented as an axis/angle couple to the 3D object.
     *
     * @param axis The (normalized) axis vector.
     * @param angle The angle in radians.
     */
    public void setRotationFromAxisAngle(Vector3 axis, float angle) {
        this.quaternion.setFromAxisAngle(axis, angle);
    }

    /**
     * Sets the given rotation represented as Euler angles to the 3D object.
     *
     * @param euler The Euler angles.
     */
    public void setRotationFromEuler(Euler euler) {
        this.quaternion.setFromEuler(euler, true);
    }

    /**
     * Sets the given rotation represented as rotation matrix to the 3D object.
     *
     * @param m Although a 4x4 matrix is expected, the upper 3x3 portion must be
     * a pure rotation matrix (i.e, unscaled).
     */
    public void setRotationFromMatrix(Matrix4 m) {
        this.quaternion.setFromRotationMatrix(m);
    }

    /**
     * Sets the given rotation represented as a Quaternion to the 3D object.
     *
     * @param q The Quaternion
     */
    public void setRotationFromQuaternion(Quaternion q) {
        this.quaternion.copy(q);
    }

    /**
     * Rotates the 3D object along an axis in local space.
     *
     * @param axis The (normalized) axis vector.
     * @param angle The angle in radians.
     * @return A reference to this instance.
     */
    public Object3D rotateOnAxis(Vector3 axis, float angle) {
        _q1.setFromAxisAngle(axis, angle);
        this.quaternion.multiply(_q1);
        return this;
    }

    /**
     * Rotates the 3D object along an axis in world space.
     *
     * @param axis The (normalized) axis vector.
     * @param angle The angle in radians.
     * @return A reference to this instance.
     */
    public Object3D rotateOnWorldAxis(Vector3 axis, float angle) {
        _q1.setFromAxisAngle(axis, angle);
        this.quaternion.premultiply(_q1);
        return this;
    }

    /**
     * Rotates the 3D object around its X axis in local space.
     *
     * @param angle The angle in radians.
     * @return A reference to this instance.
     */
    public Object3D rotateX(float angle) {
        return this.rotateOnAxis(_xAxis, angle);
    }

    /**
     * Rotates the 3D object around its Y axis in local space.
     *
     * @param angle The angle in radians.
     * @return A reference to this instance.
     */
    public Object3D rotateY(float angle) {
        return this.rotateOnAxis(_yAxis, angle);
    }

    /**
     * Rotates the 3D object around its Z axis in local space.
     *
     * @param angle The angle in radians.
     * @return A reference to this instance.
     */
    public Object3D rotateZ(float angle) {
        return this.rotateOnAxis(_zAxis, angle);
    }

    /**
     * Translate the 3D object by a distance along the given axis in local space.
     *
     * @param axis The (normalized) axis vector.
     * @param distance The distance in world units.
     * @return A reference to this instance.
     */
    public Object3D translateOnAxis(Vector3 axis, float distance) {
        _v1.copy(axis).applyQuaternion(this.quaternion);
        this.position.add(_v1.multiplyScalar(distance));
        return this;
    }

    /**
     * Translate the 3D object by a distance along its X-axis in local space.
     *
     * @param distance The distance in world units.
     * @return A reference to this instance.
     */
    public Object3D translateX(float distance) {
        return this.translateOnAxis(_xAxis, distance);
    }

    /**
     * Translate the 3D object by a distance along its Y-axis in local space.
     *
     * @param distance The distance in world units.
     * @return A reference to this instance.
     */
    public Object3D translateY(float distance) {
        return this.translateOnAxis(_yAxis, distance);
    }

    /**
     * Translate the 3D object by a distance along its Z-axis in local space.
     *
     * @param distance The distance in world units.
     * @return A reference to this instance.
     */
    public Object3D translateZ(float distance) {
        return this.translateOnAxis(_zAxis, distance);
    }

    /**
     * Converts the given vector from this 3D object's local space to world space.
     *
     * @param vector The vector to convert.
     * @return The converted vector.
     */
    public Vector3 localToWorld(Vector3 vector) {
        this.updateWorldMatrix(true, false);
        return vector.applyMatrix4(this.matrixWorld);
    }

    /**
     * Converts the given vector from this 3D object's word space to local space.
     *
     * @param vector The vector to convert.
     * @return The converted vector.
     */
    public Vector3 worldToLocal(Vector3 vector) {
        this.updateWorldMatrix(true, false);
        return vector.applyMatrix4(_m1.copy(this.matrixWorld).invert());
    }

    /**
     * Rotates the object to face a point in world space.
     *
     * This method does not support objects having non-uniformly-scaled parent(s).
     *
     * @param x The x coordinate in world space. Alternatively, a vector representing a position in world space
     * @param y The y coordinate in world space.
     * @param z The z coordinate in world space.
     */
    public void lookAt(float x, float y, float z) {
        _target.set(x, y, z);
        this.lookAt(_target);
    }

    /**
     * Rotates the object to face a point in world space.
     *
     * This method does not support objects having non-uniformly-scaled parent(s).
     *
     * @param vector The vector representing a position in world space.
     */
    public void lookAt(Vector3 vector) {
        // This method does not support objects having non-uniformly-scaled parent(s)

        _target.copy(vector);
        Object3D parent = this.parent;

        this.updateWorldMatrix(true, false);
        _position.setFromMatrixPosition(this.matrixWorld);

        if (this.isCamera() || this.isLight()) {
            _m1.lookAt(_position, _target, this.up);
        } else {
            _m1.lookAt(_target, _position, this.up);
        }

        this.quaternion.setFromRotationMatrix(_m1);

        if (parent != null) {
            _m1.extractRotation(parent.matrixWorld);
            _q1.setFromRotationMatrix(_m1);
            this.quaternion.premultiply(_q1.invert());
        }
    }

    /**
     * Adds the given 3D object as a child to this 3D object. An arbitrary number of
     * objects may be added. Any current parent on an object passed in here will be
     * removed, since an object can have at most one parent.
     *
     * @param object The 3D object to add.
     * @return A reference to this instance.
     */
    public Object3D add(Object3D object) {
        if (object == this) {
            System.err.println("THREE.Object3D.add: object can't be added as a child of itself.");
            return this;
        }

        if (object != null && object.isObject3D) {
            object.removeFromParent();
            object.parent = this;
            this.children.add(object);

            // Dispatch events
            _addedEvent.target = object;
            object.dispatchEvent(_addedEvent);

            _childaddedEvent.target = this;
            _childaddedEvent.child = object;
            this.dispatchEvent(_childaddedEvent);
        } else {
            System.err.println("THREE.Object3D.add: object not an instance of THREE.Object3D.");
        }

        return this;
    }

    /**
     * Removes the given 3D object as child from this 3D object.
     * An arbitrary number of objects may be removed.
     *
     * @param object The 3D object to remove.
     * @return A reference to this instance.
     */
    public Object3D remove(Object3D object) {
        int index = this.children.indexOf(object);

        if (index != -1) {
            object.parent = null;
            this.children.remove(index);

            // Dispatch events
            _removedEvent.target = object;
            object.dispatchEvent(_removedEvent);

            _childremovedEvent.target = this;
            _childremovedEvent.child = object;
            this.dispatchEvent(_childremovedEvent);
        }

        return this;
    }

    /**
     * Removes this 3D object from its current parent.
     *
     * @return A reference to this instance.
     */
    public Object3D removeFromParent() {
        if (this.parent != null) {
            this.parent.remove(this);
        }
        return this;
    }

    /**
     * Removes all child objects.
     *
     * @return A reference to this instance.
     */
    public Object3D clear() {
        while (!this.children.isEmpty()) {
            this.remove(this.children.get(0));
        }
        return this;
    }

    /**
     * Adds the given 3D object as a child of this 3D object, while maintaining the object's world
     * transform. This method does not support scene graphs having non-uniformly-scaled nodes(s).
     *
     * @param object The 3D object to attach.
     * @return A reference to this instance.
     */
    public Object3D attach(Object3D object) {
        // adds object as a child of this, while maintaining the object's world transform

        // Note: This method does not support scene graphs having non-uniformly-scaled nodes(s)

        this.updateWorldMatrix(true, false);
        _m1.copy(this.matrixWorld).invert();

        if (object.parent != null) {
            object.parent.updateWorldMatrix(true, false);
            _m1.multiply(object.parent.matrixWorld);
        }

        object.applyMatrix4(_m1);
        object.removeFromParent();
        object.parent = this;
        this.children.add(object);

        object.updateWorldMatrix(false, true);

        // Dispatch events
        _addedEvent.target = object;
        object.dispatchEvent(_addedEvent);

        _childaddedEvent.target = this;
        _childaddedEvent.child = object;
        this.dispatchEvent(_childaddedEvent);

        return this;
    }

    /**
     * Searches through the 3D object and its children, starting with the 3D object
     * itself, and returns the first with a matching ID.
     *
     * @param id The id.
     * @return The found 3D object. Returns `null` if no 3D object has been found.
     */
    public Object3D getObjectById(int id) {
        return this.getObjectByProperty("id", id);
    }

    /**
     * Searches through the 3D object and its children, starting with the 3D object
     * itself, and returns the first with a matching name.
     *
     * @param name The name.
     * @return The found 3D object. Returns `null` if no 3D object has been found.
     */
    public Object3D getObjectByName(String name) {
        return this.getObjectByProperty("name", name);
    }

    /**
     * Searches through the 3D object and its children, starting with the 3D object
     * itself, and returns the first with a matching property value.
     *
     * @param name The name of the property.
     * @param value The value.
     * @return The found 3D object. Returns `null` if no 3D object has been found.
     */
    public Object3D getObjectByProperty(String name, Object value) {
        if (this.getProperty(name).equals(value)) return this;

        for (Object3D child : this.children) {
            Object3D object = child.getObjectByProperty(name, value);
            if (object != null) {
                return object;
            }
        }

        return null;
    }

    /**
     * Returns a vector representing the position of the 3D object in world space.
     *
     * @param target The target vector the result is stored to.
     * @return The 3D object's position in world space.
     */
    public Vector3 getWorldPosition(Vector3 target) {
        this.updateWorldMatrix(true, false);
        return target.setFromMatrixPosition(this.matrixWorld);
    }

    /**
     * Returns a Quaternion representing the position of the 3D object in world space.
     *
     * @param target The target Quaternion the result is stored to.
     * @return The 3D object's rotation in world space.
     */
    public Quaternion getWorldQuaternion(Quaternion target) {
        this.updateWorldMatrix(true, false);
        this.matrixWorld.decompose(_position, target, _scale);
        return target;
    }

    /**
     * Returns a vector representing the scale of the 3D object in world space.
     *
     * @param target The target vector the result is stored to.
     * @return The 3D object's scale in world space.
     */
    public Vector3 getWorldScale(Vector3 target) {
        this.updateWorldMatrix(true, false);
        this.matrixWorld.decompose(_position, _quaternion, target);
        return target;
    }

    /**
     * Returns a vector representing the ("look") direction of the 3D object in world space.
     *
     * @param target The target vector the result is stored to.
     * @return The 3D object's direction in world space.
     */
    public Vector3 getWorldDirection(Vector3 target) {
        this.updateWorldMatrix(true, false);
        float[] e = this.matrixWorld.elements;
        return target.set(e[8], e[9], e[10]).normalize();
    }

    /**
     * Abstract method to get intersections between a casted ray and this
     * 3D object. Renderable 3D objects such as {@link Mesh}, {@link Line} or {@link Points}
     * implement this method in order to use raycasting.
     *
     * @param raycaster The raycaster.
     * @param intersects An array holding the result of the method.
     */
    public void raycast(Object raycaster, List<Object> intersects) {
    }

    /**
     * Executes the callback on this 3D object and all descendants.
     *
     * Note: Modifying the scene graph inside the callback is discouraged.
     *
     * @param callback A callback function that allows to process the current 3D object.
     */
    public void traverse(java.util.function.Consumer<Object3D> callback) {
        callback.accept(this);

        for (Object3D child : this.children) {
            child.traverse(callback);
        }
    }

    /**
     * Like {@link Object3D#traverse}, but the callback will only be executed for visible 3D objects.
     * Descendants of invisible 3D objects are not traversed.
     *
     * Note: Modifying the scene graph inside the callback is discouraged.
     *
     * @param callback A callback function that allows to process the current 3D object.
     */
    public void traverseVisible(java.util.function.Consumer<Object3D> callback) {
        if (!this.visible) return;

        callback.accept(this);

        for (Object3D child : this.children) {
            child.traverseVisible(callback);
        }
    }

    /**
     * Like {@link Object3D#traverse}, but the callback will only be executed for all ancestors.
     *
     * Note: Modifying the scene graph inside the callback is discouraged.
     *
     * @param callback A callback function that allows to process the current 3D object.
     */
    public void traverseAncestors(java.util.function.Consumer<Object3D> callback) {
        Object3D parent = this.parent;

        if (parent != null) {
            callback.accept(parent);
            parent.traverseAncestors(callback);
        }
    }

    /**
     * Updates the transformation matrix in local space by computing it from the current
     * position, rotation and scale values.
     */
    public void updateMatrix() {
        this.matrix.compose(this.position, this.quaternion, this.scale);
        this.matrixWorldNeedsUpdate = true;
    }

    /**
     * Updates the transformation matrix in world space of this 3D objects and its descendants.
     *
     * To ensure correct results, this method also recomputes the 3D object's transformation matrix in
     * local space. The computation of the local and world matrix can be controlled with the
     * {@link Object3D#matrixAutoUpdate} and {@link Object3D#matrixWorldAutoUpdate} flags which are both
     * `true` by default.  Set these flags to `false` if you need more control over the update matrix process.
     *
     * @param force When set to `true`, a recomputation of world matrices is forced even
     * when {@link Object3D#matrixWorldAutoUpdate} is set to `false`.
     */
    public void updateMatrixWorld(boolean force) {
        if (this.matrixAutoUpdate) this.updateMatrix();

        if (this.matrixWorldNeedsUpdate || force) {
            if (this.parent == null) {
                this.matrixWorld.copy(this.matrix);
            } else {
                this.matrixWorld.multiplyMatrices(this.parent.matrixWorld, this.matrix);
            }

            this.matrixWorldNeedsUpdate = false;
            force = true;
        }

        // make sure descendants are updated if required
        for (Object3D child : this.children) {
            child.updateMatrixWorld(force);
        }
    }

    /**
     * An alternative version of {@link Object3D#updateMatrixWorld} with more control over the
     * update of ancestor and descendant nodes.
     *
     * @param updateParents Whether ancestor nodes should be updated or not.
     * @param updateChildren Whether descendant nodes should be updated or not.
     */
    public void updateWorldMatrix(boolean updateParents, boolean updateChildren) {
        if (updateParents && this.parent != null) {
            this.parent.updateWorldMatrix(true, false);
        }

        if (this.matrixAutoUpdate) this.updateMatrix();

        if (this.parent == null) {
            this.matrixWorld.copy(this.matrix);
        } else {
            this.matrixWorld.multiplyMatrices(this.parent.matrixWorld, this.matrix);
        }

        // make sure descendants are updated
        if (updateChildren) {
            for (Object3D child : this.children) {
                child.updateWorldMatrix(false, true);
            }
        }
    }

    /**
     * Returns a new 3D object with copied values from this instance.
     *
     * @param recursive When set to `true`, descendants of the 3D object are also cloned.
     * @return A clone of this instance.
     */
    public Object3D clone(boolean recursive) {
        return new Object3D().copy(this, recursive);
    }

    /**
     * Copies the values of the given 3D object to this instance.
     *
     * @param source The 3D object to copy.
     * @param recursive When set to `true`, descendants of the 3D object are cloned.
     * @return A reference to this instance.
     */
    public Object3D copy(Object3D source, boolean recursive) {
        this.name = source.name;
        this.type = source.type;
        this.up.copy(source.up);

        this.position.copy(source.position);
        this.rotation.order = source.rotation.order;
        this.quaternion.copy(source.quaternion);
        this.scale.copy(source.scale);

        this.matrix.copy(source.matrix);
        this.matrixWorld.copy(source.matrixWorld);

        this.matrixAutoUpdate = source.matrixAutoUpdate;
        this.matrixWorldAutoUpdate = source.matrixWorldAutoUpdate;
        this.matrixWorldNeedsUpdate = source.matrixWorldNeedsUpdate;

        this.layers.copy(source.layers);
        this.visible = source.visible;
        this.castShadow = source.castShadow;
        this.receiveShadow = source.receiveShadow;
        this.frustumCulled = source.frustumCulled;
        this.renderOrder = source.renderOrder;

        this.animations.addAll(source.animations);
        this.customDepthMaterial = source.customDepthMaterial;
        this.customDistanceMaterial = source.customDistanceMaterial;

        // TODO: Implement proper userData copying
        // this.userData = JSON.parse(JSON.stringify(source.userData));

        if (recursive) {
            for (Object3D child : source.children) {
                this.add(child.clone(true));
            }
        }

        return this;
    }

    // Helper methods

    /**
     * Checks if this object is a camera.
     * @return True if this object is a camera, false otherwise.
     */
    protected boolean isCamera() {
        return this.type.equals("Camera") || this.type.equals("PerspectiveCamera") || this.type.equals("OrthographicCamera") || this.type.equals("CubeCamera") || this.type.equals("ArrayCamera") || this.type.equals("StereoCamera");
    }

    /**
     * Checks if this object is a light.
     * @return True if this object is a light, false otherwise.
     */
    protected boolean isLight() {
        return this.type.equals("Light") || this.type.equals("AmbientLight") || this.type.equals("DirectionalLight") || this.type.equals("HemisphereLight") || this.type.equals("PointLight") || this.type.equals("RectAreaLight") || this.type.equals("SpotLight");
    }

    /**
     * Gets a property by name using reflection.
     * @param name The property name.
     * @return The property value.
     */
    protected Object getProperty(String name) {
        try {
            java.lang.reflect.Field field = this.getClass().getField(name);
            return field.get(this);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Custom event class with child property for childadded/childremoved events.
     */
    public static class Event extends EventDispatcher.Event {
        public Object3D child;

        public Event(String type) {
            super(type);
        }
    }
}
