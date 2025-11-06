package com.example.oracle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Response {

    @JsonProperty("sampleservicers")
    SampleResponse sampleResponse;

    public SampleResponse getSampleResponse() {
        return sampleResponse;
    }

    public void setSampleResponse(SampleResponse sampleResponse) {
        this.sampleResponse = sampleResponse;
    }
}
