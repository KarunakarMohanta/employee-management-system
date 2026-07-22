package com.example.backend.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "success", "message", "data", "errors" })
public class Response<T> {
    private boolean success;
    private String message;
    private T data;
    private List<String> errors;

    // Constructor with errors only
    public Response(List<String> errors) {
        this.success = false;
        this.message = "Error occurred";
        this.data = null;
        this.errors = errors;
    }

    // Constructor with success, message, and data
    public Response(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.errors = null;
    }

    // Getters and Setters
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

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}