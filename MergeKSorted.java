import java.util.PriorityQueue;

class MergeKSorted{
public class ListNode{
        int val;
        ListNode next;

        ListNode(int val){
            this.val = val;
        }

        ListNode(int val,ListNode next){
            this.val = val;
            this.next = next;
        }
}

class Solution{

public ListNode mergeKLists(ListNode lists[]){

    PriorityQueue<ListNode> pq =  new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));

    for(ListNode head : lists){
        if(head!=null){
            pq.add(head);
        }
    }
    ListNode dummy =  new ListNode(-1);
    ListNode curr = dummy;

    while(!pq.isEmpty()){
        ListNode min =  pq.poll();
        curr.next = min;
        curr = curr.next;
        if(curr.next!=null){
            pq.add(curr.next);
        }
    }
    return dummy.next;
}
}
}
