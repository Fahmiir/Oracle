package com.example.oracle.service;

import com.example.oracle.dto.Request;
import com.example.oracle.dto.Response;
import com.example.oracle.dto.SampleRequest;
import com.example.oracle.dto.SampleResponse;
import org.springframework.stereotype.Service;

@Service
public class OracleService {

    public Response setData(Request request){

        String trxId = request.getSampleRequest().getTrxId();

        SampleResponse sampleResponse = new SampleResponse();
        sampleResponse.setErrorCode("0000");
        sampleResponse.setErrorMessage("Success");
        sampleResponse.setTrxId(trxId);

        Response response = new Response();
        response.setSampleResponse(sampleResponse);

        return response;
    }

}
