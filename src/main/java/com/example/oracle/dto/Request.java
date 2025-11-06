package com.example.oracle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Request {

    @JsonProperty("sampleservicerq")
    SampleRequest sampleRequest;

    public SampleRequest getSampleRequest() {
        return sampleRequest;
    }

    public void setSampleRequest(SampleRequest sampleRequest) {
        this.sampleRequest = sampleRequest;
    }
}
