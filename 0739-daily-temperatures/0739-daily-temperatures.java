class Solution {
    public int[] dailyTemperatures(int[] t){
      Deque<Integer> q = new ArrayDeque();
      int []ans = new int[t.length];
      for(int i = t.length-1;i>=0 ;i--){
        while(!q.isEmpty() && t[q.peek()] <=t[i]){
            q.pop();
        }
        if(q.isEmpty()){
            ans[i] =0;
        }
        if(!q.isEmpty()){
            ans[i] =q.peek()-i;
        }
        q.push(i);
      }
     return ans;   
    }
}