class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> hm= new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i], hm.getOrDefault(arr[i], 0) + 1);
        }
        Queue<String> q = new LinkedList<>();
        for(Map.Entry<String, Integer> entry : hm.entrySet()){
            if(entry.getValue()==1){
                q.offer(entry.getKey());

            }
        }
        String ch="";
        for(int i=0;i<k;i++){
            ch=q.poll();
            if(ch==null)return "";
        }
        return ch;
        
    }
}
