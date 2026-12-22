class Solution {
    public int minDeletion(String s, int k) {
        int  freq[]=new int[26];

        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        int cnt=0;
        for(int i=0;i<26-k;i++){
            cnt+=freq[i];
        }
        return cnt;
    }
}