class Solution {
    public boolean isPrefixString(String s, String[] words) {
        for(int i=0; i<words.length; i++){
            StringBuilder res = new StringBuilder();
            for(int j=0; j<=i; j++){
                res .append(words[j]);
            }
            if(s.equals(res.toString())){
                return true;
            }
        }
        return false;
    }
}