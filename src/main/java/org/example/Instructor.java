package org.example;
public class Instructor extends Person {
    private String instructorId;

    public Instructor(String name, String email, String instructorId) {
        super(name, email);
        this.instructorId = instructorId;
    }
    public String getInstructorId() {

        return instructorId;
    }
    public void setInstructorId(String instructorId){

        this.instructorId = instructorId;
    }
    @Override
    public String toString(){
        return "Instructor{" + "instructorId=" + instructorId + '}';
    }


}


