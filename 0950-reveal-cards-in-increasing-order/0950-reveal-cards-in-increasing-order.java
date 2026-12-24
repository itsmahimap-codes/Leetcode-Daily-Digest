class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<deck.length;i++){
q.offer(i);
        }
        int res[] = new int[deck.length];
        for(int d:deck){
            int x = q.poll();
            res[x]=d;
            if(!q.isEmpty()) 
            q.offer(q.poll());
        }
        return res;
    }
}