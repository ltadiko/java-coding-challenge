package dev.lakshman.hackerrank.bol;

public sealed interface DeviceInterface permits DeviceInterface.TemperatureEvent, DeviceInterface.MotionEvent, DeviceInterface.ConnectivityEvent {
    record TemperatureEvent(double temperature) implements DeviceInterface {
    }
    record MotionEvent(int motion) implements DeviceInterface {
    }
    record ConnectivityEvent(String connectivityType) implements DeviceInterface {
    }

     default String getEventSummary(DeviceInterface event) {
        return switch (event) {
            case DeviceInterface.TemperatureEvent t ->
                    String.format("Thermal update: %.1f°C", t.temperature());

            case DeviceInterface.MotionEvent m ->
                    "Motion detected level: " + m.motion();

            case DeviceInterface.ConnectivityEvent c ->
                    "Connection status changed to: " + c.connectivityType();

            // Look! No 'default' case needed because the interface is sealed.
        };
    }
}
