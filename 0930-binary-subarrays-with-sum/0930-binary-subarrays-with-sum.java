class Solution {

    public int numSubarraysWithSum(int[] arr, int goal) {

        return atMost(arr, goal) - atMost(arr, goal - 1);
    }

    public int atMost(int[] arr, int target) {

        if(target < 0) {
            return 0;
        }

        int n = arr.length;
        int i = 0;
        int j = 0;
        int count = 0;
        int sum = 0;

        while(j < n) {

            if(arr[j] == 1) {
                sum += arr[j];
            }
            j++;

            while(sum > target) {
                sum -= arr[i];
                i++;
            }

            count += (j - i);
        }

        return count;
    }
}