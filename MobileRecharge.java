
class MobileRecharge {
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;
    private double rechargeBalance;

    // Parameterized constructor
    MobileRecharge(String mobileNumber, String operator) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.rechargeAmount = 0;
        this.validity = 0;
        this.rechargeBalance = 0;
    }

    // Validate mobile number
    boolean validateMobileNumber() {
        return mobileNumber.matches("[6-9][0-9]{9}");
    }

    // Perform recharge
    void recharge(double amount, int days) {
        if (!validateMobileNumber()) {
            System.out.println("Invalid mobile number");
        } else if (amount <= 0 || days <= 0) {
            System.out.println("Invalid recharge amount or validity");
        } else {
            rechargeAmount = amount;
            validity = days;
            rechargeBalance = rechargeBalance + amount;

            System.out.println("Recharge successful!");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Operator: " + operator);
            System.out.println("Recharge Amount: Rs. " + rechargeAmount);
            System.out.println("Validity: " + validity + " days");
            System.out.println("Current Recharge Balance: Rs. " + rechargeBalance);
            System.out.println("----------------------------");
        }
    }

    // Display recharge balance without allowing direct modification
    void displayBalance() {
        System.out.println("Recharge Balance: Rs. " + rechargeBalance);
    }

    public static void main(String[] args) {
        MobileRecharge m1 = new MobileRecharge("9876543210", "Jio");
        MobileRecharge m2 = new MobileRecharge("1234567890", "Airtel");

        m1.recharge(299, 28);
        m1.recharge(199, 24);

        m2.recharge(199, 28);

        m1.displayBalance();
        m2.displayBalance();
    }
}
