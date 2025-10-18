USE HRM;
GO
/*Tất cả phòng ban*/
SELECT * FROM Departments;

/*Tất cả nhân viên*/
SELECT * FROM Employees;

/*Truy vấn phòng ban theo khóa chính*/
SELECT * FROM Departments WHERE Id = 'D01';

/*Truy vấn Nhân viên theo khóa chính*/
SELECT * FROM Employees WHERE Id = 'E01';

/*Thêm phòng ban*/
INSERT INTO Departments (Id, Name, Description)
VALUES ('D01', 'Kế Toán', 'Phòng kế toán tổng hợp');

/*Thêm Nhân viên*/
INSERT INTO Employees (Id, Password, Fullname, Photo, Gender, Birthday, Salary, DepartmentId)
VALUES ('E01', '123456', 'Nguyễn Văn A', 'photo.jpg', 1, '1999-03-01', 1000, 'D01');

/*Cập nhật phòng ban theo khóa chinh*/
UPDATE Departments
SET Name = 'Tài Chính', Description = 'Phòng tài chính'
WHERE Id = 'D01';

/*Cập nhật Nhân viên theo khóa chinh*/
UPDATE Employees
SET Fullname = 'Nguyễn Văn B', Salary = 1200
WHERE Id = 'E01';

/*Xóa phòng ban theo khóa chính*/
DELETE FROM Departments
WHERE Id = 'D01';

/*Xóa Nhân viên theo khóa chính*/
DELETE FROM Employees
WHERE Id = 'E01';