package commandPattern;

public class RemoteControl {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void clickButton() {

        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command selected.");
        }

    }

}