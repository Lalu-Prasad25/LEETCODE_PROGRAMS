class Solution {
    public int minOperations(String[] logs) {
        // Stack<String> stack =  new Stack();
        // for(String s:logs){
        //     if(!stack.isEmpty() && s.equals("../")){
        //         stack.pop();
        //     }else if(s.equals("./")){
        //         continue;
        //     }else {
        //         if(s.equals("../") || s.equals("./")){
        //             continue;
        //         }
        //         stack.push(s);
        //     }
        // }
        // return stack.size();
        int count =0 ;
          for(String s:logs){
            if(count !=0 && s.equals("../")){
                count--;
            }else if(s.equals("./")){
                continue;
            }else {
                if(s.equals("../") || s.equals("./")){
                    continue;
                }
                count++;
            }
        }
        return count;
    }
}