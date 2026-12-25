class Solution {
    public boolean hasDuplicate(int[] nums) {
		int check = 0;
		
		outer:
        for(int i=0; i<nums.length; i++){            
            for(int j=0; j<nums.length; j++){
                if(i!=j && nums[i] == nums[j]){
                    check = 1;
					break outer;
                }
            } 
        }
        
		if(check == 1) {return true;}
		else {return false;}
    }
}