package br.com.joaogabriel.apache.struts.action;

import java.util.List;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.convention.annotation.Action;
import org.apache.struts2.convention.annotation.Result;

import br.com.joaogabriel.apache.struts.model.User;
import br.com.joaogabriel.apache.struts.repository.UserMemoryRepository;

@Action(value = "users", results = {
        @Result(name = "success", location = "/user-list.jsp")})
public class ListUserAction extends ActionSupport {

	private static final long serialVersionUID = 1L;
	
	private List<User> users;

	@Override
	public String execute() throws Exception {
		this.users = UserMemoryRepository.USERS;
		return SUCCESS;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}
	
}
