class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        char[] str = s.toCharArray();
        for(char ch : str){
            freq[ch - 'a']++;
        }
        List<Integer> ls = new ArrayList<>();
        for(int num : freq){
            if(num > 0){
                ls.add(num);
            }
        }
        Collections.sort(ls);
        int rem = Math.max(0, ls.size() - k);
        int ans = 0;
        for(int i=0; i<rem; i++){
            ans += ls.get(i);
        }       
        return ans;
    }
}