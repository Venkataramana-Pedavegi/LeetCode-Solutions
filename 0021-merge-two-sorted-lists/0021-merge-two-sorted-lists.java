class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode DummyNode = new ListNode(-100);
        ListNode anotherDummyNode = DummyNode;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                DummyNode.next = list1;
                list1 = list1.next;
            } else {
                DummyNode.next = list2;
                list2 = list2.next;
            }
            DummyNode = DummyNode.next;
        }

        DummyNode.next = (list1 != null) ? list1 : list2;

        return anotherDummyNode.next;
    }
}