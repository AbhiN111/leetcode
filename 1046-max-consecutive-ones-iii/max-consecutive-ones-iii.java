class Solution {
    public int longestOnes(int[] arr, int k) {
        // int l=0;
        // int r=0;
        // int maxLen=0;
        // int n=arr.length;
        // int zeros=0;

        // while(r<n){
        //     if(arr[r]==0){
        //         zeros++;
        //     }
        //     while(zeros>k){
        //         if(arr[l]==0){
        //             zeros--;
        //         }
        //         l++;
        //     }
        //     if(zeros<=k){
        //         int len=r-l+1;
        //         maxLen=Math.max(len,maxLen); 
        //     }
        //     r++;
        // }
        // return maxLen;

        int l=0;
        int r=0;
        int maxLen=0;
        int n=arr.length;
        int zeros=0;

        while(r<n){
            if(arr[r]==0){
                zeros++;
            }
            if(zeros>k){
                if(arr[l]==0){
                    zeros--;
                }
                l++;
            }
            if(zeros<=k){
                int len=r-l+1;
                maxLen=Math.max(len,maxLen);
            }
            r++;
        }
        return maxLen;
    }
}