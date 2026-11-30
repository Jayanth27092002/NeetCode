class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit=0;

        if(prices.length==1){
            return 0;
        }

        int buyDay=0;

        int sellDay=1;

        while(sellDay<prices.length && buyDay<prices.length){

            int profit=prices[sellDay]-prices[buyDay];
            if(profit>0){
                maxProfit=Math.max(maxProfit,profit);
                sellDay++;

            }
            else{
                buyDay=sellDay;
                sellDay++;
            }
        }

        return maxProfit;



        
        
    }
}
