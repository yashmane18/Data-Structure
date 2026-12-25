public class BestTimeBuySellStock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

int minPrice = Integer.MAX_VALUE;
int profit = 0;

for (int price : prices) {
    minPrice = Math.min(minPrice, price);
    profit = Math.max(profit, price - minPrice);
}

System.out.println(profit);
    
    }
}
