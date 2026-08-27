classDiagram

class ViewerApp {
    +main(String[] args)
}

class RemoteControl {
    -Command command
    +setCommand(Command command)
    +clickButton()
}

class Command {
    <<interface>>
    +execute()
}

class Device {
    <<interface>>
    +switchOn()
    +switchOff()
}

class PowerOn {
    -Device device
    +PowerOn(Device device)
    +execute()
}

class PowerOff {
    -Device device
    +PowerOff(Device device)
    +execute()
}

class VolumeUp {
    -Tv tv
    +VolumeUp(Tv tv)
    +execute()
}

class VolumeDown {
    -Tv tv
    +VolumeDown(Tv tv)
    +execute()
}

class BrightnessUp {
    -Light light
    +BrightnessUp(Light light)
    +execute()
}

class BrightnessDown {
    -Light light
    +BrightnessDown(Light light)
    +execute()
}

class Tv {
    -boolean isOn
    -int volume
    +switchOn()
    +switchOff()
    +increaseVolume()
    +decreaseVolume()
}

class Light {
    -boolean isOn
    -int brightness
    +switchOn()
    +switchOff()
    +increaseBrightness()
    +decreaseBrightness()
}

ViewerApp --> RemoteControl : uses

RemoteControl --> Command : stores

Command <|.. PowerOn
Command <|.. PowerOff
Command <|.. VolumeUp
Command <|.. VolumeDown
Command <|.. BrightnessUp
Command <|.. BrightnessDown

Device <|.. Tv
Device <|.. Light

PowerOn --> Device : controls
PowerOff --> Device : controls
VolumeUp --> Tv : controls
VolumeDown --> Tv : controls
BrightnessUp --> Light : controls
BrightnessDown --> Light : controls