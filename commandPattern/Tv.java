package commandPattern;

public class Tv implements Device {

    private boolean isOn = false;
    private int volume = 50;

    @Override
    public void switchOn() {

        if (!isOn) {
            isOn = true;
            System.out.println("TV is now ON.");
        } else {
            System.out.println("TV is already ON.");
        }

    }

    @Override
    public void switchOff() {

        if (isOn) {
            isOn = false;
            System.out.println("TV is now OFF.");
        } else {
            System.out.println("TV is already OFF.");
        }

    }

    public void increaseVolume() {

        if (!isOn) {
            System.out.println("Please turn on the TV first.");
            return;
        }

        if (volume < 100) {
            volume += 10;
        }

        System.out.println("TV volume is now " + volume + ".");

    }

    public void decreaseVolume() {

        if (!isOn) {
            System.out.println("Please turn on the TV first.");
            return;
        }

        if (volume > 0) {
            volume -= 10;
        }

        System.out.println("TV volume is now " + volume + ".");

    }

}