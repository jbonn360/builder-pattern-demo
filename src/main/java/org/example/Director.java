package org.example;

// > this is optional.
// > defines the order in which we should call the construction steps
// so that we can reuse specific configurations of the products we
// are building
// > great place to put various construction routines we can reuse
public class Director {
    // sets up the builder
    public void buildBugatti(Builder builder){
        builder.brand("Bugatti")
                .model("Veyron")
                .color("Blue")
                .doors(2)
                .engineCapacity("8L")
                .weight(115);
    }

    // sets up the builder
    public void buildLambo(Builder builder){
        builder.brand("Lamborghini")
                .model("Aventador")
                .color("Yellow")
                .doors(2)
                .weight(115);
    }
}
