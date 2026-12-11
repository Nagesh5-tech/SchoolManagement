package MavenProject.FirstMavenProject.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagementSystem {
	Scanner sc = new Scanner(System.in);
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	String dpath = "com.mysql.cj.jdbc.Driver";
	String user = "root";
	String password = "Nagesh@1379";
	String url = "jdbc:mysql://localhost:3306/sqlcourse";

	public StudentManagementSystem() {

		try {
			Class.forName(dpath);
			con = DriverManager.getConnection(url, user, password);
			System.out.println("driver loaded");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void getEmployeeById(int id) {

	    String sql = "SELECT id, name, city, rollnumber, password FROM school WHERE id=?";
	    
	    PreparedStatement ps=null;
	    		
	    try  {
	    	ps=con.prepareStatement(sql);

	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	       /* if (rs.next()) {
	            sb.append("id: ").append(rs.getInt("id")).append("\n");
	            sb.append("name: ").append(rs.getString("name")).append("\n");
	            sb.append("city: ").append(rs.getString("city")).append("\n");
	            sb.append("rollnumber: ").append(rs.getInt("rollnumber")).append("\n");
	            sb.append("password: ").append(rs.getString("password"));
	        } else {
	            sb.append("Employee not found");
	        }*/
	        while(rs.next()) {
	        	System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	}


	/*public void getAllEmployee() {
		String sql = "select * from school";
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4)
						+ " " + rs.getString(5));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				ps.close();
				rs.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}*/

	public void getAllEmployee() {

		String sql = "SELECT * FROM school";


	    try {
	        PreparedStatement ps = con.prepareStatement(sql);
	       ResultSet rs= ps.executeQuery();
	       while(rs.next()) {
	        	System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
	       }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

/*
	public void addEmployees(int id, String name, String city, int rollnumber, String password) {
		String sql = "insert into school values(?,?,?,?,?)";
		int res = 0;
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, city);
			ps.setInt(4, rollnumber);
			ps.setString(5, password);
			res = ps.executeUpdate();
			System.out.println(res + " row's affected.");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				ps.close();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}*/
	public boolean addStudent(int id, String name, String city, int rollnumber, String password) {

	    String sql = "INSERT INTO school (id, name, city, rollnumber, password) VALUES (?,?,?,?,?)";

	    try (PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, id);
	        ps.setString(2, name);
	        ps.setString(3, city);
	        ps.setInt(4, rollnumber);
	        ps.setString(5, password);

	        int rows = ps.executeUpdate();
	        return rows > 0;   // true if inserted

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


	public void update(int id) {

	    System.out.println("Display Menu A->name B->city C->rollnumber D->password");
	    char choice = sc.next().charAt(0);

	    String sql = null;

	    try {
	        switch (choice) {
	            case 'A' -> {
	                sql = "UPDATE school SET name=? WHERE id=?";
	                PreparedStatement ps = con.prepareStatement(sql);
	                System.out.print("Enter new name: ");
	                String name = sc.next();
	                ps.setString(1, name);
	                ps.setInt(2, id);
	                int rows = ps.executeUpdate();
	                System.out.println(rows + " row updated");
	                ps.close();
	            }

	            case 'B' -> {
	                sql = "UPDATE school SET city=? WHERE id=?";
	                PreparedStatement ps = con.prepareStatement(sql);
	                System.out.print("Enter new city: ");
	                String city = sc.next();
	                ps.setString(1, city);
	                ps.setInt(2, id);
	                int rows = ps.executeUpdate();
	                System.out.println(rows + " row updated");
	                ps.close();
	            }

	            case 'C' -> {
	                sql = "UPDATE school SET rollnumber=? WHERE id=?";
	                PreparedStatement ps = con.prepareStatement(sql);
	                System.out.print("Enter new roll number: ");
	                int roll = sc.nextInt();
	                ps.setInt(1, roll);
	                ps.setInt(2, id);
	                int rows = ps.executeUpdate();
	                System.out.println(rows + " row updated");
	                ps.close();
	            }

	            case 'D' -> {
	                sql = "UPDATE school SET password=? WHERE id=?";
	                PreparedStatement ps = con.prepareStatement(sql);
	                System.out.print("Enter new password: ");
	                String password = sc.next();
	                ps.setString(1, password);
	                ps.setInt(2, id);
	                int rows = ps.executeUpdate();
	                System.out.println(rows + " row updated");
	                ps.close();
	            }

	            default -> System.out.println("Invalid choice");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	/*public boolean updateStudentDynamic(
	        int id,
	        String name,
	        String city,
	        Integer rollnumber,
	        String password
	) {

	    StringBuilder sql = new StringBuilder("UPDATE school SET ");
	    boolean first = true;

	    if (name != null) {
	        sql.append("name=?");
	        first = false;
	    }
	    if (city != null) {
	        if (!first) sql.append(", ");
	        sql.append("city=?");
	        first = false;
	    }
	    if (rollnumber != null) {
	        if (!first) sql.append(", ");
	        sql.append("rollnumber=?");
	        first = false;
	    }
	    if (password != null) {
	        if (!first) sql.append(", ");
	        sql.append("password=?");
	    }

	    sql.append(" WHERE id=?");

	    try (PreparedStatement ps = con.prepareStatement(sql.toString())) {

	        int index = 1;

	        if (name != null) ps.setString(index++, name);
	        if (city != null) ps.setString(index++, city);
	        if (rollnumber != null) ps.setInt(index++, rollnumber);
	        if (password != null) ps.setString(index++, password);

	        ps.setInt(index, id);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

*/

	/*
	 * case 'A'->{
	 * PreparedStatement ps1=null;
	 * String sql="update school set id=? where id=id";
	 * try {
	 * ps1=con.prepareStatement(sql);
	 * ps1.setInt(1, id);
	 * ResultSet rs=ps1.executeQuery();
	 * //System.out.println(rs+" id updated");
	 * while(rs.next()) {
	 * System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "
	 * +rs.getInt(4)+" "+rs.getString(5));
	 * }
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * finally {
	 * try {
	 * ps1.close();
	 * rs.close();
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * }
	 * }
	 * case 'B'->{
	 * PreparedStatement ps2=null;
	 * String sql="update school set name=? where id=id";
	 * String name=sc.next();
	 * try {
	 * ps2=con.prepareStatement(sql);
	 * ps2.setString(1, name);
	 * //int rs=ps2.executeUpdate();
	 * ResultSet rs=ps2.executeQuery();
	 * //System.out.println(rs+" id updated");
	 * while(rs.next()) {
	 * System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "
	 * +rs.getInt(4)+" "+rs.getString(5));
	 * }
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * finally {
	 * try {
	 * ps2.close();
	 * rs.close();
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * }
	 * }
	 * case 'C'->{
	 * PreparedStatement ps3=null;
	 * String sql="update school set city=? where stu_id=id";
	 * String city=sc.next();
	 * try {
	 * ps3=con.prepareStatement(sql);
	 * ps3.setString(1, city);
	 * //int rs=ps3.executeUpdate();
	 * ResultSet rs=ps3.executeQuery();
	 * //System.out.println(rs+" id updated");
	 * while(rs.next()) {
	 * System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "
	 * +rs.getInt(4)+" "+rs.getString(5));
	 * }
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * finally {
	 * try {
	 * ps3.close();
	 * rs.close();
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * }
	 * }
	 * case 'D'->{
	 * PreparedStatement ps4=null;
	 * String sql="update school set rollnumber=? where id=id";
	 * int rollnumber=sc.nextInt();
	 * try {
	 * ps4=con.prepareStatement(sql);
	 * ps4.setInt(1, rollnumber);
	 * //int rs=ps4.executeUpdate();
	 * ResultSet rs=ps4.executeQuery();
	 * //System.out.println(rs+" id updated");
	 * while(rs.next()) {
	 * System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "
	 * +rs.getInt(4)+" "+rs.getString(5));
	 * } }
	 * catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * finally {
	 * try {
	 * ps4.close();
	 * rs.close();
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * 
	 * }
	 * }
	 * case 'E'->{
	 * PreparedStatement ps5=null;
	 * String sql="update school set password=? where id=id";
	 * String password=sc.next();
	 * try {
	 * ps5=con.prepareStatement(sql);
	 * ps5.setString(1, password);
	 * //int rs=ps5.executeUpdate();
	 * ResultSet rs=ps5.executeQuery();
	 * //System.out.println(rs+" id updated");
	 * while(rs.next()) {
	 * System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "
	 * +rs.getInt(4)+" "+rs.getString(5));
	 * } }
	 * catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * finally {
	 * try {
	 * ps5.close();
	 * rs.close();
	 * } catch (SQLException e) {
	 * // TODO Auto-generated catch block
	 * e.printStackTrace();
	 * }
	 * }
	 * }
	 * 
	 * default->{
	 * System.out.println("invalid choices");
	 * }
	 */

	public void deleteStudent(int id) {
		PreparedStatement ps = null;
		String sql = "delete from school where id=?";
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			int rs = ps.executeUpdate();
			System.out.println(rs + "deleted.");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}

