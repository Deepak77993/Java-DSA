/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack <Integer> s1 = new Stack<>();
        Stack <Integer> s2 = new Stack<>();
        ListNode a = l1;
        ListNode b = l2;

       while(a != null){
        s1.push(a.val);
        a=a.next;
       }
       while(b != null){
        s2.push(b.val);
        b=b.next;
       }

        int carry =0;
        ListNode head =null;

        while(!s1.isEmpty() || !s2.isEmpty()){
            int sum = carry;

            if(!s1.isEmpty()){
                sum=sum+s1.pop();
            }
            if(!s2.isEmpty()){
                sum+=s2.pop();
            }

            ListNode newNode = new ListNode(sum % 10);
            carry = sum / 10;

            newNode.next = head;
            head=newNode;
        }
        if(carry > 0){
            ListNode newNode  = new ListNode(carry);
            newNode.next=head;
            head=newNode;
        }
            return head;
    }
}