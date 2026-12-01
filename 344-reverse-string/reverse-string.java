class Solution {
    public void reverseString(char[] s) {
       int start=0;
       int end=s.length-1;
       while(start<end){
        char str=s[start];
        s[start]=s[end];
        s[end]=str;
        start++;
        end--;
       }
    }
}