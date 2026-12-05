package com.ashish.lld.state;

public class VendingMachine {
    private MachineState currentState;
    private double currentBalance;
    private String selectedItem;

    public VendingMachine() {
        this.currentState = new IdleState();
        this.currentBalance = 0.0;
        this.selectedItem = null;
    }

    public void setCurrentState(MachineState state) {
        this.currentState = state;
    }

    public void selectItem(String itemName) {
        currentState.selectItem(this, itemName);
    }

    public void insertCoin(double amount) {
        currentState.insertCoin(this, amount);
    }

    public void setState(MachineState state) {
        this.currentState = state;
    }   

    public void dispenseItem() {
        currentState.dispenseItem(this);
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void addToBalance(double amount) {
        this.currentBalance += amount;
    }

    public void resetBalance() {
        this.currentBalance = 0.0;
    }

    public String getSelectedItem() {
        return selectedItem;
    }

    public void setSelectedItem(String selectedItem) {
        this.selectedItem = selectedItem;
    }
    
}
