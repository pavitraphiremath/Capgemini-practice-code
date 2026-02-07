package Demos;

public class Bank {
	private String Bankname;
	private int bankcode;
	public String getBankname() {
		return Bankname;
	}
	public void setBankname(String bankname) {
		Bankname = bankname;
	}
	public int getBankcode() {
		return bankcode;
	}
	public void setBankcode(int bankcode) {
		this.bankcode = bankcode;
	}
	public Bank(String bankname, int bankcode) {
		super();
		Bankname = bankname;
		this.bankcode = bankcode;
	}
int bankcode(int a,int b) {
	return a+b;
	
}
int bankcode(int a,int b,int c) {
	return a+b+c;
}

}
