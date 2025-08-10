package com.ycfyz.dormitory.common.response;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code_ycf_yz;
    private String message_ycf_yz;
    private T data_ycf_yz;

    public static <T> Result<T> success(T data_ycf_yz) {
        Result<T> result = new Result<>();
        result.setCode_ycf_yz(200);
        result.setMessage_ycf_yz("操作成功");
        result.setData_ycf_yz(data_ycf_yz);
        return result;
    }

    public static <T> Result<T> error(String message_ycf_yz) {
        Result<T> result = new Result<>();
        result.setCode_ycf_yz(500);
        result.setMessage_ycf_yz(message_ycf_yz);
        return result;
    }

    public static <T> Result<T> error(Integer code_ycf_yz, String message_ycf_yz) {
        Result<T> result = new Result<>();
        result.setCode_ycf_yz(code_ycf_yz);
        result.setMessage_ycf_yz(message_ycf_yz);
        return result;
    }
}