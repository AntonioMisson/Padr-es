package exemplo;


import Builders.CarBuilder;
import Builders.CarManualBuilder;
import cars.Car;
import cars.Manual;
import director.Director;

/**
 * Demo class. Everything comes together here.
 */
public class Demo {

    public static void main(String[] args) {
        Director director = new Director();

        
        CarBuilder builder = new CarBuilder();
        director.constructSportsCar(builder);

        
        Car car = builder.getResult();
        System.out.println("Car built:\n" + car.getCarType());


        CarManualBuilder manualBuilder = new CarManualBuilder();

        
        director.constructSportsCar(manualBuilder);
        Manual carManual = manualBuilder.getResult();
        System.out.println("\nCar manual built:\n" + carManual.print());
    }

}