package geometry;

public class Circle extends Shape{
    private double radius;

    public Circle(){
        radius = 5;
    }

    public Circle(double radius, String color, boolean filled){
        super(color, filled);
        setRadius(radius);
    }

    public double getRadius(){
        return radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }

    public double getArea(){
        return Math.pow(radius,2)*Math.PI;

    }

    public double getPerimeter(){
        return radius*2*Math.PI;

    }

    public String toString(){
        return String.format("A Circle with radius=%.2f, which is a subclass of %s",radius, super.toString());
    }

}
