package org.example.withoutcommandpattern;

class Television{
    public void turnOn(){
        System.out.println("Turn on TV");
    }

    public void turnOff(){
        System.out.println("Turn off TV");
    }
}

class Fan {
    public void turnOn() {
        System.out.println("Fan is ON");
    }

    public void turnOff() {
        System.out.println("Fan is OFF");
    }
}


class AirConditioner {
    public void turnOn() {
        System.out.println("Air Conditioner is ON");
    }

    public void turnOff() {
        System.out.println("Air Conditioner is OFF");
    }
}


//maybe phone
class RemoteControl {
    private Television tv;
    private Fan fan;
    private AirConditioner airConditioner;

    public RemoteControl(Television tv, Fan fan, AirConditioner airConditioner) {
        this.tv = tv;
        this.fan = fan;
        this.airConditioner = airConditioner;
    }

    public void pressTVOn() {
        tv.turnOn();
    }

    public void pressTVOff() {
        tv.turnOff();
    }

    public void pressFanOn() {
        fan.turnOn();
    }

    public void pressFanOff() {
        fan.turnOff();
    }

    public void pressAirConditionerOn() {
        airConditioner.turnOn();
    }

    public void pressAirConditionerOff() {
        airConditioner.turnOff();
    }
}



public class NonCommandPattern {
    public static void main(String[] args){
        Television tv = new Television();
        Fan fan = new Fan();
        AirConditioner airConditioner = new AirConditioner();

        RemoteControl remote = new RemoteControl(tv, fan, airConditioner);

        remote.pressTVOn();
        remote.pressFanOn();
        remote.pressAirConditionerOn();

        remote.pressTVOff();
        remote.pressFanOff();
        remote.pressAirConditionerOff();
    }
}


//cons :