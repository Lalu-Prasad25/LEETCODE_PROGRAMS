class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> rad = new ArrayDeque();
        Deque<Integer> dir = new ArrayDeque();
        int n = senate.length();
        for(int i = 0 ; i< n;i++){
            char c = senate.charAt(i);
            if(c == 'R'){
                rad.offer(i);
            }else{
                dir.offer(i);
            }
        }

        while(!rad.isEmpty() && !dir.isEmpty()){
            int r = rad.poll();
            int d = dir.poll();
            if(r < d){
                rad.offer(r+n);
            }else{
                dir.offer(d+n);
            }
        }

         return (rad.isEmpty())? "Dire":"Radiant";

    }
}