package VendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VendingMachineStateTest {

    private VendingMachine machine;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();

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
    }

    @Test
    void initialStateIsIdle() {
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void selectSnackFromIdleMovesToWaitingForMoney() {
        machine.selectSnack("Coke");
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
        assertNotNull(machine.getSelectedSnack());
        assertEquals("Coke", machine.getSelectedSnack().getName());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void selectUnknownSnackStaysIdle() {
        machine.selectSnack("UnknownSnack");
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void insertMoneyAccumulatesAndCanTriggerDispensingState() {
        machine.selectSnack("Coke");
        machine.insertMoney(1.00);
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
        assertEquals(1.00, machine.getCurrentBalance(), 0.0001);
        machine.insertMoney(1.00);
        assertTrue(machine.getState() instanceof DispensingState);
        assertEquals(2.00, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void fullPurchaseFlowReducesQuantityAndResetsToIdle() {
        Snack coke = machine.getSnack("Coke");
        int start = coke.getQuantity();
        machine.selectSnack("Coke");
        machine.insertMoney(2.00);
        machine.dispenseSnack();
        assertEquals(start - 1, coke.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void snickersQuantityReachesZeroAndThenCannotBeBought() {
        Snack snickers = machine.getSnack("Snickers");
        assertEquals(2, snickers.getQuantity());

        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(1, snickers.getQuantity());

        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(0, snickers.getQuantity());

        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(0, snickers.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void insufficientMoneyDoesNotDispenseSnackOrChangeQuantity() {
        Snack pepsi = machine.getSnack("Pepsi");
        int start = pepsi.getQuantity();
        machine.selectSnack("Pepsi");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(start, pepsi.getQuantity());
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
        assertEquals(1.00, machine.getCurrentBalance(), 0.0001);
    }
}
