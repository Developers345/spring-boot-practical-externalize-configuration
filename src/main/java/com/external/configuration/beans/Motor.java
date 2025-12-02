package com.external.configuration.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Motor {

    @Value("${motorNo}")
    private int motorNo;
    @Value("${type}")
    private String type;
    @Value("${warranty}")
    private String warranty;

    public int getMotorNo() {
        return motorNo;
    }

    public void setMotorNo(int motorNo) {
        this.motorNo = motorNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getWarranty() {
        return warranty;
    }

    public void setWarranty(String warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "motorNo=" + motorNo +
                ", type='" + type + '\'' +
                ", warranty='" + warranty + '\'' +
                '}';
    }
}
