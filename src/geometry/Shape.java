package geometry;

public class Shape {
    String color;
    boolean filled;

    public Shape(){
        color = "red";
        filled = true;
    }

    public Shape(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public boolean isFilled(){
        return filled;
    }

    public void setFilled(boolean filled){
        this.filled = filled;
    }

    // @Override
    // public String toString(){
    //     String filled2;
    //     if (filled==true){
    //         filled2 = "filled";
    //     }else {
    //         filled2="Not filled";
    //     }
    //     return "A Shape with color of " + color + " and " + filled2;
    // }

    @Override
	public String toString(){
		String output = String.format("A Shape with color of %s and ", color);
		output += filled?"filled.":"not filled.";
		return output;
	}

}



