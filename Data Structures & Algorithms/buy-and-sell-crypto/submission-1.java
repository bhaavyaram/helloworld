class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int maxprofit = 0;
        int buy = 0;
        int sell = buy + 1;
        while (buy < prices.length) {
           while(sell<prices.length)
           {
                if(prices[sell]>prices[buy])
                {
                    profit = prices[sell]-prices[buy];
                    maxprofit=Math.max(profit,maxprofit);
                }
                sell++;
           }
           buy++;
           sell = buy+1;
        }
        return maxprofit;
    }
}