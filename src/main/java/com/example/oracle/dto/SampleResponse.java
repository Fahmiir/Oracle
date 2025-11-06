package com.example.oracle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class SampleResponse {


    @NotBlank(message = "error code must be filled")
    @JsonProperty("error_code")
    String errorCode;

    @NotBlank(message = "error message must be filler")
    @JsonProperty("error_msg")
    String errorMessage;

    @JsonProperty("trx_id")
    String trxId;

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }
}
