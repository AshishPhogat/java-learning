package com.ashish.lld.command;

public class onCommand implements Command {
    
    private Light light;

    public onCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}
