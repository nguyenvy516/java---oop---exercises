package chuong7;

public class Circle extends Shape{
    protected double radius;
    public Circle(){
        super();
    }
    public Circle(double radius){
        this.radius = radius;
    }
    public Circle(double radius, String color, boolean filled){
        super(color, filled);
        this.radius = radius;
    }
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    @Override
    public double getArea(){
        return (3.14*radius*radius);
    }
    @Override
    public double getPerimeter(){
        return (2*3.14*radius);
    }
    @Override
    public String toString(){
        if(isFilled()){
            return "Hinh tron co ban kinh r = " + radius +" da duoc to mau";
        }
        return "Hinh tron co ban kinh r = " + radius +" khong duoc to mau";
    }
}
