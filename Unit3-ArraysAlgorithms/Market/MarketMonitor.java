public class MarketMonitor {
    double currentPrice;
    double tickChange;
    double highestPrice;
    double lowestPrice;
    int totalTicks;
    double priceSum;

    public MarketMonitor() {
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        totalTicks = 0;
        priceSum = 0;
    }

    public void processTick(String price){
        
    }

    public double getAveragePrice(){
        return priceSum/totalTicks;
    }

    public String toString() {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}