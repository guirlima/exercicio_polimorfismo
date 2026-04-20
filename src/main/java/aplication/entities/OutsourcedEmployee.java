package aplication.entities;

public class OutsourcedEmployee extends Employee {

    private Double aditionalCharge;

    public OutsourcedEmployee(String name, Integer hours, Double valueperHour, Double aditionalCharge) {
        super(name, hours, valueperHour);
        this.aditionalCharge = aditionalCharge;
    }

    public OutsourcedEmployee(Double aditionalCharge) {
        this.aditionalCharge = aditionalCharge;
    }

    @Override
    public double payment() {
    return super.payment() + aditionalCharge * 1.1;
    }
}
