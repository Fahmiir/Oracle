package com.example.oracle.controller;


import com.example.oracle.dto.Request;
import com.example.oracle.dto.Response;
import com.example.oracle.service.OracleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/external/services/rest")
public class OracleController {

    @Autowired
    OracleService oracleService;

    @PostMapping("/sample-service")
    public Response response(@RequestBody Request request){
        return oracleService.setData(request);
    }


}
