public class Room{
    int RoomNo;
    String RoomType;
    int RoomArea;
    boolean ACmachine;

    public void SetData(int no, String type,int area,boolean AC){
        this.RoomNo = no;
        this.RoomType = type;
        this.RoomArea = area;
        this.ACmachine = AC;
    }
    public void DisplayData(){
        System.out.print("Room Number: ");
        System.out.println(this.RoomNo);
        System.out.print("Room Type: ");
        System.out.println(this.RoomType);
        System.out.print("Room Area: ");
        System.out.println(this.RoomArea);
        System.out.print("AC availiblity: ");
        System.out.println(this.ACmachine);
    }
    public static void main(String[] args) {
        Room Room1 = new Room();
        Room1.SetData(1,"Single Sharing", 100, true);
        Room1.DisplayData();
    }
}