class Solution {
    public int numOfSubarrays(int[] arr) {

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int mod = 1000000007;
        int sum = 0;
        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum % 2 == 0) {
                cnt = (cnt + map.getOrDefault(1, 0)) % mod;
            } else {
                cnt = (cnt + map.getOrDefault(0, 0)) % mod;
            }

            map.put(sum % 2,
                (map.getOrDefault(sum % 2, 0) + 1) % mod);
        }

        return cnt;
    }
}