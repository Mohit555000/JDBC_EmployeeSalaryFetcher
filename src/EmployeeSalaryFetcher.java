import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
class EmployeeSalaryFetcher{
    public static void main(String[] args){
        //Boilerplate to connect with JDBC
        Connection conn=null;
        ResultSet rs=null;
        Statement st=null;
        Scanner sc=new Scanner(System.in);
        try{
            String url="jdbc:mysql://localhost:3306/testdb";
            String userName="root";
            String password="Mohit@5500";
            int startingSalary=0;
            int endingSalary=0;
            
            conn=DriverManager.getConnection(url,userName,password);
            if(conn==null){
                System.out.println("Connection Not Successfull");
            }

            System.out.println("Connection Successfull");

            System.out.println("Enter the Stating Salary");
            startingSalary=sc.nextInt();

            System.out.println("Enter the Ending Salary");
            endingSalary=sc.nextInt();
            String query = "SELECT * FROM employee WHERE salary >= " + startingSalary + " AND salary <= " + endingSalary;
            st=conn.createStatement();
            rs=st.executeQuery(query);
            while(rs.next()==true){
                    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
            }
        }
        catch(SQLException e){
            System.out.println(e);
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            //close the object
            try{
                if(rs!=null) rs.close();
                if(st!=null) st.close();
                if(conn!=null) conn.close();
            }
            catch(Exception e){
                System.out.println(e);
            }
        }
    }
}