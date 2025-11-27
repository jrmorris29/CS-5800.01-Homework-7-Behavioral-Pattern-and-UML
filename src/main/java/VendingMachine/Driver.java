package VendingMachine;

public class Driver {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();

        machine.addSnack(new Snack("Coke", 1.50, 5));
        machine.addSnack(new Snack("Pepsi", 1.50, 5));
        machine.addSnack(new Snack("Cheetos", 1.25, 5));
        machine.addSnack(new Snack("Doritos", 1.25, 5));
        machine.addSnack(new Snack("KitKat", 1.00, 5));
        machine.addSnack(new Snack("Snickers", 1.00, 2));

        SnackDispenseHandler coke = new SnackDispenseHandler("Coke");
        SnackDispenseHandler pepsi = new SnackDispenseHandler("Pepsi");
        SnackDispenseHandler cheetos = new SnackDispenseHandler("Cheetos");
        SnackDispenseHandler doritos = new SnackDispenseHandler("Doritos");
        SnackDispenseHandler kitkat = new SnackDispenseHandler("KitKat");
        SnackDispenseHandler snickers = new SnackDispenseHandler("Snickers");

        coke.setNextHandler(pepsi);
        pepsi.setNextHandler(cheetos);
        cheetos.setNextHandler(doritos);
        doritos.setNextHandler(kitkat);
        kitkat.setNextHandler(snickers);

        machine.setSnackDispenseHandler(coke);

        System.out.println("----- Buy Coke -----");
        machine.selectSnack("Coke");
        machine.insertMoney(2.00);
        machine.dispenseSnack();

        System.out.println("----- Buy Snickers (1) -----");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        System.out.println("----- Buy Snickers (2) quantity goes to 0 -----");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        System.out.println("----- Attempt Snickers when quantity is 0 -----");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
    }
}
