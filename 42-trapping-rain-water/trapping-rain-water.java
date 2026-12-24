class Solution {
    public int trap(int[] arr) {
        int n= arr.length;
        int total = 0;

        int prefixMax[]=new int[n];
        int suffixMax[]=new int[n];

        prefixMax[0]=arr[0];
        for(int i =1;i<n;i++){
            prefixMax[i] = Math.max(prefixMax[i - 1], arr[i]);
        }

        suffixMax[n-1]=arr[n-1];
        for(int i=n-2;i>0;i--){
            suffixMax[i]=Math.max(suffixMax[i+1], arr[i]);
        }

        for(int i =0;i<n;i++){
            int leftMax=prefixMax[i];
            int rightMax=suffixMax[i];

            if(arr[i]<leftMax && arr[i]<rightMax){
                total += Math.min(leftMax, rightMax)-arr[i];
            }
        }
        return total;
    }
}