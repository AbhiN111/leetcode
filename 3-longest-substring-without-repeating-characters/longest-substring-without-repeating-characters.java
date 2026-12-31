class Solution {
    public int lengthOfLongestSubstring(String s) {
    //     int maxLen=0;
    //     int n=s.length();

    //     for(int i=0;i<n;i++){
    //         HashSet<Character> hs= new HashSet<>();
    //         for(int j=i;j<n;j++){
    //             if(hs.contains(s.charAt(j))){
    //                 break;
    //             }
    //             hs.add(s.charAt(j));

    //             int len=j-i+1;

    //             maxLen=Math.max(len,maxLen);
    //         }
    //     }
    //     return maxLen;
    // }

        int hash[]=new int[256];
        Arrays.fill(hash, -1);
        int n=s.length();
        int l=0;
        int r=0;
        int maxLen=0;

        while(r<n){
            if(hash[s.charAt(r)]!=-1){
                if(hash[s.charAt(r)]>=l){
                    l=hash[s.charAt(r)]+1;  
                }
            }
            int len=r-l+1;
            maxLen=Math.max(len,maxLen);

            hash[s.charAt(r)] = r;
            r++;
        }
        return maxLen;
    }
}