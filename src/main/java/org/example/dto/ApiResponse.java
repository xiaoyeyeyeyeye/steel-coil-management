package org.example.dto;

import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class ApiResponse<T> {
    private boolean success;
    private int code;
    private String message;
    private T data;

    public static <T> ApiResponse<T> ok(T data){
        return new ApiResponse<>(true, 200, "OK", data);
    }
    public static <T> ApiResponse<T> fail(int code, String msg){
        return new ApiResponse<>(false, code, msg, null);
    }
}
