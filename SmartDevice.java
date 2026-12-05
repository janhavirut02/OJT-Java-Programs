package janhavi;

public interface SmartDevice {
	void turnOn();
    void turnOff();
    String getStatus();
    
    default void reset() {
    System.out.println("Resetting device to factory defaults...");
    turnOff();
}
}
