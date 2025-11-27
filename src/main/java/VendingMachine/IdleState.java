package VendingMachine;

public class IdleState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        Snack snack = machine.getSnack(snackName);
        if (snack == null) {
            System.out.println("Snack " + snackName + " not found.");
            return;
        }
        machine.setSelectedSnack(snack);
        machine.setCurrentBalance(0);
        System.out.println("Selected " + snack.getName() + " Price: " + snack.getPrice());
        machine.setState(new WaitingForMoneyState());
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.println("Select a snack first.");
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        System.out.println("Select a snack and insert money first.");
    }

    @Override
    public String getName() {
        return "Idle";
    }
}
