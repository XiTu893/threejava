/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class representing an event dispatcher. This class allows objects to emit events
 * and register listeners for those events.
 */
public class EventDispatcher {

    /**
     * This flag can be used for type testing.
     */
    public static final boolean isEventDispatcher = true;

    /**
     * A map of event types to lists of listeners.
     */
    private Map<String, List<EventListener>> listeners;

    /**
     * Constructs a new event dispatcher.
     */
    public EventDispatcher() {
        this.listeners = new HashMap<>();
    }

    /**
     * Adds an event listener for the given event type.
     *
     * @param type The event type.
     * @param listener The event listener.
     * @return A reference to this event dispatcher.
     */
    public EventDispatcher addEventListener(String type, EventListener listener) {
        if (!this.listeners.containsKey(type)) {
            this.listeners.put(type, new ArrayList<>());
        }

        if (!this.listeners.get(type).contains(listener)) {
            this.listeners.get(type).add(listener);
        }

        return this;
    }

    /**
     * Removes an event listener for the given event type.
     *
     * @param type The event type.
     * @param listener The event listener.
     * @return A reference to this event dispatcher.
     */
    public EventDispatcher removeEventListener(String type, EventListener listener) {
        List<EventListener> listeners = this.listeners.get(type);

        if (listeners != null) {
            listeners.remove(listener);

            if (listeners.isEmpty()) {
                this.listeners.remove(type);
            }
        }

        return this;
    }

    /**
     * Checks if an event listener is registered for the given event type.
     *
     * @param type The event type.
     * @param listener The event listener.
     * @return True if the listener is registered, false otherwise.
     */
    public boolean hasEventListener(String type, EventListener listener) {
        List<EventListener> listeners = this.listeners.get(type);
        return listeners != null && listeners.contains(listener);
    }

    /**
     * Dispatches an event to all registered listeners for the event type.
     *
     * @param event The event to dispatch.
     * @return True if the event was dispatched, false otherwise.
     */
    public boolean dispatchEvent(Event event) {
        List<EventListener> listeners = this.listeners.get(event.type);

        if (listeners != null) {
            for (EventListener listener : listeners) {
                listener.onEvent(event);
            }

            return true;
        }

        return false;
    }

    /**
     * Interface representing an event listener.
     */
    public interface EventListener {
        /**
         * Called when an event is dispatched.
         *
         * @param event The event.
         */
        void onEvent(Event event);
    }

    /**
     * Class representing an event.
     */
    public static class Event {
        /**
         * The event type.
         */
        public String type;

        /**
         * The target of the event.
         */
        public Object target;

        /**
         * Constructs a new event with the given type.
         *
         * @param type The event type.
         */
        public Event(String type) {
            this.type = type;
        }
    }
}
