public class Wall {
    private String imagePath;
    private String wallName;
    private int height;
    private int width;
    private Wall next;
    private Wall prev;


    public Wall()
    {
        this.imagePath = "Placeholder";
        this.wallName = "";
        this.height = 480;
        this.width = 640;
    }


    // Getters
    public String getImagePath()
    {
        return this.imagePath;
    }

    public int getHeight()
    {
        return this.height;
    }

    public int getWidth()
    {
        return this.width;
    }

    public String getWallName()
    {
        return this.wallName;
    }

    public Wall getNext()
    {
        return this.next;
    }

    public Wall getPrev() 
    {
        return this.prev;
    }


    // Setters
    public void setImagePath(String newPath)
    {
        this.imagePath = newPath;
    }
    public void setHeight(int newHeight)
    {
        this.height = newHeight;
    }

    public void setWidth(int newWidth)
    {
        this.width = newWidth;
    }

    public void setWallName(String newWallName)
    {
        this.wallName = newWallName;
    }

    public void setNext(Wall nextWall)
    {
        this.next = nextWall;
    }

    public void setPrev(Wall prevWall)
    {
        this.prev = prevWall;
    }

}
