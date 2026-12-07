package com.github.st1cko.view.event;

import javafx.event.Event;
import javafx.event.EventType;

public class CardActionEvent extends Event {
    public static final EventType<CardActionEvent> ANY = new EventType<>(Event.ANY, "CARD_ACTION");
    public static final EventType<CardActionEvent> EDIT = new EventType<>(ANY, "CARD_EDIT");
    public static final EventType<CardActionEvent> DELETE = new EventType<>(ANY, "CARD_DELETE");

    private final Object source;

    public CardActionEvent(EventType<? extends CardActionEvent> eventType, Object source) {
        super(eventType);
        this.source = source;
    }

    public Object getSource() {
        return source;
    }

    @Override 
    public EventType<? extends CardActionEvent> getEventType() {
        return (EventType<? extends CardActionEvent>) super.getEventType();
    }
}
