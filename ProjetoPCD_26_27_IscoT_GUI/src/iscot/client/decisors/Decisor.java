package iscot.client.decisors;

import iscot.client.Client;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;

import java.util.List;

public class Decisor extends Client {
    public Decisor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area, Type.DECIDER);
    }

    public List<Category> getCategories() {
        return List.of(Category.values());
    }



    public void createGUI(){}
}
