package br.com.joaogabriel.apache.struts.action;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.convention.annotation.Action;
import org.apache.struts2.convention.annotation.Result;

@Action(value = "/hello", results = {
        @Result(name = "success", location = "/hello.jsp")})
public class HelloAction extends ActionSupport {

	private static final long serialVersionUID = 1L;
	private String message;

	@Override
	public String execute() {
		this.message = "First example with Struts 2";
		return SUCCESS;
	}
	
	public String getMessage() {
		return this.message;
	}
}
