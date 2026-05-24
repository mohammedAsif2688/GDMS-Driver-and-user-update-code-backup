package com.test.practice;

public class LmdriverlicencePojo {
	String licence;
	String lmDriverid;

	public LmdriverlicencePojo(String lmdriverId, String licence) {
		super();
		this.licence = licence;
		this.lmDriverid = lmdriverId;

	}

	public LmdriverlicencePojo() {
		// TODO Auto-generated constructor stub
	}

	public String getLicence() {
		return licence;
	}

	public String getLmDriverid() {
		return lmDriverid;
	}

	@Override
	public String toString() {
		return "Lmdriverlicence [licence=" + licence + ", lmDriverid=" + lmDriverid + "]";
	}

}
