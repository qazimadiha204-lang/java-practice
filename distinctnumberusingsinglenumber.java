public static int checkdistinctnumberusingsinglenumber(int nums[]){
    HashSet<Integer> set = new HashSet<>();
    for(int i = 0; i < nums.length; i++){
        if(set.contains(nums[i])){
         set.remove(nums[i]);   // pehle se hai, matlab duplicate
        }else{
        set.add(nums[i]); // nahi hai, toh daal do
    }
}
for (int x:set){
    return x;
}
return -1;
}
    public static void main(String[] args) {
        int nums[]={2,2,1};
         int result=checkdistinctvalue(nums);       
         System.out.println(result);
    }
