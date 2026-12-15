package com.insurancecompany.dto;

import org.springframework.http.HttpStatus;

public class ApiResponse<T> {
	private HttpStatus status;
	private String msg;
	private T data;

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "ApiResponse [status=" + status + ", msg=" + msg + ", data=" + data + "]";
	}

	public ApiResponse(HttpStatus status, String msg, T data) {
		super();
		this.status = status;
		this.msg = msg;
		this.data = data;
	}

	public ApiResponse() {
		super();
	}

}
