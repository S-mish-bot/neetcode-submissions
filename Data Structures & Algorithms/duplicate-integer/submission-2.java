class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> duplicate = new HashSet<>();
        for (int i : nums) {
            if (duplicate.add(i))
                continue;
            else return true;
        }
        return false;
        
    }
}