public class SecureAccount {
    private int pin;

    public SecureAccount(int pin) {
        this.pin = pin;
    }

    public boolean changePin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            return true;
        } else {
            return false;
        }
    }

    public int getPin() {
        return pin;
    }

    public static void main(String[] args) {
        SecureAccount acc = new SecureAccount(1234);

        System.out.println(acc.changePin(1234, 5678));
        System.out.println(acc.getPin());

        System.out.println(acc.changePin(1111, 9999));
        System.out.println(acc.getPin());
    }
}

