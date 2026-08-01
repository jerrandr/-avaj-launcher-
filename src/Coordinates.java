package src;
public class Coordinates {
    private int p_longitude;
    private int p_latitude;
    private int p_height;
    public Coordinates(int p_longitude, int p_latitude, int p_height)
    {
        this.p_longitude = p_longitude;
        this.p_latitude = p_latitude;
        this.p_height = p_height;
    }
    public int getLongitude()
    {
        return (this.p_longitude);
    }
    public int getLatitude()
    {
        return (this.p_latitude);
    }
    public int getHeight()
    {
        return (this.p_height);
    }
}
