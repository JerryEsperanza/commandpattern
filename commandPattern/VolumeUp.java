package commandPattern;

public class VolumeUp implements Command {

    private Tv tv;

    public VolumeUp(Tv tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.increaseVolume();
    }

}