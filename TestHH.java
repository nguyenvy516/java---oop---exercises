package chuong7;

public class TestHH{
    public static void main(String[] args){
        Shape[] ds = new Shape[3];
        ds[0] = new Circle(4, "pink", true);
        ds[1] = new Square(5, "brown", false);
        ds[2] = new Rectangle(3, 4, "orange", true);
        for(Shape hinh: ds){
            System.out.println(hinh.toString());
            System.out.println("Hinh co dien tich: " + hinh.getArea() + ", chu vi: " + hinh.getPerimeter());
            System.out.println("----------------------------------------------------------");
        }
    }
}