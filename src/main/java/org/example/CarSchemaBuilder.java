package org.example;

// > we can have another builder that uses different ways to store the
// values but still use the pre-existing builder infrastructure
public class CarSchemaBuilder implements Builder{
    private long id;
    private char[] brand;
    private char[] model;
    private char[] color;
    private byte doors;
    private float weight;
    private char[] engineCapacity;

    @Override
    public Builder id(int id) {
        this.id = id;
        return this;
    }

    @Override
    public Builder brand(String brand) {
        this.brand = brand.toCharArray();
        return this;
    }

    @Override
    public Builder model(String model) {
        this.model = model.toCharArray();
        return this;
    }

    @Override
    public Builder color(String color) {
        this.color = color.toCharArray();
        return this;
    }

    @Override
    public Builder doors(int doors) {
        this.doors = (byte)doors;
        return this;
    }

    @Override
    public Builder weight(int weight) {
        this.weight = weight;
        return this;
    }

    @Override
    public Builder engineCapacity(String engineCapacity) {
        this.engineCapacity = engineCapacity.toCharArray();
        return this;
    }

    public CarSchema build(){
        return new CarSchemaBuilder.CarSchema(id, brand, model, color, doors, weight, engineCapacity);
    }

    public static class CarSchema {
        private long id;
        private char[] brand;
        private char[] model;
        private char[] color;
        private byte doors;
        private float weight;
        private char[] engineCapacity;

        private CarSchema(long id, char[] brand, char[] model, char[] color, byte doors, float weight, char[] engineCapacity) {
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
            return String.format("Schema: { id (long) : %d, brand (char[]) : %s }", id, brand.toString());
        }
    }
}
