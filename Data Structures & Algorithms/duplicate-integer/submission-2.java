class Solution {
    public boolean hasDuplicate(int[] nums) {
		HashSet<Integer> numsSet = new HashSet<>();
		
		for(int num: nums){
			numsSet.add(num);
		}
		
		if(numsSet.size() == nums.length){
			return false; 
		} else {
			return true;
		}
    }
}