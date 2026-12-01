package com.example.AwsS.utils;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;


@Data

@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApiEnvelop<T> {

    private  String status;
    private  String message;
    private  T data;

    private Instant timestam;
    public  String path;
    private  String traceid;


}
