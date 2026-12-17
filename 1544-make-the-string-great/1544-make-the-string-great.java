class Solution {
    public String makeGood(String s) {
        // if(s.length()==1){
        //     return s;
        // }
        // Stack<Character> stack = new Stack();
        // for(char c : s.toCharArray()){
        //     if(!stack.isEmpty() && Math.abs(stack.peek()-c) ==32){
        //         stack.pop();
        //     }else {
        //         stack.push(c);
        //     }
        // }
        // StringBuilder str =  new StringBuilder();
        // for(char c : stack){
        //     str.append(c);
        // }
      
        // return str.toString();
         StringBuilder stack = new StringBuilder();
        for (char ch : s.toCharArray()) 
        {
            int n = stack.length();
            if (n > 0 && Math.abs(stack.charAt(n - 1) - ch) == 32) 
            {
                stack.deleteCharAt(n - 1);
            } else {
                stack.append(ch);
            }
        }
        return stack.toString();
    }
}