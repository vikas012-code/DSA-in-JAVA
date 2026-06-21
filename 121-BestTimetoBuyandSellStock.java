class Solution {
  public int maxProfit(int[] prices) {
      int profit = 0;
      int less = 0;
      int great = 1;

      for(int i=1; i<prices.length; i++){
          if(prices[less]>prices[i]){
              less = i;
              if(i < prices.length-1) great = i+1;
              else great = i;
          }else{
              great = i;
          }

          if(prices[great] - prices[less] > profit){
              profit = prices[great] - prices[less];
          }
      }

      return profit;
  }
}