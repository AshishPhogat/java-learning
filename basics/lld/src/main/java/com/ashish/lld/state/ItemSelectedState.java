package com.ashish.lld.state;

public class ItemSelectedState implements MachineState {
    @Override 
    public void selectItem(VendingMachine context, String itemName) {
        System.out.println("Item already selected. Please insert coin.");
    }

    @Override 
    public void insertCoin(VendingMachine context, double amount) {
        context.addToBalance(amount);
        System.out.println("Inserted " + amount + ". Current balance: " + context.getCurrentBalance());
        context.setCurrentState(new DespenseItemState());   
    }

    @Override 
    public void dispenseItem(VendingMachine context) {
        System.out.println("Please insert coin before dispensing item.");   
    }
}
