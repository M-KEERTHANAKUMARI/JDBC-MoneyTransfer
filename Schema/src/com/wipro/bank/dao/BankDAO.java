package com.wipro.bank.dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.util.DBUtil;

public class BankDAO {
	public int generateSequenceNumber() {
	    Connection connection = DBUtil.getDBConnection();
	    String query = "SELECT transactionID_seq1.NEXTVAL FROM dual";

	    try (PreparedStatement ps = connection.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {

	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	        throw new RuntimeException("Sequence did not return value");

	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new RuntimeException("Unable to generate transaction ID");
	    }
	}

	public boolean validateAccount(String accountNumber) {
		boolean isValid=false;
		try {
		Connection connection=DBUtil.getDBConnection();
		String query="SELECT Account_Number FROM ACCOUNT_TBL1 WHERE Account_Number=?";
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setString(1, accountNumber);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			return true;
		}
		return false;
		}catch(Exception e) {
			e.printStackTrace();
			return false;
			
		}
	}
		public float findBalance(String accountNumber) {
			if(validateAccount(accountNumber)) {
		        Connection connection = DBUtil.getDBConnection();
		        String query = "SELECT Balance FROM ACCOUNT_TBL1 WHERE Account_Number = ?";
		    try {
		        
		        PreparedStatement ps = connection.prepareStatement(query);
		        ps.setString(1, accountNumber);
		        ResultSet rs=ps.executeQuery();
		        rs.next() ;
				float balance = rs.getFloat(1);
		        return balance;
		    } catch (Exception e) {
		        e.printStackTrace();
		        
		    }
		    
		
	}
			 return -1;
}

		public boolean updateBalance(String accountNumber, float newBalance) {
		    try {
		        Connection connection = DBUtil.getDBConnection();
		        String query = "UPDATE ACCOUNT_TBL1 SET Balance=? WHERE Account_Number=?";
		        PreparedStatement ps = connection.prepareStatement(query);

		        ps.setFloat(1, newBalance);
		        ps.setString(2, accountNumber);

		        int rows = ps.executeUpdate();
		        return rows > 0;

		    } catch (Exception e) {
		        e.printStackTrace();
		        return false;
		    }
		}

		public boolean transferMoney(TransferBean transferBean) {

		    Connection connection = DBUtil.getDBConnection();

		    String query =
		      "INSERT INTO TRANSFER_TBL VALUES (transactionID_seq1.NEXTVAL, ?, ?, ?, ?)";

		    try {
		        PreparedStatement ps = connection.prepareStatement(query);

		        ps.setString(1, transferBean.getFromAccountNumber());
		        ps.setString(2, transferBean.getToAccountNumber());

		        Date d = new Date(transferBean.getDateOfTransaction().getTime());
		        ps.setDate(3, d);

		        ps.setFloat(4, transferBean.getAmount());

		        int rows = ps.executeUpdate();
		        return rows > 0;

		    } catch (Exception e) {
		        e.printStackTrace();
		        return false;
		    }
		}
}