package com.example.oracle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class SampleRequest {

    @NotBlank(message= "service id must be filled")
    @JsonProperty("error_code")
    String serviceId;

    @NotBlank(message = "order type must be filled")
    @JsonProperty("order_type")
    String orderType;
    String type;

    @JsonProperty("trx_id")
    String trxId;

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }
}
