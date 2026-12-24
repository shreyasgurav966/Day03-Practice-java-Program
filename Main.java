package org.Shreyas;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner sc = new Scanner(System.in);
    private static final String URL = "jdbc:mysql://localhost:3306/gurav_practice";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "admin123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void create(){
        try{
            Connection con = Main.getConnection();
            System.out.println("Create operation");
            System.out.print("Enter Roll No:");
            int rollno = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name:");
            String name = sc.nextLine();
            System.out.print("Enter Score:");
            float score = sc.nextFloat();
            String query = "INSERT INTO student1(student_id, student_name, marks) VALUES(" + rollno + ", '" + name + "', " + score + ")";
            Statement st = con.createStatement();
            st.executeUpdate(query);
            st.close();
            con.close();
            System.out.println("insert successfully");
        }
        catch(Exception ex){

        }
    }
    public static void list() {

        try (Connection con = getConnection()) {

            System.out.println("\nStudent List ");

            String query = "SELECT * FROM student";



            System.out.println("Roll No\tName\tMarks");
            java.sql.PreparedStatement ps = con.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + "\t" +
                                rs.getString("student_name") + "\t" +
                                rs.getFloat("marks")
                );
            }


            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    public static void search() {

        try (Connection con = getConnection()) {

            System.out.println("\nSearch Student");

            System.out.print("Enter Roll No: ");
            int rollno = sc.nextInt();

            String query =
                    "SELECT * FROM student WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, rollno);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Student Found!");

                System.out.println("Roll No: " +
                        rs.getInt("student_id"));

                System.out.println("Name: " +
                        rs.getString("student_name"));

                System.out.println("Marks: " +
                        rs.getFloat("marks"));

            } else {

                System.out.println("Student Not Found!");

            }

            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    public static void update() {

        try (Connection con = getConnection()) {

            System.out.println("\n--- Update Student ---");

            System.out.print("Enter Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            float marks = sc.nextFloat();

            String query = "UPDATE student SET student_name = ?, marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setFloat(2, marks);
            ps.setInt(3, rollno);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

            ps.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    public static void main(String[] args) {
        int ch = 1;
        while(ch != 0){
            System.out.println("1. Create");
            System.out.println("2. List");
            System.out.println("3. Search");
            System.out.println("4. update");
            System.out.println("0. Exit");
            System.out.print("Enter your choice:");
            ch = sc.nextInt();
            switch (ch){
                case 1:
                    Main.create();
                    break;
                case 2:
                    Main.list();
                    break;
                case 3:
                    Main.search();
                    break;
                case 4:
                    Main.update();
                    break;

                default:
                    break;
            }
        }
        sc.close();
    }
}