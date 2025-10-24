package com.base.model;

public class AuthenticationResponse  {
	
	    private  String jwt;
	    
	    public AuthenticationResponse() {
			// TODO Auto-generated constructor stub
		}
	    
	    public AuthenticationResponse(String jwt) {
			// TODO Auto-generated constructor stub
	    	this.jwt = jwt;
		}
	    
	    
	   
	    
	    public void setJwt(String jwt) {
	    	this.jwt =jwt;
	    }
	    public String getJwt() {
	    	return jwt;
	    	
	    }

		@Override
		public String toString() {
			return "AuthenticationResponse [jwt=" + jwt + "]";
		}
	    
	    

}