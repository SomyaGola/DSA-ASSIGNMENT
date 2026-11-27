public class queue{
    int a[];
    int front, rear, max;
    queue(int size){
        max =size; 
        a= new int[max];
        front = rear= -1;
    }
    void enqueue(int ele){
        if(rear== max-1){
            System.out.println("queue is full");
            return ;
        }
        if(front==-1){
            front = rear=0;
        }
        else{
            rear++;
        }
        a[rear]= ele;
    }

    void dequeue(){
        if(front==-1){
            System.out.println("queue is empty");
            return;
        }
        if(front== rear){
            front = rear = -1;
            return;
        }
        else{
            front++;
        }
    }
    void peek(){
        if(front ==-1){
            System.out.println("queue is empty");
            return;
        }
        if(rear == max-1){
            System.out.println("queue is full");
        }
    }
    void display(){
        if(front ==-1){
            System.out.println("queue is empty");
            return;
        }
        System.out.println();
        for(int i =front;i<=rear;i++){
            System.out.println(a[i]);
        }
    }
    void frontele(){
        if(front==-1){
            System.out.println("queue is empty");
            return;
        }
        System.out.println(a[front]);
    }

    void rearele(){
        if(rear==-1){
            System.out.println("queue is empty");
            return;
        }
        System.out.println(a[rear]);
    }
public static void main(String[] args){
  queue q1=new queue(5);
  q1.enqueue(5);
  q1.enqueue(6);
  q1.enqueue(7);
   q1.enqueue(8);
    q1.enqueue(9);
  q1.display();
  q1.frontele();
  q1.rearele();
  q1.peek();
  q1.dequeue();
  q1.peek();
}
}
