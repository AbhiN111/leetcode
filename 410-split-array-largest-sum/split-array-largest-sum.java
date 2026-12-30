class Solution {

    public static int arraySum(int arr[], int n) {
        int total = 0;

        for (int i = 0; i < n; i++) {
            total += arr[i];
        }

        return total;
    }

    // Continue
    public static boolean allocationIsPossible(int arr[], int n, int k, int pages) {
        int students = 1;
        int pagesStudent = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] > pages) {
                return false;
            }

            if (pagesStudent + arr[i] <= pages) {
                pagesStudent += arr[i];
            } else {
                students++;
                pagesStudent = arr[i];
            }
        }

        return students <= k;
    }

    public int splitArray(int[] arr, int k) {

        int n = arr.length;

        if (k > n) {
            return -1;
        }

        int low = arr[0];
        int high = arraySum(arr, n);
        int res = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (allocationIsPossible(arr, n, k, mid) == true) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return res;
    }
}