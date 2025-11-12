package model;

import enums.AccountStatus;

public class Account {
		private int id;
		private String userName;
		private String password;
		private AccountStatus status;
		
		public Account(int id, String userName, String password) {
			this.id = id;
			this.userName = userName;
			this.password = password;
			this.status = AccountStatus.ACTIVE;
		}
}
