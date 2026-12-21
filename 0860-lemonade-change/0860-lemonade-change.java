class Solution {
    public boolean lemonadeChange(int[] bills) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(5,0);
        map.put(10,0);
        int n=bills.length;
        for(int i=0;i<n;i++){
            if(bills[i]==5) map.put(5,map.get(5)+1);
            else if(bills[i]==10){
                if(map.get(5)>0){
                    map.put(5,map.get(5)-1);
                    map.put(10,map.get(10)+1);
                }
                else return false;
            }
            else{
                if(map.get(10)>0 && map.get(5)>0){
                    map.put(5,map.get(5)-1);
                    map.put(10,map.get(10)-1);
                }
                else if(map.get(5)>2){
                    map.put(5,map.get(5)-3);
                }
                else return false;
            }
        }
        return true;
    }
}