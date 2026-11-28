class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length; 
        int[] dis =new int[n]; //new prices arr
        Stack<Integer> st=new Stack(); //new Stack
        st.push(prices[n-1]);   //push last ele of prices
        dis[n-1]=prices[n-1];   //put last ele in discount arr
        for(int i=n-2;i>=0;i--){ // loop started from end
           while(!st.empty()&&st.peek()>prices[i]) st.pop(); // until u find smaller ele in stack
           if(!st.empty()&&st.peek()<=prices[i]){ // if st.peek is smaller then subtract
            dis[i]=prices[i]-st.peek();  //subtraction
           }else{  
            dis[i]=prices[i];  //otherwise put same price
           }
            st.push(prices[i]); // then push that new ele
        } return dis;
    }
}