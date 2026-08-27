package commandPattern;

import java.util.Scanner;

public class ViewerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Tv tv = new Tv();
        Light light = new Light();

        RemoteControl remote = new RemoteControl();

        boolean running = true;

        System.out.println("======================================");
        System.out.println("       SMART HOME AUTOMATION");
        System.out.println("======================================");

        while (running) {

            System.out.println();
            System.out.println("Select a device:");
            System.out.println("1. TV");
            System.out.println("2. Light");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {

                boolean tvMenu = true;

                while (tvMenu) {

                    System.out.println();
                    System.out.println("---------- TV ----------");
                    System.out.println("turn on");
                    System.out.println("turn off");
                    System.out.println("volume up");
                    System.out.println("volume down");
                    System.out.println("back");

                    System.out.print("Enter command: ");

                    String command = scanner.nextLine()
                            .toLowerCase()
                            .trim();

                    if (command.equals("turn on")) {

                        remote.setCommand(new PowerOn(tv));
                        remote.clickButton();

                    } else if (command.equals("turn off")) {

                        remote.setCommand(new PowerOff(tv));
                        remote.clickButton();

                    } else if (command.equals("volume up")) {

                        remote.setCommand(new VolumeUp(tv));
                        remote.clickButton();

                    } else if (command.equals("volume down")) {

                        remote.setCommand(new VolumeDown(tv));
                        remote.clickButton();

                    } else if (command.equals("back")) {

                        tvMenu = false;

                    } else {

                        System.out.println("Invalid command.");

                    }
                }

            } else if (choice.equals("2")) {

                boolean lightMenu = true;

                while (lightMenu) {

                    System.out.println();
                    System.out.println("---------- LIGHT ----------");
                    System.out.println("turn on");
                    System.out.println("turn off");
                    System.out.println("brightness up");
                    System.out.println("brightness down");
                    System.out.println("back");

                    System.out.print("Enter command: ");

                    String command = scanner.nextLine()
                            .toLowerCase()
                            .trim();

                    if (command.equals("turn on")) {

                        remote.setCommand(new PowerOn(light));
                        remote.clickButton();

                    } else if (command.equals("turn off")) {

                        remote.setCommand(new PowerOff(light));
                        remote.clickButton();

                    } else if (command.equals("brightness up")) {

                        remote.setCommand(new BrightnessUp(light));
                        remote.clickButton();

                    } else if (command.equals("brightness down")) {

                        remote.setCommand(new BrightnessDown(light));
                        remote.clickButton();

                    } else if (command.equals("back")) {

                        lightMenu = false;

                    } else {

                        System.out.println("Invalid command.");

                    }
                }

            } else if (choice.equals("3")) {

                running = false;

            } else {

                System.out.println("Invalid choice.");

            }
        }

        scanner.close();

        System.out.println();
        System.out.println("Smart Home Automation ended.");
    }
}