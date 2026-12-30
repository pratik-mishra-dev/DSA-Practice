class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> set1=new HashSet<>();
        HashSet<String> set2=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            String s=arr[i];
            if(set1.contains(s)){
                set1.remove(s);
                set2.add(arr[i]);
            }
            else if(set2.contains(s)) continue;
            else set1.add(s);
        }
        if(set1.size()<k) return "";
        
        int count=0;
        for(int i=0;i<arr.length;i++){
            String s=arr[i];
            if(set1.contains(s)){
                count++;
                if(count==k) return s;
            }
        }
        return "pratik";
    }
}