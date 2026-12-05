package com.ashish.lld.state;

public class IdleState implements MachineState {
    @Override
    public void selectItem(VendingMachine context, String itemName) {
        context.setSelectedItem(itemName);
        context.setCurrentState(new ItemSelectedState());
    }

    @Override
    public void insertCoin(VendingMachine context, double amount) {
        System.out.println("Please select an item before inserting coins.");
        return;
    }

    @Override
    public void dispenseItem(VendingMachine context) {
       System.out.println("Please select an item and insert coins before dispensing."); 
    }
}
