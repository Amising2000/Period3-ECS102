public class MarketRunner {
    public static void main(String[] args) {
        PriceFeed feed = new PriceFeed("NVDA");
        MarketMonitor market = new MarketMonitor();
        try {
            int count = 0;
            while (count != 50) {
                double price = feed.fetchPrice();
                market.processTick(price);
                System.out.println(market);
                Thread.sleep(5000);
                count++;

            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}