package com.mycompany.giuaki;
public class Main {
    public static void main(String[] args){
        StudentManager<Student> manager =new StudentManager<>();
        manager.add(new Student("s1","Đỗ Văn A",2.6));
        manager.add(new Student("s2","Nguyễn Trần Văn B",3.5));
        manager.add(new Student("s3","Nguyễn Thị C",3.6));
        System.out.println("danh sách sinh viên ");
       for (Student s : manager.getAll()) {
            System.out.println(s);
       }
    }  
}