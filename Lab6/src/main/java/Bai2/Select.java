package Bai2;

import java.sql.ResultSet;

public class Select {
	static {
		try {
	        String sql = "SELECT * FROM Departments";
	        ResultSet rs = Jdbc.executeQuery(sql);
	        while (rs.next()) {
	            System.out.println(rs.getString("Id") + " - " + rs.getString("Name"));
	        }
	        rs.getStatement().getConnection().close(); // Đóng kết nối
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		
	    try {
	    	String sql = "INSERT INTO Departments (Id, Name, Description) VALUES (?,?,?)";
	        int rows = Jdbc.executeUpdate(sql);
	        System.out.println(rows);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	    
	    try {
	    	String sql = "UPDATE Departments SET Name = ?, Description = ? WHERE Id = ?";
	        int rows = Jdbc.executeUpdate(sql);
	        System.out.println("Cập nhật thành công: " + rows);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	    
	    try {
	    	String sql = "DELETE FROM Departments WHERE Id = ?";
	        int rows = Jdbc.executeUpdate(sql);
	        System.out.println(rows);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
