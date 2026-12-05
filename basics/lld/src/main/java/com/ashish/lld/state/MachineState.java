package com.ashish.lld.state;

public interface MachineState {
    public void selectItem(VendingMachine context, String itemName);
    public void insertCoin(VendingMachine context, double amount);
    public void dispenseItem(VendingMachine context);
}
