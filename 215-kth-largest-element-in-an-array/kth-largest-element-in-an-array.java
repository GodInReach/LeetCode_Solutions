class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> max = new PriorityQueue<>(new Comparator<Integer>(){
            public int compare(Integer a, Integer b){
                return Integer.compare(b,a);
            }
        });
        for(int i : nums){
            max.offer(i);
        }
        for(int i = 1; i<k; i++){
            max.poll();
        }
        return max.peek();
    }
}