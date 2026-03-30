package com.basics.basics.utils;

public class ResponseHelper<T> {

    private boolean success;
    private String message;
    private T data;

    public ResponseHelper() {}

    public ResponseHelper(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // ✅ Success Response
    public static <T> ResponseHelper<T> success(T data, String message) {
        return new ResponseHelper<>(true, message, data);
    }

    // ❌ Error Response
    public static <T> ResponseHelper<T> error(String message) {
        return new ResponseHelper<>(false, message, null);
    }

    // 📄 Pagination Response
    public static <T> ResponseHelper<PaginationResponse<T>> page(
            PaginationResponse<T> pageData,
            String message
    ) {
        return new ResponseHelper<>(true, message, pageData);
    }

    // Getters & Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}