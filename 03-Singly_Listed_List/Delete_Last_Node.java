public class Delete_Last_Node {
    private ListNode head;

    private static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void insertFirst(int value) {
        ListNode newNode = new ListNode(value);
        newNode.next = head;
        head = newNode;
    }

    public void display() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + "-->");
            current = current.next;
        }
        System.out.print("null");
    }

    public void insert(int position, int value) {
        ListNode node = new ListNode(value);
        if (position == 1) {
            node.next = head;
            head = node;
        } else {
            ListNode previous = head;
            int count = 1;
            while (count < position - 1) {
                previous = previous.next;
                count++;
            }
            ListNode current = previous.next;
            previous.next = node;
            node.next = current;
        }
    }

    public void length() {
        int count = 0;
        ListNode current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        System.out.println(" ");
        System.out.print("Total counts:" + count);
    }

    public ListNode deleteLast() {
    if (head == null || head.next==null) {
        return head;
    }
    ListNode current=head;
    ListNode previous=null;
    while(current.next!=null)
    {
        previous=current;
        current=current.next;
    }
    previous.next=null;
    return current;
}


    public static void main(String[] args) {
        //Insert_node_at_pos sll = new Insert_node_at_pos();
        Delete_Last_Node sll = new Delete_Last_Node();  // Create the object
        sll.insert(1, 3); // 3-->null
        sll.insert(2,5); //3-->5-->null
        sll.insert(1,2); //2-->3-->5-->null
        sll.insert(2,4); //2-->4-->3-->5-->null

        sll.display();
        System.out.println(sll.deleteLast().data);
        sll.display();
    }
}
