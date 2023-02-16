package org.example;

public class CarBuilder implements Builder{
    private int id;
    private String brand;
    private String model;
    private String color;
    private String engineCapacity;
    private int weight;
    private int doors;

    @Override
    public Builder id(int id){
        this.id = id;
        return this;
    }

    @Override
    public Builder brand(String brand){
        this.brand = brand;
        return this;
    }

    @Override
    public Builder model(String model){
        this.model = model;
        return this;
    }

    @Override
    public Builder color(String color){
        this.color = color;
        return this;
    }

    @Override
    public Builder doors(int doors){
        this.doors = doors;
        return this;
    }

    @Override
    public Builder engineCapacity(String engineCapacity){
        this.engineCapacity = engineCapacity;
        return this;
    }

    @Override
    public Builder weight(int weight){
        this.weight = weight;
        return this;
    }

    public Car build(){
        return new Car(id, brand, model, color, doors, weight, engineCapacity);
    }

    public static class Car{
        private int id;
        private String brand;
        private String model;
        private String color;
        private int doors;
        private int weight;
        private String engineCapacity;

        private Car(int id, String brand, String model, String color, int doors, int weight, String engineCapacity) {
            this.id = id;
            this.brand = brand;
            this.model = model;
            this.color = color;
            this.doors = doors;
            this.weight = weight;
            this.engineCapacity = engineCapacity;
        }

        @Override
        public String toString(){
            return String.format("%d-door, %s %s %s with a(n) %s engine.", doors, color, brand, model, engineCapacity);
        }
    }
}
