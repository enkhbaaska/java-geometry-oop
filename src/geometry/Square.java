package geometry;

public class Square extends Rectangle{

    public Square(){
        super();
    }

    public Square(double side){
        super(side, side);
    }

    public Square(double side, String color, boolean filled){
        super(side, side, color, filled);
    }

    public double getSide(){
        return getWidth();
    }

    public void setSide(double side){
        setWidth(side);
        setLength(side);
    }

    @Override
    public void setWidth(double width){
        super.setWidth(width);
        super.setLength(width);
    }

    @Override
    public void setLength(double length){
        super.setLength(length);
        super.setWidth(length);

    }

    @Override
    public String toString(){
        return String.format("A Square with side=%.2f , which is a sublass of %s",getWidth(),super.toString());
    }



}
