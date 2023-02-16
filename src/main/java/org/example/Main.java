package org.example;

import static org.example.CarBuilder.Car;
import static org.example.CarSchemaBuilder.CarSchema;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();

        CarBuilder carBuilder = new CarBuilder();
        CarSchemaBuilder carSchemaBuilder = new CarSchemaBuilder();

        // sets up both builders using the same infrastructure in the director
        director.buildBugatti(carBuilder);
        director.buildBugatti(carSchemaBuilder);

        Car bugatti = carBuilder.build();
        CarSchema bugattiSchema = carSchemaBuilder.build();

        System.out.println(bugatti);
        System.out.println(bugattiSchema);
    }
}