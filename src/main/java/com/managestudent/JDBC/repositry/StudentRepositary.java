package com.managestudent.JDBC.repositry;

import com.managestudent.JDBC.entity.Student;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepositary {

    Connection con = DBconnection.getConnection();

    public Student save(Student student){
        //int result = 0;
        try {

            String sql = "INSERT INTO students(first_name,last_name,email,date_of_birth,phone,address,gpa,status) VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"ID"});
            //ps.setInt(1,student.getId());
            ps.setString(1,student.getFirst_name());
            ps.setString(2,student.getLast_name());
            ps.setString(3,student.getEmailId());
            ps.setDate(4, student.getBDate());
            ps.setString(5,student.getPhoneNo());
            ps.setString(6,student.getAddress());
            ps.setFloat(7,student.getGpa());
            ps.setString(8,student.getStatus());

            int row = ps.executeUpdate();
            if(row>0){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    student.setId(rs.getInt(1));
                }
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        return student;
    }

    public Student find(int id){
        Student s = null;
        try {
            String sql = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps =con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
                s = new Student();
                s.setId(rs.getInt(1));
                s.setFirst_name(rs.getString(2));
                s.setLast_name(rs.getString(3));
                s.setEmailId(rs.getString(4));
                s.setBDate(rs.getDate(5));
                s.setPhoneNo(rs.getString(6));
                s.setAddress(rs.getString(7));
                s.setEnrolment_date(rs.getDate(8));
                s.setGpa(rs.getFloat(9));
                s.setStatus(rs.getString(10));
                s.setCreated_at(rs.getTimestamp(11));
                s.setUpdated_at(rs.getTimestamp(12));
            }
        }catch (Exception e){
            System.out.println(e);
        }
        return s;
    }
    public List<Student> getAllStudent(){
        List<Student> students = new ArrayList<>();
        try {
            String sql = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()){
                Student s =new Student();
                s.setId(rs.getInt("id"));
                s.setFirst_name(rs.getString("FIRST_NAME"));
                s.setLast_name(rs.getString("LAST_NAME"));
                s.setEmailId(rs.getString("EMAIL"));
                s.setBDate(rs.getDate("DATE_OF_BIRTH"));
                s.setPhoneNo(rs.getString("PHONE"));
                s.setAddress(rs.getString("ADDRESS"));
                s.setEnrolment_date(rs.getDate("ENROLLMENT_DATE"));
                s.setGpa(rs.getFloat("GPA"));
                s.setStatus(rs.getString("STATUS"));
                s.setCreated_at(rs.getTimestamp("CREATED_AT"));
                s.setUpdated_at(rs.getTimestamp("UPDATED_AT"));

                students.add(s);

            }
        }catch (Exception e){
            System.out.println(e);
        }
        return students;
    }

    public int deleteStudent(int id){
        try {
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            return ps.executeUpdate();
            
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
    public int updateStudent(int id, Student student){
        try {
            String sql = "UPDATE students SET FIRST_NAME=?, LAST_NAME=?, EMAIL=?, DATE_OF_BIRTH=?, PHONE=?, ADDRESS=?, GPA=?, STATUS=?, UPDATED_AT=? WHERE ID=?";
            PreparedStatement ps =con.prepareStatement(sql);
            ps.setString(1,student.getFirst_name());
            ps.setString(2,student.getLast_name());
            ps.setString(3,student.getEmailId());
            ps.setDate(4,student.getBDate());
            ps.setString(5,student.getPhoneNo());
            ps.setString(6,student.getAddress());
            //ps.setDate(7,student.getEnrolment_date());
            ps.setFloat(7,student.getGpa());
            ps.setString(8,student.getStatus());
            //ps.setTimestamp(9,student.getCreated_at());
            ps.setTimestamp(9,new Timestamp(System.currentTimeMillis()));
            ps.setInt(10,id);
            return ps.executeUpdate();

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    public List<Student> getByStudentName(Student student){
        List<Student> s = new ArrayList<>();
        try {
            StringBuilder sql =new StringBuilder("SELECT * FROM students WHERE 1=1 ");
            if (student.getFirst_name() != null){
                sql.append(" AND FIRST_NAME LIKE ?");
            }if (student.getStatus() != null && !student.getStatus().trim().isEmpty()){
                sql.append(" AND STATUS = ?");
            }if (student.getGpa() > 0){
                sql.append(" AND GPA = ?");
            }
            PreparedStatement ps = con.prepareStatement(sql.toString());

            int index = 1;

            if(student.getFirst_name() != null){
                ps.setString(index++,student.getFirst_name() + "%");
            }if(student.getStatus() != null && !student.getStatus().trim().isEmpty()){
                ps.setString(index++, student.getStatus());
            }if(student.getGpa()>0){
                ps.setFloat(index++,student.getGpa());
            }
              ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Student st = new Student();
                st.setId(rs.getInt(1));
                st.setFirst_name(rs.getString(2));
                st.setLast_name(rs.getString(3));
                st.setEmailId(rs.getString(4));
                st.setBDate(rs.getDate(5));
                st.setPhoneNo(rs.getString(6));
                st.setAddress(rs.getString(7));
                st.setEnrolment_date(rs.getDate(8));
                st.setGpa(rs.getFloat(9));
                st.setStatus(rs.getString(10));
                st.setCreated_at(rs.getTimestamp(11));
                st.setUpdated_at(rs.getTimestamp(12));

                s.add(st);
            }
        }catch (Exception e){
            System.out.println(e);
        }
        return s;
    }
    public Student findByEmail(String emailId){
        Student s = null;
        try {
            String sql = "SELECT * FROM students WHERE EMAIL = ?";
            PreparedStatement ps =con.prepareStatement(sql);
            ps.setString(1,emailId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
                s = new Student();
                s.setId(rs.getInt(1));
                s.setFirst_name(rs.getString(2));
                s.setLast_name(rs.getString(3));
                s.setEmailId(rs.getString(4));
                s.setBDate(rs.getDate(5));
                s.setPhoneNo(rs.getString(6));
                s.setAddress(rs.getString(7));
                s.setEnrolment_date(rs.getDate(8));
                s.setGpa(rs.getFloat(9));
                s.setStatus(rs.getString(10));
                s.setCreated_at(rs.getTimestamp(11));
                s.setUpdated_at(rs.getTimestamp(12));
            }
        }catch (Exception e){
            System.out.println(e);
        }
        return s;

    }
}
