public class BillingApp {
    public static void main(String[] args) {
       
        double airtimeLoaded = 10000.0;
        double serviceChargeRate = 0.10;
        int callDurationSeconds = 5 * 60; 
        int callRatePerSecond = 200;

       
        double serviceCharge = airtimeLoaded * serviceChargeRate;

        
        double balanceAfterCharge = airtimeLoaded - serviceCharge;

       
        double callCost = callDurationSeconds * callRatePerSecond;

        
        double finalBalance = balanceAfterCharge - callCost;

      
        System.out.println("Initial Airtime: UGX " + airtimeLoaded);
        System.out.println("Service Charge (10%): UGX " + serviceCharge);
        System.out.println("Call Duration: " + callDurationSeconds + " seconds");
        System.out.println("Call Cost: UGX " + callCost);
        System.out.println("Final Balance: UGX " + finalBalance);
    }
}
