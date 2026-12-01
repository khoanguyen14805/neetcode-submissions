class Solution {
    public int maxProfit(int[] prices) {
        Stack<Integer> buyDay = new Stack<>();
        int profit = 0;
        for(int i = 0; i < prices.length; i++){
            if(buyDay.isEmpty())
                buyDay.push(i);
            else{
                if(prices[buyDay.peek()] >= prices[i])
                    buyDay.push(i);
                else
                    profit = Math.max(prices[i] -prices[buyDay.peek()], profit);
            }
        }
        return profit;
    }
}
