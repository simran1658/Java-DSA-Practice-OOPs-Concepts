import java.util.ArrayList;

class node{
    int data;
    node next;

node(int data1, node next1){
    this.data=data1;
    this.next=next1;
}
node(int data2){
    this.data=data2;
    this.next=null;
}
};

public class Linkedlist {
    private static node linkly(int [] arr){
        node head=new node(arr[0]);
        node temp=head;
        for(int i=1;i<arr.length;i++){
            node newnode=new node(arr[i]);
            temp.next=newnode;
            temp=temp.next;
            // System.out.println(temp.data);
        }
    return head;
    }
private static int lengthofLL(node head){
        node ptr=head;
        int count=0;
        while(ptr!=null){
            ptr=ptr.next;
            count++;
        }
    return count;
}

private static int search(node head,int val){
    node ptr=head;
    while(ptr!=null){
        if(ptr.data != val){
            ptr=ptr.next;
        }
        else{
             return 1;
        }
           
    }
    return 0;
}

private static void print(node head){
    node temp=head;
    while(temp!=null){
        System.out.print(temp.data+" ");
        temp=temp.next;
    }
    
}

private static node remove_head(node head){
    if(head==null){
        return head;
    }
    // node temp=head; .........it's not needed in java as it automatically delete the node 
    head=head.next;
    return head;
}

private static node remove_last(node head){
    if(head==null || head.next==null){
        return null;
    }
    node temp=head;
    while(temp.next.next!=null){
        temp=temp.next;
    }
    temp.next=null;
    return head; 
}

private static node remove_value(node head,int value){
    node temp=head;
    if(head==null ){
        return null;
    }
    if(head.data==value){
        head=head.next;
        return head;
    }
    node prev=null;
    while(temp!=null){
        if(temp.data==value){
            prev.next=prev.next.next;
            break;
        }
        prev=temp;
        temp=temp.next;
    }
    return head;
}

private static node remove_position(node head,int pos){
    if(head==null){
        return null;
    }
    if(pos==1){
        head=head.next;
        return head;
    }
    node ptr=head;
    node prev=null;
    int count=0;
    while(ptr!=null){
        count++;
        if(count==pos){
            prev.next=prev.next.next;
            break;
        }
        prev=ptr;
        ptr=ptr.next;
    }
    return head;
}

private static node insert_head(node head,int val){
    node temp=new node(val,head);
    head=temp;
    return head;
}

private static node insert_last(node head,int val){
    node newnode=new node(val,null);
    if(head==null){
        head=newnode;
    }
    node temp=head;
    while(temp.next!=null){
        temp=temp.next;
    }
    temp.next=newnode;
    return head;
}

private static node insert_position(node head,int val,int k){
    node newnode=new node(val,null);
    if(head==null){
        if(k==1){
            head=newnode;
            return head;
        }
        else{
            return null;
        }
    }
    if(k==1){
        newnode.next=head;
        head=newnode;
    }
    int count=0;
    node temp=head;;
    while(temp!=null){
        count++;
        if(count==k-1){
            newnode.next=temp.next;
            temp.next=newnode;
            break;
        }
        temp=temp.next;
    }
    return head;
}

private static node insert_before_value(node head,int val,int ele){
    if(head==null){
        return null;
    }
    if(head.data==ele){
        node newnode=new node(val,head);
        head=newnode;
        return head;
    }
    node temp=head;
    while(temp.next!=null){
        if(temp.next.data==ele){
            node newnode=new node(val,null);
            newnode.next=temp.next;
            temp.next=newnode;
            break;
        }
        temp=temp.next;
    }
    return head;
}

// private static node odd_even(node head){
//     if(head==null || head.next==null){
//         return head;
//     }
//     node temp;
//     temp=head;
//     ArrayList<Integer> arr=new ArrayList<>();
//     while(temp!=null && temp.next!=null){
//         arr.add(temp.data);
//         temp=temp.next.next;
//     }

//     temp=head.next;
//     while(temp!=null && temp.next!=null){
//         arr.add(temp.data);
//         temp=temp.next.next;
//     }
//     if(temp.data){
//         arr.add(temp.data);
//     }
//     int i=0;
//     temp=head;
//     while(temp=null){
//         temp.data=arr[i];
//         i++;
//         temp=temp.next;
//     }
//     return head;
// }

private static node odd_even(node head){
    if(head==null || head.next==null){
        return head;
    }
    node odd=head;
    node even=head.next;
    node eve_curr=head.next;
    while(even!=null && even.next!=null ){
        odd.next=odd.next.next;
        even.next=even.next.next;
        odd=odd.next;
        even=even.next;
    }
    odd.next=eve_curr;
    return head;
}

private static node sorted(node head){
    if(head==null|| head.next==null){
        return head;
    }
    node temp=head;
    node sort1=new node(-1);
    node sort2=new node(-1);
    node sort0=new node(-1);
    node s1=sort1;
    node s2=sort2;
    node s0=sort0;
    while(temp!=null){
        if(temp.data==0){
            s0.next=temp;
            s0=s0.next;
        }
        else if(temp.data==1){
            s1.next=temp;
            s1=s1.next;
        }
        else{
            s2.next=temp;
            s2=s2.next;
        }
        temp=temp.next;
    }
    if(sort1.next!=null){
        s0.next=sort1.next;
    }
    else{
        s0.next=sort2.next;
    }
    s1.next=sort2.next;
    s2.next=null;
    node newHead=sort0.next;
    return newHead;
}

    public static void main(String[] args) {
        int [] arr={1,0,0,1,0,2,1,2,1,1,2,2,2,0,0,0,2,1,2,0};
            node head=linkly(arr);

        // traversal of linked list***********************************************
        // node ptr = head;
        // System.out.print("Traversal of linked list: ");
        // while(ptr!=null){
        //     System.out.print(ptr.data+" ");
        //     ptr=ptr.next;
        // }
        // System.out.println();


        // length of linked list*************************************************
        // System.out.print("length of linked list: "+lengthofLL(head));

        //searching of an element************************************************
        // System.out.println(search(head, 6));

        // deleting of head*******************************************************
        // head=remove_head(head);
        // print(head);

        // deleting of last node**************************************************
        // head=remove_last(head);
        // print(head);

        // deleting of k value****************************************************
        // head=remove_value(head,9);
        // print(head);

        // deleting of particular node with its position**************************
        // head=remove_position(head,10);
        // print(head);

        //insertion of new node at first position*******************************************
        // head=insert_head(head, 1);
        // print(head);

        //insertion of new node at last position*******************************************
        // head=insert_last(head, 9);
        // print(head);

        //insertion of new node at k position*******************************************
        // head=insert_position(head, 9,8);
        // print(head);

        //insertion of new node before a value X*****************************************
        // head=insert_before_value(head, 9,1);
        // print(head);

        //ODD EVEN Linked List **********************************************************
        // head=odd_even(head);
        // print(head);

        //sorted 0's 1's 2's 
        head=sorted(head);
        print(head);
    }
}
