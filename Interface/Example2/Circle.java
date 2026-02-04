
package Lec10_Abstraction.Interface.Example2;


public class Circle implements IColor {

    @Override
    public void fillColor() {
        System.out.println("Drawing a Circle");
    }

    @Override
    public void drawShape() {
        System.out.println("Filling the circle with green ");
    }
    
}
