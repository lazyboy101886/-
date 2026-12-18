package com.homestay.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultVO<T> {

    private Integer code;

    private String message;

    private T data;

    public static final int SUCCESS_CODE = 200;

    public static final String SUCCESS_MSG = "操作成功";

    public static final int FAILED_CODE = 500;

    public static final String FAILED_MSG = "系统异常";

    /**
     * 操作成功的4个方法重载
     *
     * @param code
     * @param msg
     * @param data
     * @param <T>
     * @return
     */
    public static <T> ResultVO<T> success(int code, String msg, T data) {
        return new ResultVO<>(code, msg, data);
    }

    public static <T> ResultVO<T> success(String msg, T data) {
        return success(SUCCESS_CODE, msg, data);
    }

    public static <T> ResultVO<T> success(T data) {
        return success(SUCCESS_MSG, data);
    }

    public static <T> ResultVO<T> success() {
        return success(null);
    }

    /**
     * 失败的方法重载
     *
     * @param code
     * @param msg
     * @param data
     * @param <T>
     * @return
     */
    public static <T> ResultVO<T> failed(int code, String msg, T data) {
        return new ResultVO<>(code, msg, data);
    }

    public static <T> ResultVO<T> failed(int code, String msg) {
        return failed(code, msg, null);
    }

    public static <T> ResultVO<T> failed(String msg) {
        return failed(FAILED_CODE, msg);
    }

    public static <T> ResultVO<T> failed() {
        return failed(FAILED_MSG);
    }

}
