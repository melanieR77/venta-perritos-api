package com.ventaperritos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;
    private T data;
    private String mensaje;
    private String error;
    private LocalDateTime timestamp = LocalDateTime.now();

    public ApiResponse() {}

    public static <T> ApiResponse<T> ok(T data) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success = true; r.data = data;
        return r;
    }

    public static <T> ApiResponse<T> ok(T data, String mensaje) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success = true; r.data = data; r.mensaje = mensaje;
        return r;
    }

    public static <T> ApiResponse<T> error(String error) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success = false; r.error = error;
        return r;
    }

    public boolean isSuccess() { return success; }
    public T getData() { return data; }
    public String getMensaje() { return mensaje; }
    public String getError() { return error; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
