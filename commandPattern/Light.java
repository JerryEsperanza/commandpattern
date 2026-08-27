package commandPattern;

public class Light implements Device {

    private boolean isOn = false;
    private int brightness = 50;

    @Override
    public void switchOn() {

        if (!isOn) {
            isOn = true;
            System.out.println("Light is now ON.");
            System.out.println("Light brightness is " + brightness + "%.");
        } else {
            System.out.println("Light is already ON.");
        }

    }

    @Override
    public void switchOff() {

        if (isOn) {
            isOn = false;
            System.out.println("Light is now OFF.");
        } else {
            System.out.println("Light is already OFF.");
        }

    }

    public void increaseBrightness() {

        if (!isOn) {
            System.out.println("Please turn on the light first.");
            return;
        }

        if (brightness < 100) {
            brightness += 10;
        }

        System.out.println("Light brightness is now "
                + brightness + "%.");

    }

    public void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Please turn on the light first.");
            return;
        }

        if (brightness > 0) {
            brightness -= 10;
        }

        System.out.println("Light brightness is now "
                + brightness + "%.");

    }

}