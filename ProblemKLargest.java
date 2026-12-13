import java.util.PriorityQueue;

class ProblemKLargest {
    public int findKthLargest(int[] nums, int k) {
       PriorityQueue<Integer> heap = new PriorityQueue<>();
       for(int n :nums){
        heap.add(n);
        if(heap.size()>k){
            heap.poll();
        }
       }
     return heap.peek();
    }
    public static void main(String ap[]){
        ProblemKLargest s = new ProblemKLargest();
        int nums[] = new int[]{4,5,22,9,8};
        
         System.out.println( s.findKthLargest(nums, 3));

    }
}