package org.example.lr123;

//хрупкость с платой за упаковку
public class FragileHandling implements Fragility   {
    private final double fee;

    public FragileHandling(double fee) {
        this.fee = fee;
    }

    @Override
    public double surcharge(int quantity) {
        return fee * quantity;
    }
}
