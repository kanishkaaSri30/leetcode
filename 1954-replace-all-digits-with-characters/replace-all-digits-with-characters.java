class Solution {
    public String replaceDigits(String s) {
        StringBuilder res=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                res.append(s.charAt(i));
            }
            else{
                int t=((s.charAt(i-1)-'a')+(s.charAt(i)-'0'))%26;
                char ch=(char)('a'+t);
                res.append(ch);
            }
        }
        return res.toString();
    }
}