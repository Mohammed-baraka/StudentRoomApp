package com.example.studentroomapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "students")
public class Student {

    @PrimaryKey(autoGenerate = true)
    public int studentId;

    public String name;
    public String email;
}
