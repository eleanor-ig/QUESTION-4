public class BabyMealScheduler {
    public static void main(String[] args) {
       
        double cupSize = 0.5; 
        double totalPorridge = 2.0; 
        double totalMilk = 2.0; 

        int porridgeInterval = 45; 
        int milkInterval = 30;     

       
        int porridgeServings = (int)(totalPorridge / cupSize);
        int milkServings = (int)(totalMilk / cupSize);

        
        int porridgeTime = (porridgeServings - 1) * porridgeInterval;
        int milkTime = (milkServings - 1) * milkInterval;
        int totalTime = porridgeTime + milkTime;

        
        System.out.println("Total time to finish all meals: " + totalTime + " minutes");
    }
}
