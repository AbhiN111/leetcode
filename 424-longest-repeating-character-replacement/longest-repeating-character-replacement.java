class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int left=0;
        int right=0;
        int maxLen=0;
        int maxF=0;
        int hash[]=new int[26];

        while(right<n){
            hash[s.charAt(right)-'A']++;
            maxF=Math.max(maxF,hash[s.charAt(right)-'A']);
            if((right-left+1)-maxF>k){
                hash[s.charAt(left)-'A']--;
                left++;
                maxF=0;
                for(int i =0;i<26;i++){
                    maxF=Math.max(maxF, hash[i]);
                }

            }
            int len = right - left + 1;
            maxLen=Math.max(maxLen,len);

            right++;
        }
        return maxLen;
    }
}