package Hashing;

import java.util.HashMap;

class maxSubarraySum {
    public int maxSubarraySum(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int required = sum - k;

            if (map.containsKey(required)) {
                int length = i - map.get(required);
                maxLength = Math.max(maxLength, length);
            }

            map.putIfAbsent(sum, i);
        }

        return maxLength;
    }
}