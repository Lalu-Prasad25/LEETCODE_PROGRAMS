
import java.util.*;

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ArrayList<Integer> arr = new ArrayList<>();

        // Insert values from first linked list
        while (list1 != null) {
            arr.add(list1.val);
            list1 = list1.next;
        }

        // Insert values from second linked list
        while (list2 != null) {
            arr.add(list2.val);
            list2 = list2.next;
        }

        // Sort the ArrayList
        Collections.sort(arr);

        // Create a new linked list
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        // Insert sorted values into new linked list
        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }

        return dummy.next;
    }
}
