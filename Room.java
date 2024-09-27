public class Room {
    // a room has 4 walls
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    //Used to keep track of current wall
    private Wall current;

    // constructor
    public Room()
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
    } // end constructor

    public void moveRight()
    {
        current = current.getNext();
    }


    public void moveLeft()
    {
        current = current.getPrev();
    }


} // end of class
