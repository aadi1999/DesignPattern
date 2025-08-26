package FactoryPattern;

public class MainClass {
    public static void main(String []arg){
        ShapeFactory shapeFactoryObj = new ShapeFactory();
        Shape shapeObj = shapeFactoryObj.getShape("RECTANGLE");
        shapeObj.draw();
    }

}
