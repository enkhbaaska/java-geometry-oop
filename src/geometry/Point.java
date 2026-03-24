package geometry;

public class Point {
    // private double x;
    // private double y;
    private String color;

    public double x, y;

    public Point(){
        x = 0;
        y = 0;
        //color = "black";
        setColor("black");
    }

    public Point(int x, int y){
        this.x = x;
        this.y = y;
        setColor("black");
    }

    public Point(int x, int y, String color){
        this.x = x;
        this.y = y;
        this.setColor(color);
    }

    public String getColor(){
        return color;

    }

    public void setColor(String input){
        this.color = input;

    }

    public String toString(){
        return String.format("hey %s%s%s",x,y,color);

    }

}
