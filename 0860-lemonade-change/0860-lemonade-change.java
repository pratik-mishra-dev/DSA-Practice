class Solution {
    public boolean lemonadeChange(int[] bills) {
        // HashMap<Integer,Integer> map=new HashMap<>();
        // map.put(5,0);
        // map.put(10,0);
        int five_freq=0;
        int ten_freq=0;
        
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5) five_freq++;
            else if(bills[i]==10){
                if(five_freq>0){
                    five_freq--;   
                    ten_freq++;          
                }
                else return false;
            }
            else{
                if(ten_freq>0 && five_freq>0){
                   five_freq--;
                   ten_freq--;
                }
                else if(five_freq>2){
                    five_freq-=3;
                }
                else return false;
            }
        }
        return true;
    }
}