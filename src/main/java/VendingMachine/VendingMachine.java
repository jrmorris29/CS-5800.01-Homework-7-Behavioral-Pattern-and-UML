package VendingMachine;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private StateOfVendingMachine state;
    private final Map<String, Snack> snacks;
    private SnackDispenseHandler snackDispenseHandler;
    private Snack selectedSnack;
    private double currentBalance;

    public VendingMachine() {
        this.state = new IdleState();
        this.snacks = new HashMap<>();
        this.currentBalance = 0;
    }

    public void addSnack(Snack snack) {
        snacks.put(snack.getName(), snack);
    }

    public Snack getSnack(String name) {
        return snacks.get(name);
    }

    public void selectSnack(String snackName) {
        state.selectSnack(this, snackName);
    }

    public void insertMoney(double amount) {
        state.insertMoney(this, amount);
    }

    public void dispenseSnack() {
        state.dispenseSnack(this);
    }

    public void setState(StateOfVendingMachine state) {
        this.state = state;
        System.out.println("Vending machine state: " + state.getName());
    }

    public StateOfVendingMachine getState() {
        return state;
    }

    public void setSnackDispenseHandler(SnackDispenseHandler handler) {
        this.snackDispenseHandler = handler;
    }

    public SnackDispenseHandler getSnackDispenseHandler() {
        return snackDispenseHandler;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public void setSelectedSnack(Snack selectedSnack) {
        this.selectedSnack = selectedSnack;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void addMoney(double amount) {
        currentBalance += amount;
    }

    public void setCurrentBalance(double amount) {
        currentBalance = amount;
    }

    public void refund() {
        if (currentBalance > 0) {
            System.out.println("Returning money: " + currentBalance);
            currentBalance = 0;
        }
    }
}
