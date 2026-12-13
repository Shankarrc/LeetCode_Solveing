class Solution {
    public  char shift(char  c ,int  x){
        return (char)(c+x);
    }
    public String replaceDigits(String s) {
        StringBuilder  str=new  StringBuilder(s);

        for(int i=1;i<s.length();i+=2){

            str.setCharAt(i,shift(s.charAt(i-1),s.charAt(i)-'0'));

        }
        return str.toString();
    }
}