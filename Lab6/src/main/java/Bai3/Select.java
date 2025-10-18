package Bai3;

import java.sql.ResultSet;

public class Select {
	static {
		try {
		    String sql = "SELECT Fullname FROM Employees WHERE DepartmentId = ?";
		    String[] values = { "PB1" };
	
		    ResultSet resultSet = Jdbc.executeQuery(sql, (Object[]) values);
		    while (resultSet.next()) {
		        String fullname = resultSet.getString("Fullname");
		        System.out.println(fullname);
		    }
		    resultSet.getStatement().getConnection().close(); // Đừng quên đóng kết nối
		} catch (Exception e) {
		    e.printStackTrace();
		}
		try {
		    String sql = "INSERT INTO Departments (Id, Name, Description) VALUES (?, ?, ?)";
		    Object[] values = { "PB3", "Phòng Kỹ Thuật", "Mô tả phòng kỹ thuật" };
	
		    int rows = Jdbc.executeUpdate(sql, values);
		    System.out.println("Số dòng ảnh hưởng: " + rows);
		} catch (Exception e) {
		    e.printStackTrace();
		}
		try {
		    String sql = "UPDATE Departments SET Name = ?, Description = ? WHERE Id = ?";
		    Object[] values = { "Phòng CNTT", "Công nghệ thông tin", "PB3" };
	
		    int rows = Jdbc.executeUpdate(sql, values);
		    System.out.println("Cập nhật thành công: " + rows);
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}
}
