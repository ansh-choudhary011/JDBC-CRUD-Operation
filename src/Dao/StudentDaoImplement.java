package Dao;

import Helper.DBconnect;
import Helper.QueryBuilder;
import model.Student;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StudentDaoImplement implements StudentDao {

    @Override
    public boolean createStudent(String name, int age) {

        HashMap<String, String> std = new HashMap<>();
        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder qb = new QueryBuilder();
        String sql = qb.setTable("student").insert(std).getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Student getStudentById(int id) {

        QueryBuilder qb = new QueryBuilder();
        String sql = qb.setTable("student")
                .select()
                .where("id", "=", String.valueOf(id))
                .getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getString("name"),
                        rs.getInt("id"),
                        rs.getInt("age")
                );
            }
        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }

        return null; // if not found
    }

    @Override
    public boolean updateStudent(int id, String name, int age) {

        HashMap<String, String> std = new HashMap<>();
        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder qb = new QueryBuilder();
        String sql = qb.setTable("student")
                .update(std)
                .where("id", "=", String.valueOf(id))
                .getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteStudent(int id) {

        QueryBuilder qb = new QueryBuilder();
        String sql = qb.setTable("student")
                .delete()
                .where("id", "=", String.valueOf(id))
                .getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Student> getAllStudent() {

        List<Student> list = new ArrayList<>();

        QueryBuilder qb = new QueryBuilder();
        String sql = qb.setTable("student").select().getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("name"),
                        rs.getInt("id"),
                        rs.getInt("age")
                ));
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }

        return list;
    }
}
