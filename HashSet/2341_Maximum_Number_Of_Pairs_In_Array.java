/*
2341. Maximum Number of Pairs in Array

You are given a 0-indexed integer array nums. In one operation, you may do the following:
Choose two integers in nums that are equal.
Remove both integers from nums, forming a pair.
The operation is done on nums as many times as possible.
Return a 0-indexed integer array answer of size 2 where answer[0] is the number of pairs that are formed and answer[1] is the number of leftover integers in nums after doing the operation as many times as possible.

Example 1: Input: nums = [1,3,2,1,3,2,2] Output: [3,1]
Explanation:
Form a pair with nums[0] and nums[3] and remove them from nums. Now, nums = [3,2,3,2,2].
Form a pair with nums[0] and nums[2] and remove them from nums. Now, nums = [2,2,2].
Form a pair with nums[0] and nums[1] and remove them from nums. Now, nums = [2].
No more pairs can be formed. A total of 3 pairs have been formed, and there is 1 number leftover in nums.

Difficulty : Easy
*/

class Solution {
    public int[] numberOfPairs(int[] nums) {
        
        // HashSet<Integer> set = new HashSet<>();
        // int count = 0;

        // // Traditional for loop
        // // for (int i = 0; i < nums.length; i++) {
        // //     int num = nums[i];

        // for (int num : nums) {

        //     if (set.contains(num)) {

        //         count++;
        //         set.remove(num);
        //     }
        //     else {
        //         set.add(num);
        //     }
        // }

        // return new int[]{count, set.size()};

        boolean[] seen = new boolean[101];
        int count = 0;

        // Traditional for loop
        // for (int i = 0; i < nums.length; i++) {
        //     int num = nums[i];

        for (int num : nums) {

            if (seen[num]) {
                count++;
                seen[num] = false;
            }
            else {
                seen[num] = true;
            }
        }

        return new int[]{count, nums.length - 2 * count};
    
    }
}