package geometry;

public class Rectangle extends Shape {
    double width;
    double length;

    public Rectangle(){
        width = 1;
        length = 1;
    }

    public Rectangle(double width, double length){
		setWidth(width);
		setLength(length);
	}
	
	public Rectangle(double width, double length, String color, boolean filled){
		super(color, filled);
		setWidth(width);
		setLength(length);
	}

    public double getWidth(){
        return width;
    }

    public void setWidth(double width){
        this.width = width;
    }

    public double getLength(){
        return length;
    }

    public void setLength(double length){
        this.length = length;
    }

    public double getArea(){
        return width*length;

    }

    public double getPerimeter(){
        return (width+length)*2;

    }

    @Override
    public String toString(){
        return "A Rectangle with width="+width+"and length="+length+", which is a subclass of "+ super.toString();
    }

}
