/*

*/
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<int[]> sortedPos=new ArrayList<>();
        int n=position.length;

        for(int i=0;i<n;i++){
            sortedPos.add(new int[]{position[i], speed[i]});
        }

        sortedPos.sort((a,b)-> Integer.compare(b[0], a[0]));

        Deque<Double> minCount=new ArrayDeque<>();
        Double maxSoFar=0.0;

        for(int i=0;i<n;i++){
            Double time=((double)(target-sortedPos.get(i)[0]))/sortedPos.get(i)[1];
            if(!minCount.isEmpty() && minCount.peek()>=time){
                minCount.pop();
                maxSoFar=Math.max(maxSoFar, time);
                //minCount.push(time);
                //i++;
            }else{
                maxSoFar=time;
            }
            minCount.push(maxSoFar);        
        }

        return minCount.size();
    }
}
