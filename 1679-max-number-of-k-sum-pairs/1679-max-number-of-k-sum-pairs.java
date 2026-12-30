class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int op = 0;

        for (int num : nums) {
            int comp = k - num;
            int count = freq.getOrDefault(comp, 0);

            if (count>0) {
                op++;
                if (count== 1) {
                    freq.remove(comp);
                } else {
                    freq.put(comp,count-1);
                }
            } else {
                freq.put(num,freq.getOrDefault(num,0)+1);
            }
        }
        return op;
    }
}