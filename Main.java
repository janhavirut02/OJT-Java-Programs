package janhavi;

public class Main {

    public static void main(String[] args) {

        Smartlight light = new Smartlight();

        SmartThermostat thermostat = new SmartThermostat();

       
        light.setbrightness(80);
        light.turnOn();

        System.out.println("SMART LIGHT");
        System.out.println(light.getStatus());
        thermostat.setTemperature(24.5);
        thermostat.turnOn();
        System.out.println("SMART THERMOSTAT");
        System.out.println(thermostat.getStatus());
        System.out.println("RESET SMART LIGHT");
        light.reset();

        System.out.println(light.getStatus());
    }
}