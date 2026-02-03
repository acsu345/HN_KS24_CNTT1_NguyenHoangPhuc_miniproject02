package HN_KS24_CNTT1_NguyenHoangPhuc;

public class StudentManager {
    private Student[] students;
    private int count;

    public StudentManager(int size) {
        students = new Student[size];
        count = 0;
    }

    public boolean addStudent (Student s){
        if(count == students.length) return false;
        students[count++] = s;
        return true;
    }

    public void displayAll(){
        if(count == 0){
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-10s %-20s %-10s %-10s\n", "Mã SV", "Họ tên", "Điểm", "Xếp loại");
        for(int i = 0; i < count; i++){
            System.out.println(students[i].toString());
        }
    }
}
