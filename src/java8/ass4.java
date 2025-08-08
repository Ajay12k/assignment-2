package java8;

interface Power {
    void turnOn(); // Abstract method
    default void showStatus() { // Default method
        System.out.println("Power status: ON");
    }
}

class Machine implements Power {
    public void turnOn() {
        System.out.println("Machine is turned ON.");
    }
}

public class ass4 {
    public static void main(String[] args) {
        Machine m = new Machine();
        m.turnOn();
        m.showStatus();
    }
}
