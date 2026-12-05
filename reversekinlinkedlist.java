class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode prevlast=null;
        while(temp!=null)
        {
            ListNode kthnode=getkthnode(temp,k);
            if(kthnode==null)
            {
                    if(prevlast!=null)
                    {
                        prevlast.next=temp;
                    }
                    break;}
                ListNode next=kthnode.next;
                kthnode.next=null;
                reverse(temp);
                if(temp==head)
                {
                    head=kthnode;
                }
                else
                {
                    prevlast.next=kthnode;
                }
                prevlast=temp;
                temp=next;
            }return(head);}
        public ListNode reverse(ListNode head)
        {
            ListNode temp=head;
            ListNode prev=null;
            while(temp!=null)
            {
            ListNode next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
            }
            return(prev);}
public ListNode getkthnode(ListNode temp,int k)
{
    k=k-1;
    while(temp!=null && k>0)
    {
        k--;
        temp=temp.next;
    }
    return temp;
}} 
// Given the head of a singly linked list containing integers, reverse the nodes of the list in groups of k and return the head of the modified list. If the number of nodes is not a multiple of k, then the remaining nodes at the end should be kept as is and not reversed.

// Do not change the values of the nodes, only change the links between nodes.

// Example 1:
// Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 2

// Output: head -> 2 -> 1 -> 4 -> 3 -> 5

// Explanation: The groups 1 -> 2 and 3 -> 4 were reversed as 2 -> 1 and 4 -> 3.

// Example 2:
// Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 3

// Output: head -> 3 -> 2 -> 1 -> 4 -> 5

// Explanation: The groups 1 -> 2 -> 3 were reversed as 3 -> 2 -> 1.

// Note that 4 -> 5 was not reversed.

