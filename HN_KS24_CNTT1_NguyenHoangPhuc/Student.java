package HN_KS24_CNTT1_NguyenHoangPhuc;

public class Student {
    private  String studentId;
    private String name;
    private double score;
    private String rank;
    
    public Student(String studentId, String name, double score, String rank){
        this.studentId = studentId;
        this.name = name;
        this.score = score;
        this.rank = rank;
        getRank();
    }

    public String getStudentId() {
        return studentId;
    }
    public String getName() {
        return name;
    }
    public double getScore(){
        return score;
    }
    public String rank(){
        return rank;
    }
    public void getRank(){
        if(score >= 8.0){
            System.out.println("Giỏi");
        }else if(score >= 6.5){
            System.out.println("Khá");
        }else if(score >= 5.0){
            System.out.println("Trung bình");
        }else{
            System.out.println("Yếu");
        }
    }
    public String toString(){
        return String.format("%-10s %-20s %-10.2f %-10s\n", studentId, name, score, rank);
    }
}
    