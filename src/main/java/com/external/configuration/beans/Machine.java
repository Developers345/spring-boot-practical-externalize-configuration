package com.external.configuration.beans;

//No Source Code or Multiple bean definitions are required
public class Machine {

    private String horsePower;
    private String fuelType;

    public String getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(String horsePower) {
        this.horsePower = horsePower;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public String toString() {
        return "Machine{" +
                "horsePower='" + horsePower + '\'' +
                ", fuelType='" + fuelType + '\'' +
                '}';
    }
}
