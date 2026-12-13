class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();
        char[] str = s.toCharArray();
        for(int i=1; i<str.length; i+=2){
            res.append(str[i-1]);
            int ans = ((int)str[i-1]) - 'a' + ((int)str[i]) - '0';
            ans = (ans % 26) +'a';
            char cur =(char)ans;
            res.append(cur);
        }
        if(str.length %2 != 0){
            res.append(str[str.length -1]);
        }
        return res.toString();
    }
}