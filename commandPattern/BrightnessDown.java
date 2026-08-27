package commandPattern;

public class BrightnessDown implements Command {

    private Light light;

    public BrightnessDown(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.decreaseBrightness();
    }

}