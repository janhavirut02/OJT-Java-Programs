package janhavi;

 public class SmartThermostat implements SmartDevice {

    private boolean isOn;
    private double temperature;

    SmartThermostat() {
        isOn = false;
        temperature=22.0;
    }

    public void setTemperature(double temp) {
        temperature=temp;
    }

    public void turnOn() {
        isOn=true;
    }

    public void turnOff() {
        isOn=false;
    }

    public String getStatus() {
        if (isOn) {
            return "Thermostat is ON, set to " + temperature + "°C";
        }else {
            return "Thermostat is OFF";
        }
    }
}