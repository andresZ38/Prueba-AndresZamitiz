package com.example.demo.model;

public class ApiResponse<T> {
	 private Integer code;
	    private T data;
	    private String message;
	    private Boolean success;

	    public ApiResponse(Integer code, T data, String message, Boolean success) {
	        this.code = code;
	        this.data = data;
	        this.message = message;
	        this.success = success;
	    }
	    
	    public static <T> ApiResponse<T> success(T data, String message) {
	        return new ApiResponse<>(200, data, message, true);
	    }
	    
	    public static <T> ApiResponse<T> error(Integer code, String message) {
	        return new ApiResponse<>(code, null, message, false);
	    }
	    
	    public Integer getCode() {
	        return code;
	    }
	    
	    public void setCode(Integer code) {
	        this.code = code;
	    }
	    
	    public T getData() {
	        return data;
	    }
	    
	    public void setData(T data) {
	        this.data = data;
	    }
	    
	    public String getMessage() {
	        return message;
	    }
	    
	    public void setMessage(String message) {
	        this.message = message;
	    }
	    
	    public Boolean getSuccess() {
	        return success;
	    }
	    
	    public void setSuccess(Boolean success) {
	        this.success = success;
	    }
}
