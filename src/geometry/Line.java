package geometry;

public class Line {
    //Point point;
    String color;
    private Point start, end;

    public Line(Point start, Point end){
        //color = "black";
        this.setStart(start);
        this.setEnd(end);
        this.setColor(color);
    }

    public String getColor(){
        return color;

    }

    public void setColor(String input){
        this.color = input;

    }

    public Point getStart(){
        return start;

    }

    public Point getEnd(){
        return end;

    }

    public double getlength(){
        return Math.sqrt(Math.pow(start.x-end.x,2)+Math.pow(start.y-end.y,2));
    }

    public void setStart(Point input){
        this.start = input;

    }

    public void setEnd(Point input){
        this.end = input;

    }

    @Override
    public String toString(){
        return String.format("[hey %s%s]",start,end);
    }

}
