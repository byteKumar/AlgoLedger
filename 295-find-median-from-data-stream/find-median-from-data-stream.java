// class Solution {
//     public List<List<Integer>> combinationSum(int[] nums, int target) {
//         private final PriorityQueue<Integer> lower;
//         private final PriorityQueue<Integer> upper;

//         public MedianFinder() {
//             lower = new PriorityQueue<>(Collections.reverseOrder());
//             upper = new PriorityQueue<>();
//         }

//         public void addNum(int num) {
//             lower.offer(num);
//             upper.offer(lower.poll());

//             if(upper.size() > lower.size()){
//                 lower.offer(upper.poll());
//             }
//         }

//         public double findMedian() {
//             if(lower.size() > upper.size()){
//                 return lower.peek();
//             }
//             return ((long) lower.peek() + upper.peek()) / 2.0;

//         }
//     }
// }


class MedianFinder {
    private final PriorityQueue<Integer> lower;
    private final PriorityQueue<Integer> upper;

    public MedianFinder() {
        lower = new PriorityQueue<>(Collections.reverseOrder()); // Max-heap
        upper = new PriorityQueue<>();                           // Min-heap
    }

    public void addNum(int num) {
        lower.offer(num);
        upper.offer(lower.poll());

        if (upper.size() > lower.size()) {
            lower.offer(upper.poll());
        }
    }

    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.peek();
        }

        return ((long) lower.peek() + upper.peek()) / 2.0;
    }
}
