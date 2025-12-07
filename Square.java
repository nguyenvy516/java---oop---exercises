package chuong7;

public class Square extends Rectangle{
    private double side;
    public Square(){
        super();
    }
    public Square(double side){
        this.side = side;
    }
    public Square(double side, String color, boolean filled){
        super(side, side, color, filled);
        this.side = side;
    }
    public double getSide(){
        return side;
    }
    public void setSide(double side){
        this.side = side;
    }
    @Override
    public void setWidth(double side){
        width = side;
    }
    @Override
    public void setLength(double side){
        length = side;
    }
    @Override
    public String toString(){
        if(isFilled()){
            return "Hinh vuong co canh = " + side + " da duoc to mau";
        }
        return "Hinh vuong co canh = " + side + " khong duoc to mau";
    }
}