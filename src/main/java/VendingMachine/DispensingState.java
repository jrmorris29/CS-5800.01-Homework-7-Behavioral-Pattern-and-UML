package VendingMachine;

public class DispensingState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        System.out.println("Currently dispensing. Please wait.");
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.println("Currently dispensing. Cannot insert money.");
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        Snack selected = machine.getSelectedSnack();
        if (selected == null) {
            System.out.println("No snack selected.");
            machine.setState(new IdleState());
            return;
        }
        SnackDispenseHandler handler = machine.getSnackDispenseHandler();
        if (handler == null) {
            System.out.println("No dispense handler configured.");
            machine.refund();
            machine.setState(new IdleState());
            return;
        }
        handler.handle(selected.getName(), machine);
    }

    @Override
    public String getName() {
        return "DispensingSnack";
    }
}
