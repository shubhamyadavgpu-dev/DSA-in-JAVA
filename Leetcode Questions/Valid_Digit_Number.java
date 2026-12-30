You are given an integer n and a digit x.
A number is considered valid if:
It contains at least one occurrence of digit x, and
It does not start with digit x.
Return true if n is valid, otherwise return false.
Example 1:
Input: n = 101, x = 0
Output: true


  
class Solution {
    public boolean validDigit(int n, int x) {
        int k = n ;
       while(n>=10){
        n = n /10;
      }
       if(n == x){
        return false ;
       }
       while(k>0){
        int digit = k%10;
        if(digit == x){
            return true;
        }
        k = k / 10;
       }
       return false;
    }
}
