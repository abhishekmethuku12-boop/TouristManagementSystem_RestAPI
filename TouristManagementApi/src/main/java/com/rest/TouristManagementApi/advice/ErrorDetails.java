package com.rest.TouristManagementApi.advice;

import java.time.LocalDateTime;

public class ErrorDetails
{
     
      private String stautsCode;
      private String msg;
      private LocalDateTime date;
	 
	  public ErrorDetails() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public ErrorDetails(String stautsCode, String msg, LocalDateTime date) {
			super();
			this.stautsCode = stautsCode;
			this.msg = msg;
			this.date = date;
		}
	  public String getStautsCode() {
		  return stautsCode;
	  }
	  public void setStautsCode(String stautsCode) {
		  this.stautsCode = stautsCode;
	  }
	  public String getMsg() {
		  return msg;
	  }
	  public void setMsg(String msg) {
		  this.msg = msg;
	  }
	  public LocalDateTime getDate() {
		  return date;
	  }
	  public void setDate(LocalDateTime date) {
		  this.date = date;
	  }
}
