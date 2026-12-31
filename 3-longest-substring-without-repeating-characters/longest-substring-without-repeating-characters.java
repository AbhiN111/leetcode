class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len=0;
        int n=s.length();

        for(int i=0;i<n;i++){
            String sub= "";
            for(int j=i;j<n;j++){
                if(sub.contains(String.valueOf(s.charAt(j)))){
                    break;
                }
                sub=sub+s.charAt(j);

                len=Math.max(len,sub.length());
            }
        }
        return len;
    }
}