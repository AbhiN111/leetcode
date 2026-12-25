class Solution {
    public int[] twoSum(int[] arr, int target) {
        // HashMap<Integer,Integer> mpp = new HashMap<>();

        // int n =nums.length;
        // for(int i =0; i<n; i++){
        //     int a = nums[i];
        //     int more = target-a;
        //     if(mpp.containsKey(more)){
        //         return new int[]{mpp.get(more), i};
        //     }
        //     mpp.put(a,i);
        // }
        // return new int[]{-1, -1};
        int n=arr.length;
        int total=0;
        

        for(int i =0;i<n;i++){
            for(int j=i+1;j<n;j++){
                total=arr[i]+arr[j];
                if(total==target){
                    return new int[]{i, j};
                }   
            }
        }
        return new int[]{-1,-1};
    }
}

