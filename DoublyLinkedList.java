class Node{
    int data;
    Node next;
    Node prev;

    Node(int data1,Node next1,Node prev1){
        this.data=data1;
        this.next=next1;
        this.prev=prev1;
    }

    Node(int data1){
        this.data=data1;
        this.next=null;
        this.prev=null;
    }
};
public class DoublyLinkedList {

    private static Node convertAllToDLL(int [] arr){
    Node head=new Node(arr[0]);
    Node pre =head;
    for(int i=1;i<arr.length;i++){
        Node newnode=new Node(arr[i],null,pre);
        pre.next=newnode;
        pre=newnode;
    }
    return head;
    }

    private static void print(Node head){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+" ");
        temp=temp.next;
    }
    }

    private static Node remove_head(Node head){
        if(head==null || head.next==null){
            return null;
        }
        Node pre=head;
        head=head.next;
        pre.next=null;
        head.prev=null;
        return head;
    }

    private static Node remove_tail(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node temp=head;
        Node ptr=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        ptr=temp.prev;
        temp.prev=null;
        ptr.next=null;
        return head;
    }
    private static Node remove_position(Node head,int k){
        if(head==null){
            return null;
        }
        Node ptr=head;
        Node temp=head;
        if(k==1){
            head=head.next;
            ptr.next=null;
            head.prev=null;
            return head;
        }

        int count=0;
        while(temp!=null){
            count++;
            if(temp.next==null){
                ptr=temp.prev;
                temp.prev=null;
                ptr.next=null;
                break;
            }
            if(count==k){
                ptr=temp.prev;
                ptr.next=temp.next;
                temp.next.prev=ptr;
                break;
            }
            temp=temp.next;
        }
        return head;
    }

    private static Node remove_value(Node head,int value){
        if(head==null){
            return null;
        }
        Node ptr=head;
        Node temp=head;
        if(head.data==value){
            head=head.next;
            head.prev=null;
            ptr.next=null;
        }
        while(temp!=null){
            if(temp.next==null ){
                if(temp.next.data==value){
                    ptr=temp.prev;
                    ptr.next=null;
                    temp.prev=null;
                    break;
                }
            }
            if(temp.data==value){
                ptr=temp.prev;
                ptr.next=temp.next;
                temp.next.prev=ptr;
                break;
            }
        }
        return head;
    }

    private static void remove_node(Node temp){
        Node postptr=temp.next;
        Node preptr=temp.prev;

        if(postptr==null){
            preptr.next=null;
            temp.prev=null;
        }
        preptr.next=postptr;
        postptr.prev=preptr;
        temp.prev=null;
        temp.next=null;
        return;
    }

    private static Node insert_before_head(Node head,int val){
        // Node ptr=head;
        Node newnode=new Node(val,head,null);
        head.prev=newnode;
        head=newnode;
        return head;
    }

    private static Node insert_before_tail(Node head,int val){
        Node temp=head;
        Node ptr=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        ptr=temp.prev;
        Node newnode=new Node(val,temp,ptr);
        ptr.next=newnode;
        temp.prev=newnode;
        return head;
    }

    private static Node insert_before_Position(Node head,int val,int k){
        if(head==null){
            Node newnode=new Node(val,null,null);
        }
        Node ptr=head;
        Node temp=head;
        if(k==1){
            Node newnode=new Node(val,head,null);
            head.prev=newnode;
            head=newnode;
        }

        int count=0;
        while(temp!=null){
            count++;
            if(count==k){
                ptr=temp.prev;
                Node newnode=new Node(val,temp,ptr);
                ptr.next=newnode;
                temp.prev=newnode;
                break;
            }
                temp=temp.next;
        }
        return head;
    }

    private static void insert_before_node(Node temp,int val){
        Node preptr=temp.prev;
        Node newnode=new Node(val,temp,preptr);
        preptr.next=newnode;
        temp.prev=newnode;
        return;
    }

    private static Node reverse(Node head){
        if(head==null||head.next==null){
            return head;
        }
        Node temp=null;
        Node current=head;
        while(current!=null){
            temp=current.prev;
            current.prev=current.next;
            current.next=temp;
            current=current.prev;
        }
        
        return temp.prev;
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8};
        Node head=convertAllToDLL(arr);

        // deleting of head*******************************************************
        // head=remove_head(head);
        // print(head);

        // deleting of last node**************************************************
        // head=remove_tail(head);
        // print(head);

        // deleting of k value****************************************************
        // head=remove_position(head,1);
        // print(head);
        
        // deleting of particular node with its position**************************
        // head=remove_value(head,2);
        // print(head);

        //deleting the node*******************************************************
        //There is a condition that we can not delete the head node because if we will do then the head will be lost
        //or we have to give the head to the head.next so it's needed to add more condition in it. 
        // remove_node(head.next.next.next);
        // print(head);

        //inserting before head***************************************************
        // head=insert_before_head(head, 0);
        // print(head);

        //inserting before tail***************************************************
        // head=insert_before_tail(head, 0);
        // print(head);

        //inserting before tail***************************************************
        // head=insert_before_Position(head, 0,6);
        // print(head);

        //inserting before node***************************************************
        // insert_before_node(head.next,0);
        // print(head);

        //reversing a linked list
        // head=reverse(head);
        // print(head);

        
    }
}
