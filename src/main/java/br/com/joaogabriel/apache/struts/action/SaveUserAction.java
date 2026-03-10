package br.com.joaogabriel.apache.struts.action;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.ModelDriven;
import org.apache.struts2.convention.annotation.Action;
import org.apache.struts2.convention.annotation.Result;

import br.com.joaogabriel.apache.struts.model.User;
import br.com.joaogabriel.apache.struts.repository.UserMemoryRepository;

@Action(value = "save-user", results = {
        @Result(name = "success", location = "users", type = "redirectAction")})
public class SaveUserAction extends ActionSupport implements ModelDriven<User> {
	
	private static final long serialVersionUID = 1L;
	private User user = new User();
	
	@Override
	public User getModel() {
		return this.user;
	}
	
	@Override
	public String execute() throws Exception {
		UserMemoryRepository.USERS.add(this.user);
		return SUCCESS;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	
	
	

}
