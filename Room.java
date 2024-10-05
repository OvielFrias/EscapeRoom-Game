import 
public class Room {
    // a room has 4 walls
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    //Used to keep track of current wall
    private Wall current;

    // constructor
    public Room(int roomNumber)
    {
        // set the current starting wall to wall1
        this.current = this.wall1;
        // connect the walls as doubly-linked cyclic list
        wall1.setNext(wall2);
        wall2.setPrev(wall1);
        wall2.setNext(wall3);
        wall3.setPrev(wall2);
        wall3.setNext(wall4);
        wall4.setPrev(wall3);
        wall4.setNext(wall1);

        this.setRoomWallImages("Rooms\\"+roomNumber+"\\wall1.jpg", 
                            "Rooms\\"+roomNumber+"\\wall2.jpg",
                            "Rooms\\"+roomNumber+"\\wall3.jpg",
                            "Rooms\\"+roomNumber+"\\wall4.jpg");
    } // end constructor

    public void moveRight()
    {
        current = current.getNext();
    }


    public void moveLeft()
    {
        current = current.getPrev();
    }

    public void setRoomWallImages(String wallImage1, String wallImage2, String wallImage3, String wallImage4)
    {
        wall1.setImagePath(wallImage1);
        wall2.setImagePath(wallImage2);
        wall3.setImagePath(wallImage3);
        wall4.setImagePath(wallImage4);
    }


} // end of class
