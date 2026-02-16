package Creational.Prototype;

public class Student implements Prototype {
    
    // Attributes of Student class 
    private String name;
    private int rollNo;
    private String schoolName;
    private String skinColor;

    public Student(String name, int rollNo, String schoolName, String skinColor) {
        this.name = name;
        this.rollNo = rollNo;
        this.schoolName = schoolName;
        this.skinColor = skinColor;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public String getSchoolName() {
        return schoolName;
    }
    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }
    public String getSkinColor() {
        return skinColor;
    }
    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }


    @Override
    public Prototype cloneObj() {
        return new Student(this.name, this.rollNo, this.schoolName, this.skinColor);
    }
    
    
}
