package janhavi;

 public class Smartlight implements SmartDevice {

    private boolean isOn;
    private int brightness;

    Smartlight() {
        isOn = false;
        brightness = 50;
    }

    public void setbrightness(int level) {
        if (level>=0 && level <= 100) {
            brightness = level;
        }
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public String getStatus() {
        if (isOn) {
            return "Light is ON at" + brightness + "% brightness";
        }else {
            return "Light is OFF";
        }
    }
}