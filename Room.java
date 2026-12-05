class Room1{
    int length;
    int breath;
    int height;
    Room(int m,int n,int l){
        length=m;
        breath=n;
        height=l;
    }
    Room(int p,int q){
        this(p,q,0);
    }
    int Room(int s){
        this(s,0,0);
    }
    Room(){
        this(0,0,0);
    }
    void show(){
        System.out.println("The length is"+length);
        System.out.println("The breath is"+breath);
        System.out.println("The height is"+height);
    }
}
class Room{
    public static void main(String args[]){
        Room r1=new Room(10);
        r1.show();
        room r2=new Room(6,9,12);
        r2.show();
        Room r3=new Room(5,6);
        r3.show();
        Room r4=new Room();
        r4.show();
    }
}