package commandPattern;

public class VolumeDown implements Command {

    private Tv tv;

    public VolumeDown(Tv tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.decreaseVolume();
    }

}