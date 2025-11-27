package VendingMachine;

public class WaitingForMoneyState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        System.out.println("Snack already selected. Finish this transaction first.");
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        machine.addMoney(amount);
        Snack selected = machine.getSelectedSnack();
        System.out.println("Inserted " + amount + ". Current balance: " + machine.getCurrentBalance());
        if (selected != null && machine.getCurrentBalance() >= selected.getPrice()) {
            machine.setState(new DispensingState());
        }
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        System.out.println("Insert enough money, then dispense.");
    }

    @Override
    public String getName() {
        return "WaitingForMoney";
    }
}
