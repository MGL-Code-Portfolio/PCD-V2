package iscot.client.decisors;

import iscot.client.Client;
import iscot.enums.AirConditioningMode;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.high_level.*;
import iscot.events.sensor_events.GroundMoistureSensorEvent;
import iscot.events.sensor_events.HumiditySensorEvent;
import iscot.events.sensor_events.LightSensorEvent;
import iscot.events.sensor_events.TemperatureSensorEvent;

import java.io.IOException;
import java.util.List;

public class Decisor extends Client {
    private static final double MIN_LIGHT = 500;
    private static final double MIN_TEMPERATURE = 18;
    private static final double MAX_TEMPERATURE = 26;
    private static final double TARGET_TEMPERATURE = 22;
    private static final double MAX_HUMIDITY = 70;
    private static final double MIN_SOIL_MOISTURE = 30;

    private boolean lightsOn = false;
    private boolean ventilationOn = false;
    private boolean irrigationOn = false;
    private AirConditioningMode acMode = AirConditioningMode.Desligado;

    public Decisor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area, Type.DECIDER);
    }

    @Override
    public List<Category> getCategories() {
        return List.of(Category.values());
    }

    @Override
    public void createGUI(){}

    @Override
    protected void handleEvent(Event event) {
        HighLevelOrderEvent order = null;

        if(event instanceof LightSensorEvent light) {
            boolean on = light.getValue() < MIN_LIGHT;
            if(on != lightsOn) {
                lightsOn = on;
                order = new AreaLightingOrderEvent(getArea(), on);
            }

        } else if(event instanceof TemperatureSensorEvent temperature) {
            AirConditioningMode mode = AirConditioningMode.Desligado;
            if(temperature.getValue() < MIN_TEMPERATURE) {
                mode = AirConditioningMode.Aquecimento;
            } else if(temperature.getValue() > MAX_TEMPERATURE) {
                mode = AirConditioningMode.Frio;
            }
            if(mode != acMode) {
                acMode = mode;
                order = new AreaTemperatureOrderEvent(getArea(), mode, TARGET_TEMPERATURE);
            }

        } else if(event instanceof HumiditySensorEvent humidity) {
            boolean on = humidity.getValue() > MAX_HUMIDITY;
            if(on != ventilationOn) {
                ventilationOn = on;
                order = new AreaVentilationOrderEvent(getArea(), on);
            }

        } else if(event instanceof GroundMoistureSensorEvent soil) {
            boolean on = soil.getValue() < MIN_SOIL_MOISTURE;
            if(on != irrigationOn) {
                irrigationOn = on;
                order = new AreaIrrigationOrderEvent(getArea(), on);
            }
        }

        if(order != null) {
            try {
                sendEvent(order);
            } catch (IOException e) {
                System.err.println("Erro ao enviar ordem: " + e.getMessage());
            }
        }
    }
}
