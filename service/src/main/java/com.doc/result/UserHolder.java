package com.doc.result;

import com.doc.entity.pojo.Student;


public class UserHolder {
    private static final ThreadLocal<Student> tl = new ThreadLocal<>();

    public static void saveUser(Student user){
        tl.set(user);
    }

    public static Student getUser(){
        return tl.get();
    }

    public static void removeUser(){
        tl.remove();
    }
}