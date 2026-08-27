package commandPattern;

public class BrightnessUp implements Command {

    private Light light;

    public BrightnessUp(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.increaseBrightness();
    }

}