package com.github.st1cko.util;

import javafx.event.Event;
import javafx.event.EventType;

public final class CustomActionEvent extends Event {
    public static final EventType<CustomActionEvent> EDIT = new EventType<>(Event.ANY, "EDIT");
    public static final EventType<CustomActionEvent> DELETE = new EventType<>(Event.ANY, "DELETE");
    public static final EventType<CustomActionEvent> ADD = new EventType<>(Event.ANY, "ADD");
    public static final EventType<CustomActionEvent> SIMULATE = new EventType<>(Event.ANY, "SIMULATE");
    public static final EventType<CustomActionEvent> UPDATE_DB = new EventType<>(Event.ANY, "UPDATE USER");

    private final Object data;
    private final Object actualSource;

    public CustomActionEvent(EventType<? extends CustomActionEvent> eventType, Object data, Object actualSource) {
        super(eventType);
        this.data = data;
        this.actualSource = actualSource;
    }

    public Object getData() {
        return data;
    }

    public Object getActualSource() {
        return actualSource;
    }

    @Override 
    public EventType<? extends CustomActionEvent> getEventType() {
        return (EventType<? extends CustomActionEvent>) super.getEventType();
    }
}
