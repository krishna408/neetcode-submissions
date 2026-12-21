class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map=new HashMap<>();
        
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>((a, b)-> {
                return Integer.compare(a[1], b[1]);  
        });

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            pq.offer(new int[]{entry.getKey(), entry.getValue()});
            if(pq.size()>k){
                pq.poll();
            }
        }

        return pq.stream().mapToInt(a-> a[0]).sorted().toArray();
    }
}
