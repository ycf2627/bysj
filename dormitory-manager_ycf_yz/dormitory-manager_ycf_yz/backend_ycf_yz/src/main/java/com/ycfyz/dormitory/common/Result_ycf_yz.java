package com.ycfyz.dormitory.common;

import lombok.Data;

@Data
public class Result_ycf_yz<T> {
    private Integer code_ycf_yz;
    private String msg_ycf_yz;
    private T data_ycf_yz;

    public static <T> Result_ycf_yz<T> success(T data) {
        Result_ycf_yz<T> result = new Result_ycf_yz<>();
        result.setCode_ycf_yz(200);
        result.setMsg_ycf_yz("success");
        result.setData_ycf_yz(data);
        return result;
    }

    public static <T> Result_ycf_yz<T> error(String msg) {
        Result_ycf_yz<T> result = new Result_ycf_yz<>();
        result.setCode_ycf_yz(500);
        result.setMsg_ycf_yz(msg);
        return result;
    }
}