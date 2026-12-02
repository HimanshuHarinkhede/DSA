class Solution {
    public boolean isPalindrome(int x) {
        int l = x;
       int n =0;
        while(x>0){
            n = (n*10) + (x % 10);
            x = x/10;
        }

        if(n == l){
            return true;
        } else { return false;}
    }
}