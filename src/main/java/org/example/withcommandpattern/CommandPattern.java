package org.example.withcommandpattern;

interface Device{
    void turnOn();
    void turnOff();
}
class Television implements Device{

    @Override
    public void turnOn(){
        System.out.println("Turn on TV");
    }

    @Override
    public void turnOff(){
        System.out.println("Turn off TV");
    }

//    public void increaseVolume(){
//        System.out.println("Volume increased 1 unit.");
//    }
}
class Fan implements Device {

    @Override
    public void turnOn() {
        System.out.println("Fan is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan is OFF");
    }
}
class AirConditioner implements Device{

    @Override
    public void turnOn() {
        System.out.println("Air Conditioner is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Air Conditioner is OFF");
    }
}


interface Command{
    void execute();
}
class TurnOnCommand implements Command{
    private Device device;

    public TurnOnCommand(Device device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOn();
    }
}
class TurnOffCommand implements Command{
    private Device device;

    public TurnOffCommand(Device device){
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOff();
    }
}
//class IncreaseVolumeTV implements Command{
//    private Television tv;
//    public IncreaseVolumeTV(Television tv){
//        this.tv = tv;
//    }
//
//    @Override
//    public void execute(){
//        tv.increaseVolume();
//    }
//}

//maybe phone
class RemoteControl {
    private Command command;

    public void setRemoteCommand(Command command){
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}



public class CommandPattern {
    public static void main(String[] args){
        Device tv = new Television();

        Command tvOnCommand = new TurnOnCommand(tv);

        RemoteControl remote = new RemoteControl();
        remote.setRemoteCommand(tvOnCommand);

        remote.pressButton();

//        Command tvOnCommandIncrease = new IncreaseVolumeTV((Television) tv);
//
//        remote.setRemoteCommand(tvOnCommandIncrease);
//
//        remote.pressButton();
    }
}

