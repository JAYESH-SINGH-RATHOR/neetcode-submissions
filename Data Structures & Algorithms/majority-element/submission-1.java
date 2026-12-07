// class Solution {
//     public int majorityElement(int[] nums) {
//         int n = nums.length;
//         int mid = n / 2;
//         int freq[] = new int[n];
//         for(int e : nums){
//             freq[e]++;
//             if(freq[e] > mid){
//                 return e;
//             }
//         }
//         return -1;
//     }
// }


class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int mid = n / 2;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int e : nums) {
            if(!map.containsKey(e)) {
                map.put(e, 1);
            } else {
                int freq = map.get(e);
                map.put(e, freq + 1);
            }

            if(map.get(e) > mid) {
                return e;
            }
        }
        return -1;
    }
}
