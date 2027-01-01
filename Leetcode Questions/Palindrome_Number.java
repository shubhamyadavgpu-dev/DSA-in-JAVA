Given an integer x, return true if x is a palindrome, and false otherwise.
Example 1:
Input: x = 121
Output: true

  
class Solution {
    public boolean isPalindrome(int x) {
     int k  = x ;
     int h =0;
     while(x>0){
        int  m = x%10;
        h = h * 10 + m ;
        x/=10;
     }  
     if(h== k){
        return true;
     } 
     else{
        return false;
     }
    }
}
