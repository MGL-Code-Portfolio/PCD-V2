package iscot.server;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.high_level.HighLevelOrderEvent;
import iscot.events.sensor_events.SensorEvent;

public record TopicKey(Category category, Type type, Areas area) {
    public static TopicKey of(Event event) {
        Category category;
        if(event instanceof SensorEvent sensorEvent) {
            category = sensorEvent.getCategory();
        } else if (event instanceof HighLevelOrderEvent orderEvent) {
            category = orderEvent.getCategory();
        } else {
            throw new IllegalArgumentException("Invalid event type" + event);
        }
        return new TopicKey(category, event.getType(), event.getArea());
    }
}
