package com.github.st1cko.util;

import javafx.event.Event;
import javafx.event.EventType;

public final class ButtonActionEvent extends Event {
    public static final EventType<ButtonActionEvent> EDIT = new EventType<>(Event.ANY, "EDIT");
    public static final EventType<ButtonActionEvent> DELETE = new EventType<>(Event.ANY, "DELETE");
    public static final EventType<ButtonActionEvent> ADD = new EventType<>(Event.ANY, "ADD");
    public static final EventType<ButtonActionEvent> SIMULATE = new EventType<>(Event.ANY, "SIMULATE");

    private final Object source;

    public ButtonActionEvent(EventType<? extends ButtonActionEvent> eventType, Object source) {
        super(eventType);
        this.source = source;
    }

    public Object getSource() {
        return source;
    }

    @Override 
    public EventType<? extends ButtonActionEvent> getEventType() {
        return (EventType<? extends ButtonActionEvent>) super.getEventType();
    }
}
