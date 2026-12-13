package iscot.events;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;

import java.util.List;

public class RegistrationEvent extends Event {
    private final List<Category> categories;

    public RegistrationEvent(Areas area, Type type, List<Category> categories) {
        super(area, type);
        this.categories = List.copyOf(categories);
    }

    public List<Category> getCategories() {
        return categories;
    }
}
