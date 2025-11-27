package VendingMachine;

public class SnackDispenseHandler {
    private final String snackName;
    private SnackDispenseHandler nextHandler;

    public SnackDispenseHandler(String snackName) {
        this.snackName = snackName;
    }

    public void setNextHandler(SnackDispenseHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void handle(String requestedSnackName, VendingMachine machine) {
        if (requestedSnackName.equalsIgnoreCase(snackName)) {
            Snack snack = machine.getSnack(snackName);
            if (snack == null) {
                System.out.println(snackName + " not available.");
                machine.refund();
                machine.setSelectedSnack(null);
                machine.setState(new IdleState());
                return;
            }
            if (snack.getQuantity() <= 0) {
                System.out.println(snackName + " is out of stock.");
                machine.refund();
                machine.setSelectedSnack(null);
                machine.setState(new IdleState());
                return;
            }
            if (machine.getCurrentBalance() < snack.getPrice()) {
                System.out.println("Insufficient money for " + snackName + ".");
                machine.refund();
                machine.setSelectedSnack(null);
                machine.setState(new IdleState());
                return;
            }
            snack.decrementQuantity();
            System.out.println("Dispensing " + snackName);
            double change = machine.getCurrentBalance() - snack.getPrice();
            machine.setCurrentBalance(0);
            if (change > 0) {
                System.out.println("Returning change: " + change);
            }
            System.out.println("Remaining " + snackName + ": " + snack.getQuantity());
            if (snackName.equalsIgnoreCase("Snickers") && snack.getQuantity() == 0) {
                System.out.println("Snickers quantity has reached 0.");
            }
            machine.setSelectedSnack(null);
            machine.setState(new IdleState());
        } else if (nextHandler != null) {
            nextHandler.handle(requestedSnackName, machine);
        } else {
            System.out.println("Snack " + requestedSnackName + " not handled.");
            machine.refund();
            machine.setSelectedSnack(null);
            machine.setState(new IdleState());
        }
    }
}
