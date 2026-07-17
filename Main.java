
import java.time.Year;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int namHienTai = Year.now().getValue();
        Validation validation = new Validation();
        StudentManager manager = new StudentManager();
        manager.initSampleData();
        System.out.println("====== HE THONG QUAN LY SINH VIEN ======");
        System.out.println("Vui long chon loai luu tru:");
        System.out.println("1. Luu tru Dong (ArrayList)");
        System.out.println("2. Luu tru Tinh (100 hoc sinh)");
        int storageChoice = validation.inputInt(sc, "Lua chon cua ban (1 hoac 2): ", 1, 2, false);
        if (storageChoice == 2) {
            manager.setStorageType(false);
            System.out.println("-> Da kich hoat: BO LUU TRU TINH.");
        } else {
            manager.setStorageType(true);
            System.out.println("-> Da kich hoat: BO LUU TRU DONG.");
        }
        manager.loadFromFile();
        int choice;
        do {
            System.out.println("\n================= MENU =================");
            System.out.println("1. Them sinh vien moi");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo ma (ID)");
            System.out.println("4. Cap nhat thong tin sinh vien");
            System.out.println("5. Xoa sinh vien khoi danh sach");
            System.out.println("6. Thong ke phan tram hoc luc");
            System.out.println("7. Thong ke phan tram diem GPA");
            System.out.println("8. Tim kiem sinh vien theo hoc luc");
            System.out.println("0. Luu file va Thoat chuong trinh");
            System.out.println("========================================");
            choice = validation.inputInt(sc, "Lua chon cua ban: ", 0, 8, false);
            switch (choice) {
                case 1:
                    do {
                        Student newStudent = manager.createStudent(validation, sc, namHienTai);
                        manager.addStudent(newStudent);
                    } while (validation.confirmAnswer("Ban co muon them sinh vien khong?"));
                    break;
                case 2:
                    manager.displayAll();
                    break;
                case 3:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        do {
                            int searchId = validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false);
                            manager.findStudentById(searchId);
                        } while (validation.confirmAnswer("Ban co muon tim kiem them khong?"));
                    }
                    break;
                case 4:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        System.out.println("Cap nhat thong tin sinh vien theo Ma SV.");
                        manager.menuUpdate();
                    }
                    break;
                case 5:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        manager.menuDelete();
                    }
                    break;
                case 6:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        manager.displayAbilityPercentage();
                    }
                    break;
                case 7:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        manager.displayGpaPercentage();
                    }
                    break;
                case 8:
                    if (manager.emptyList()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        do {
                            System.out.println("\n--- TIM KIEM SINH VIEN THEO HOC LUC ---");
                            String targetAbility = validation.inputString(sc, manager, "Nhap hoc luc can tim (Xuat sac, Gioi, Kha, Trung binh, Yeu, Kem): ", 20, 0, false, false, true, false);
                            manager.findStudentByAbility(targetAbility);
                        } while (validation.confirmAnswer("Ban co muon thu lai khong?"));
                    }
                    break;
                case 0:
                    manager.saveToFile();
                    System.out.println("Cam on ban da su dung chuong trinh. Tam biet!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le, vui long nhap lai!");
            }
        } while (choice != 0);

    }
}
