package com.ashish.lld.state;

public class DespenseItemState implements MachineState {
    @Override
    public void selectItem(VendingMachine context, String itemName) {
        System.out.println("Item already selected. Please insert coin.");
    }

    @Override
    public void insertCoin(VendingMachine context, double amount) {
        System.out.println("Coin already inserted. Dispensing item.");
        context.dispenseItem();
    }

    @Override
    public void dispenseItem(VendingMachine context) {
        System.out.println("Dispensing item...");
        context.setState(new IdleState());
    }   
}
