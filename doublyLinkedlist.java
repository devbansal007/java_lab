class Node{
  int data;
  Node next;
  Node prev;
  Node(int val){
    this.data = val;
  }
}
class DoublyList{
  Node head = null;
  Node tail = null;

  void printDll(){
    if(head == null){
      System.out.print("List is empty");
      return;
    }
    Node temp = head;
    while(temp!=null){
      System.out.print(temp.data +" ");
      temp = temp.next;
    }
    System.out.println();
  }
  void push_back(int val){
    Node newnode1 = new Node(val);
    if(head == null){
      head = tail = newnode1;
    } else{
      newnode1.prev = tail;
      tail.next = newnode1;
      tail = newnode1;
    }
  }
  void push_front(int val){
    Node newnode = new Node(val);
    if(head == null){
      head = tail = newnode;
    }else{
      newnode.next = head;
      head.prev = newnode;
      head = newnode;
    }
  }
  
}
public class Main{
  public static void main(String[]args){
    DoublyList list = new DoublyList();
    for (int i = 1 ;i<7 ; i++){
      list.push_back(i);
      list.push_front(i);
    }
    list.printDll();
  }
}
