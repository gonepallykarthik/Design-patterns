package Creational.Builder;

public class Student {
    
    private String name;
    private int rollNo;
    private String schoolName;
    private int studentId;

    private Student(StudentBuilder studentBuilder){
        this.name = studentBuilder.getName();
        this.rollNo = studentBuilder.getRollNo();
        this.schoolName = studentBuilder.getSchoolName();
        this.studentId = studentBuilder.getStudentId();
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
    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    // Student Builder 
    public static class StudentBuilder {
        
        private String name;
        private int rollNo;
        private String schoolName;
        private int studentId;

        public StudentBuilder setName(String name) {
            this.name = name;
            return this;
        }
        public StudentBuilder setRollNo(int rollNo) {
            this.rollNo = rollNo;
            return this;
        }
        public StudentBuilder setSchoolName(String schoolName) {
            this.schoolName = schoolName;
            return this;
        }
        public StudentBuilder setStudentId(int studentId) {
            this.studentId = studentId;
            return this;
        } 

        public String getName() {
            return name;
        }
        public int getRollNo() {
            return rollNo;
        }
        public String getSchoolName() {
            return schoolName;
        }
        public int getStudentId() {
            return studentId;
        }

        public boolean validateSchema() {
            // validate schema before creating a student Object
            return true;
        }
        
        public Student build() {
            return new Student(this);
        }
    }
}
