package HN_KS24_CNTT1_NguyenHoangPhuc;
import java.util.Scanner;

import HN_KS24_CNTT1_NguyenHoangPhuc.StudentManager;

public class MainApp {
      static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        StudentManager manager = new StudentManager(100); 
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát chương trình");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhập số lượng sinh viên cần thêm:");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for(int i = 0; i < n; i++){
                        System.out.print("Nhập mã sinh viên:");
                        String studentId = sc.nextLine();
                        System.out.print("Nhập tên sinh viên:");
                        String name = sc.nextLine();
                        System.out.print("Nhập điểm sinh viên:");
                        double score = sc.nextDouble();
                        sc.nextLine();

                        Student s = new Student(studentId, name, score, "");
                        if(manager.addStudent(s)){
                            System.out.println("Thêm sinh viên thành công!");
                        }else{
                            System.out.println("Thêm sinh viên thất bại!");

                    }
                    break;
                }
                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    break;

                case 4:
                    break;

                case 5:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 9);
    }
}
