
import java.util.*;

class Solution {
    public boolean checkIfExist(int[] arr) {

        HashSet<Integer> set = new HashSet<>();
        int zeroCount = 0;

        // Step 1: Store elements
        for(int i = 0; i < arr.length; i++) {
            set.add(arr[i]);

            if(arr[i] == 0) {
                zeroCount++;
            }
        }

        // Step 2: Handle zero
        if(zeroCount >= 2) {
            return true;
        }

        // Step 3: Check double and half
        for(int i : arr) {

            if(i != 0 && set.contains(2 * i)) {
                return true;
            }

            if(i % 2 == 0 && i != 0 && set.contains(i / 2)) {
                return true;
            }
        }

        return false;
    }
}
