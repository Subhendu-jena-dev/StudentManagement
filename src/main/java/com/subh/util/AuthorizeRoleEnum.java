package com.subh.util;

public enum AuthorizeRoleEnum {
	INSERTUSER("superadmin"),INSERTSTUDENT("admin"),
	DELETEUSER("superadmin"),DELETESTUDENT("admin"),
	FETCHUSER("superadmin"),FETCHSTUDENT("admin","hr"),
	UPDATEUSER("superadmin"),UPDATESTUDENT("admin","hr","teacher");
	
	private AuthorizeRoleEnum(String...roles) {
		this.roles=roles;
	}
	private String[] roles;

	public String[]getActionRoles(){
		
	return roles;
	}
}
