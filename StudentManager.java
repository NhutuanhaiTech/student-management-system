
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class StudentManager {

    private final String FILE_NAME = "student.txt";
    private final Scanner sc = new Scanner(System.in);
    private final Validation validation = new Validation();
    private boolean isDynamic = true;
    //khởi tạo mảng tĩnh và danh sách động
    //fix
    private List<Student> dynamicList = new ArrayList<>();
    private Student[] staticArray = new Student[100];
    private int staticCount = 0;

    public void setStorageType(boolean isDynamic) {
        this.isDynamic = isDynamic;
    }

    public void initSampleData() {
        Student s1 = new Student("Nguyen Van A", "01/01/2004", "Ha Noi", 170.5, 65.0, "SV001SV001", "DH Bach Khoa", 2022, 7.6);
        Student s2 = new Student("Tran Thi B", "15/05/2004", "Da Nang", 160.0, 48.5, "SV002SV001", "DH Quoc Gia", 2022, 8.2);
        Student s3 = new Student("Le Van C", "20/10/2003", "HCM", 175.2, 70.0, "SV003SV001", "DH Kinh Te", 2021, 6.8);
        Student s4 = new Student("Pham Minh D", "12/12/2004", "Hai Phong", 168.0, 58.0, "SV004SV001", "DH Bach Khoa", 2022, 8.9);
        Student s5 = new Student("Hoang Ngoc E", "05/08/2005", "Can Tho", 155.5, 45.0, "SV005SV001", "DH Can Tho", 2023, 8.8);
        dynamicList.add(s1);
        dynamicList.add(s2);
        dynamicList.add(s3);
        dynamicList.add(s4);
        dynamicList.add(s5);
        staticArray[staticCount++] = s1;
        staticArray[staticCount++] = s2;
        staticArray[staticCount++] = s3;
        staticArray[staticCount++] = s4;
        staticArray[staticCount++] = s5;
        System.out.println("  He thong da nap san du lieu mau thanh cong!");
    }

    public boolean validCodeStudent(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        String cleanId = id.trim();
        if (isDynamic) {
            for (Student s : dynamicList) {
                if (s != null && s.getstudentCode().trim().equalsIgnoreCase(cleanId)) {
                    return false;
                }
            }
        } else {
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null && staticArray[i].getstudentCode().trim().equalsIgnoreCase(cleanId)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean emptyList() {
        if (isDynamic) {
            return dynamicList.isEmpty();
        } else {
            return staticCount == 0;
        }
    }

    public Student findIdStudent(int id) {
        if (id <= 0) {
            return null;
        }
        if (isDynamic) {
            for (Student s : dynamicList) {
                if (s != null && s.getId() == id) {
                    return s;
                }
            }
        } else {
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null && staticArray[i].getId() == id) {
                    return staticArray[i];
                }
            }
        }
        return null;
    }

    public void menuMiniUpdate() {
        int choice;
        do {
            System.out.println("\n================ MENU UPDATE ================");
            System.out.println("0. Update ma sinh vien");
            System.out.println("1. Update ten");
            System.out.println("2. Update dia chi");
            System.out.println("3. Update ngay sinh");
            System.out.println("4. Update chieu cao");
            System.out.println("5. Update can nang");
            System.out.println("6. Update truong hoc");
            System.out.println("7. Update nam hoc");
            System.out.println("8. Update GPA");
            System.out.println("9. Thoat chuong trinh");
            System.out.println("=============================================");
            choice = validation.inputInt(sc, "Nhap lua chon cua ban: ", 0, 9, false);
            switch (choice) {
                case 0:
                    do {
                        updateStudentCodeById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 1:
                    do {
                        updateStudentNameById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 2:
                    do {
                        updateStudentAddressById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 3:
                    do {
                        updateStudentDateOfBirthById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 4:
                    do {
                        updateStudentHeightById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 5:
                    do {
                        updateStudentWeightById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 6:
                    do {
                        updateStudentSchooltById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 7:
                    do {
                        updateStudentYearById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 8:
                    do {
                        updateStudentGPAById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
                    } while (validation.confirmAnswer("Ban co muon cap nhat them khong?"));

                    break;
                case 9:
                    return;

                default:
                    System.out.println("Lua chon khong hop le, vui long nhap lai!");
            }
        } while (choice != 0);
    }

    public void menuUpdate() {
        System.out.println("====== HE THONG CAP NHAT THONG TIN SINH VIEN ======");
        System.out.println("Vui long chon loai cap nhat:");
        System.out.println("1. Cap nhat lai toan bo thong tin cua 1 sinh vien theo ID");
        System.out.println("2. Cap nhat lai mot thong tin cua 1 sinh vien theo ID");
        System.out.println("0. Quay lai");
        int updateChoice = validation.inputInt(sc, "Lua chon cua ban (1 hoac 2): ", 0, 2, false);
        if (updateChoice == 1) {
            do {
                updateStudentById(validation.inputInt(sc, "Nhap ma sinh vien can tim: ", 1, Integer.MAX_VALUE, false));
            } while (validation.confirmAnswer("Ban co muon cap nhat them sinh vien khac khong?"));
        } else if (updateChoice == 2) {
            menuMiniUpdate();
        } else {
            return;
        }
    }

    public void menuDelete() {
        System.out.println("====== HE THONG XOA THONG TIN SINH VIEN ======");
        System.out.println("Vui long chon loai xoa:");
        System.out.println("1. Xoa toan bo sinh vien trong danh sach");
        System.out.println("2. Xoa mot sinh vien theo ID");
        System.out.println("0. Quay lai");
        int deleteChoice = validation.inputInt(sc, "Lua chon cua ban (1 hoac 2): ", 0, 2, false);
        if (deleteChoice == 2) {
            displayAll();
            deleteStudentById(sc, validation, validation.inputInt(sc, "Nhap ID sinh vien can xoa: ", 1, Integer.MAX_VALUE, false));
        } else if (deleteChoice == 1) {
            displayAll();
            clearAll(validation.confirmAnswer("Ban co chac chan muon xoa toan bo sinh vien khong?"));
        } else {
            return;
        }
    }

    public void updateStudentNameById(int searchId) {
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            String name = validation.inputString(sc, this, "Nhap ten sinh vien moi: ", Person.MAX_LENGTH_NAME, Person.MIN_LENGTH_NAME, false, false, true, false);
            target.setName(name);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + target.getName() + "] da duoc cap nhat thanh [" + name + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentCodeById(int searchId) {
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            String oldId = target.getstudentCode();
            String id = validation.inputString(sc, this, "Nhap ma sinh vien moi: ", Student.MAX_LENGTH_ID, 0, true, true, false, false);
            target.setstudentCode(id);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldId + "] da duoc cap nhat thanh [" + id + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentAddressById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            String oldAddress = target.getAddress();
            String address = validation.inputString(sc, this, "Nhap dia chi moi: ", Person.MAX_LENGTH_ADDRESS, Person.MIN_LENGTH_ADDRESS, false, false, false, false);
            target.setAddress(address);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldAddress + "] da duoc cap nhat thanh [" + address + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentHeightById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {

            double oldHeight = target.getHeight();
            double height = validation.inputDouble(sc, "Nhap chieu cao moi: ", 0, Double.MAX_VALUE, false);
            target.setHeight(height);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldHeight + "] da duoc cap nhat thanh [" + height + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentWeightById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            double oldWeight = target.getWeight();
            double weight = validation.inputDouble(sc, "Nhap can nang moi: ", 0, Double.MAX_VALUE, false);
            target.setWeight(weight);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldWeight + "] da duoc cap nhat thanh [" + weight + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentSchooltById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            String oldSchool = target.getSchool();
            String school = validation.inputString(sc, this, "Nhap ten truong moi: ", Student.MAX_LENGTH_SCHOOL, Student.MIN_LENGTH_SCHOOL, false, false, false, false);
            target.setSchool(school);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldSchool + "] da duoc cap nhat thanh [" + school + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentYearById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            int oldYear = target.getStartYear();
            int year = validation.inputInt(sc, "Nhap nam nhap hoc moi: ", Student.MIN_YEAR_SCHOOL, Student.MAX_YEAR_SCHOOL, false);
            target.setStartYear(year);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldYear + "] da duoc cap nhat thanh [" + year + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentGPAById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            double oldGpa = target.getGpa();
            double gpa = validation.inputDouble(sc, "Nhap diem trung binh moi: ", 0, 10, false);
            target.setGpa(gpa);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldGpa + "] da duoc cap nhat thanh [" + gpa + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentDateOfBirthById(int searchId) {
        //Validation validation = new Validation();
        //String searchId = validation.inputString(sc, this, "Nhap ma sinh vien can tim: ", 10, false, false, false);
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            String oldDob = target.getDob();
            String dob = validation.inputBirthDate(sc, false).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            target.setDob(dob);
            System.out.println("");
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("[" + oldDob + "] da duoc cap nhat thanh [" + dob + "].");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public void updateStudentById(int searchId) {
        System.out.println("\n--- CAP NHAT THONG TIN SINH VIEN ---");
        Student target = findIdStudent(searchId);
        findStudentById(searchId);
        if (target == null) {
            System.out.println("Vui long thu lai.");
        } else {
            //student code
            String newStudentCode = validation.inputString(sc, this, "Nhap ma sinh vien (Go \"skip\" de bo qua): ", Student.MAX_LENGTH_ID, 0, true, true, false, true);
            if (newStudentCode == null) {
                System.out.println("-Ma sinh vien khong duoc cap nhat.");
            } else {
                target.setstudentCode(newStudentCode);
            }
            //student name
            String newName = validation.inputString(sc, this, "Nhap ten sinh vien (Go \"skip\" de bo qua): ", Person.MAX_LENGTH_NAME, Person.MIN_LENGTH_NAME, false, false, true, true);
            if (newName == null) {
                System.out.println("-Ten sinh vien khong duoc cap nhat.");
            } else {
                target.setName(newName);
            }
            //student dob
            LocalDate localDateInput = validation.inputBirthDate(sc, true);
            if (localDateInput == null) {
                System.out.println("-Ngay sinh giu nguyen, khong cap nhat.");
            } else {
                String newDob = localDateInput.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                target.setDob(newDob);
            }
            //student address
            String newAddress = validation.inputString(sc, this, "Nhap dia chi (Go \"skip\" de bo qua): ", Person.MAX_LENGTH_ADDRESS, Person.MIN_LENGTH_ADDRESS, false, false, false, true);
            if (newAddress == null) {
                System.out.println("-Dia chi khong duoc cap nhat.");
            } else {
                target.setAddress(newAddress);
            }
            //student school
            String newSchool = validation.inputString(sc, this, "Nhap ten truong (Go \"skip\" de bo qua): ", Student.MAX_LENGTH_SCHOOL, Student.MIN_LENGTH_SCHOOL, false, false, false, true);
            if (newSchool == null) {
                System.out.println("-Ten truong khong duoc cap nhat.");
            } else {
                target.setSchool(newSchool);
            }
            //student height
            Double newHeight = validation.inputDouble(sc, "Nhap chieu cao (Go \"skip\" de bo qua): ", Person.MIN_HEIGHT, Person.MAX_HEIGHT, true);
            if (newHeight == null) {
                System.out.println("-Chieu cao khong duoc cap nhat.");
            } else {
                target.setHeight(newHeight);

            }
            //student weight
            Double newWeight = validation.inputDouble(sc, "Nhap can nang (Go \"skip\" de bo qua): ", Person.MIN_WEIGHT, Person.MAX_WEIGHT, true);
            if (newWeight == null) {
                System.out.println("-Can nang khong duoc cap nhat.");
            } else {
                target.setWeight(newWeight);

            }//student start year
            int newStartYear = validation.inputInt(sc, "Nhap nam nhap hoc (Go \"skip\" de bo qua): ", Student.MIN_YEAR_SCHOOL, Student.MAX_YEAR_SCHOOL, true);
            if (newStartYear == -1) {
                System.out.println("-Nam nhap hoc khong duoc cap nhat.");
            } else {
                target.setStartYear(newStartYear);

            }
            //student gpa
            Double newGpa = validation.inputDouble(sc, "Nhap diem GPA (Go \"skip\" de bo qua): ", Student.MIN_GPA, Student.MAX_GPA, true);
            if (newGpa == null) {
                System.out.println("-Diem GPA khong duoc cap nhat.");
            } else {
                target.setGpa(newGpa);
            }
            System.out.println("-Cap nhat thong tin sinh vien thanh cong!");
            System.out.println("Thong tin sau khi cap nhat:");
            System.out.println(target);
            System.out.println("");
            System.out.println("Danh sach sinh vien sau khi cap nhat:");
            displayAll();
        }
    }

    public Student createStudent(Validation validation, Scanner sc, int namHienTai) {

        System.out.println("--- NHAP THONG TIN SINH VIEN ---");
        String id = validation.inputString(sc, this, "Nhap ma sinh vien: ", Student.MAX_LENGTH_ID, 0, true, true, false, false);
        String name = validation.inputString(sc, this, "Nhap ten sinh vien: ", Person.MAX_LENGTH_NAME, Person.MIN_LENGTH_NAME, false, false, true, false);
        String dob = validation.inputBirthDate(sc, false).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String address = validation.inputString(sc, this, "Nhap dia chi: ", Person.MAX_LENGTH_ADDRESS, Person.MIN_LENGTH_ADDRESS, false, false, false, false);
        double height = validation.inputDouble(sc, "Nhap chieu cao: ", Person.MIN_HEIGHT, Person.MAX_HEIGHT, false);
        double weight = validation.inputDouble(sc, "Nhap can nang: ", Person.MIN_WEIGHT, Person.MAX_WEIGHT, false);
        String school = validation.inputString(sc, this, "Nhap ten truong: ", Student.MAX_LENGTH_SCHOOL, Student.MIN_LENGTH_SCHOOL, false, false, false, false);
        int year = validation.inputInt(sc, "Nhap nam nhap hoc: ", Student.MIN_YEAR_SCHOOL, Student.MAX_YEAR_SCHOOL, false);
        double gpa = validation.inputDouble(sc, "Nhap diem GPA: ", Student.MIN_GPA, Student.MAX_GPA, false);
        Student newStudent = new Student(name, dob, address, height, weight, id, school, year, gpa);
        return newStudent;

    }

    public void findStudentById(int id) {
        if (id < 0) {
            System.out.println("Loi: Tu khoa tim kiem khong hop le!");
            return;
        }
        boolean foundExact = false;
        if (isDynamic) {
            for (Student s : dynamicList) {
                if (s != null) {
                    int currentId = s.getId();
                    if (currentId == id) {
                        System.out.println("\n  Da tim thay chinh xac sinh vien:");
                        System.out.println(s);
                        foundExact = true;
                        break;
                    }
                }
            }
        } else {
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null) {
                    int currentId = staticArray[i].getId();
                    if (currentId == id) {
                        System.out.println("\n  Da tim thay chinh xac sinh vien:");
                        System.out.println(staticArray[i]);
                        foundExact = true;
                        break;
                    }
                }
            }
        }
        if (!foundExact) {
            System.out.println("  Khong tim thay bat ky sinh vien nao khop voi tu khoa [" + id + "].");
        }
    }

    public void addStudent(Student s) {
        if (isDynamic) {
            dynamicList.add(s);
            System.out.println(" Da them sinh vien thanh cong!");
            System.out.format(
                    "%-1s | %-12s| %-10s | %-10s | %-5s | %-5s | %-10s | %-10s | %-4s | %-4s | %s\n",
                    "ID", "Ho va Ten", "Ngay Sinh", "Dia Chi", "Cao", "Nang", "Ma SV", "Truong", "Nam", "GPA", "Hoc Luc"
            );
            System.out.println(s);
        } else {
            if (staticCount >= staticArray.length) {
                System.out.println("  Loi: Bo luu tru tinh da day (toi da 100 nguoi)!");
                return;
            }
            staticArray[staticCount] = s;
            staticCount++;
            System.out.println(" Da them sinh vien thanh cong!");
            System.out.format(
                    "%-1s | %-12s| %-10s | %-10s | %-5s | %-5s | %-10s | %-10s | %-4s | %-4s | %s\n",
                    "ID", "Ho va Ten", "Ngay Sinh", "Dia Chi", "Cao", "Nang", "Ma SV", "Truong", "Nam", "GPA", "Hoc Luc"
            );
            System.out.println(s);
        }
        System.out.println("Danh sach sinh vien sau khi vua duoc them:");
        displayAll();
    }

    public void displayAll() {
        if (isDynamic) {
            if (dynamicList.isEmpty()) {
                System.out.println("Danh sach trong!");
                return;
            }
            System.out.println("Tong so sinh vien hien co: " + dynamicList.size());
            System.out.println("\n--- DANH SACH (BO LUU TRU DONG) ---");
            System.out.format(
                    "%-1s | %-12s| %-10s | %-10s | %-5s | %-5s | %-10s | %-10s | %-4s | %-4s | %s\n",
                    "ID", "Ho va Ten", "Ngay Sinh", "Dia Chi", "Cao", "Nang", "Ma SV", "Truong", "Nam", "GPA", "Hoc Luc"
            );
            for (Student s : dynamicList) {
                System.out.println(s);
            }
        } else {
            if (staticCount == 0) {
                System.out.println("Danh sach trong!");
                return;
            }
            System.out.println("Tong so sinh vien hien co: " + staticCount);
            System.out.println("\n--- DANH SACH (BO LUU TRU TINH) ---");
            System.out.format(
                    "%-1s| %-12s| %-10s | %-10s | %-5s | %-5s | %-10s | %-10s | %-4s | %-4s | %s\n",
                    "ID", "Ho va Ten", "Ngay Sinh", "Dia Chi", "Cao", "Nang", "Ma SV", "Truong", "Nam", "GPA", "Hoc Luc"
            );
            for (int i = 0; i < staticCount; i++) {
                System.out.println(staticArray[i]);
            }
        }
    }

    public void clearAll(boolean confirm) {
        if (isDynamic) {
            if (dynamicList.isEmpty()) {
                System.out.println("Danh sach trong!");
                return;
            }
        } else {
            if (staticCount == 0) {
                System.out.println("Danh sach trong!");
                return;
            }
        }
        if (confirm) {
            if (isDynamic) {
                dynamicList.clear();
            } else {
                for (int i = 0; i < staticCount; i++) {
                    staticArray[i] = null;
                }
                staticCount = 0;
            }
            System.out.println("  Da xoa sach toan bo sinh vien!");
        } else {
            System.out.println("  Da huy thao tac xoa. Sinh vien van an toan!");
            return;
        }
    }

    public void deleteStudentById(Scanner sc, Validation validation, int id) {
        if (id == 0) {
            System.out.println("Loi: Ma SV khong hop le!");
            return;
        }
        int indexToDelete = -1;
        Student studentToDelete = null;
        do {
            if (isDynamic) {
                for (int i = 0; i < dynamicList.size(); i++) {
                    if (dynamicList.get(i) != null && dynamicList.get(i).getId() == id) {
                        indexToDelete = i;
                        studentToDelete = dynamicList.get(i);
                        break;
                    }
                }
            } else {
                for (int i = 0; i < staticCount; i++) {
                    if (staticArray[i] != null && staticArray[i].getId() == id) {
                        indexToDelete = i;
                        studentToDelete = staticArray[i];
                        break;
                    }
                }
            }

            if (indexToDelete == -1) {
                System.out.println("Khong tim thay sinh vien co Ma SV [" + id + "] de xoa!");
                continue;
            }
            System.out.println("\n Da tim thay sinh vien can xoa:");
            System.out.println(studentToDelete);
            System.out.println("------------------------------------");
            boolean deleteStudent = validation.confirmAnswer("Ban co chac chan muon xoa sinh vien nay khong?");
            if (deleteStudent) {
                if (isDynamic) {
                    dynamicList.remove(indexToDelete);
                } else {
                    for (int i = indexToDelete; i < staticCount - 1; i++) {
                        staticArray[i] = staticArray[i + 1];
                    }
                    staticArray[staticCount - 1] = null;
                    staticCount--;
                }
                System.out.println(" Da xoa sinh vien co Ma SV [" + id + "] thanh cong!");
                System.out.println("Danh sach sinh vien sau khi xoa:");
                displayAll();
            } else {
                System.out.println(" Da huy thao tac xoa. Sinh vien van an toan!");
            }
        } while (validation.confirmAnswer("Ban co muon tiep tuc xoa them sinh vien khong?"));
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            if (isDynamic) {
                for (Student s : dynamicList) {
                    writer.println(studentToLine(s));
                }
            } else {
                for (int i = 0; i < staticCount; i++) {
                    writer.println(studentToLine(staticArray[i]));
                }
            }
            System.out.println("  Da luu du lieu an toan!");
        } catch (IOException e) {
            System.out.println("  Loi luu file: " + e.getMessage());
        }
    }

    private String studentToLine(Student s) {
        return s.getId() + "|" + s.getName() + "|" + s.getDob() + "|" + s.getAddress() + "|"
                + s.getHeight() + "|" + s.getWeight() + "|" + s.getstudentCode() + "|"
                + s.getSchool() + "|" + s.getStartYear() + "|" + s.getGpa();
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        if (isDynamic) {
            dynamicList.clear();
        } else {
            staticCount = 0;
        }
        int maxIdInFile = 0;
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split("\\|");
                if (data.length == 10) {
                    int id = Integer.parseInt(data[0]);
                    Student s = new Student(id, data[1], data[2], data[3],
                            Double.parseDouble(data[4]), Double.parseDouble(data[5]),
                            data[6], data[7], Integer.parseInt(data[8]), Double.parseDouble(data[9]));
                    if (id > maxIdInFile) {
                        maxIdInFile = id;
                    }

                    if (isDynamic) {
                        dynamicList.add(s);
                    } else {
                        if (staticCount < staticArray.length) {
                            staticArray[staticCount] = s;
                            staticCount++;
                        }
                    }
                }
            }
            Person.setNextId(maxIdInFile + 1);
            int total = isDynamic ? dynamicList.size() : staticCount;
            System.out.println("  Da nap thanh cong " + total + " sinh vien tu file.");
        } catch (Exception e) {
            System.out.println("  Loi nap file: " + e.getMessage());
        }
    }

    public void displayAbilityPercentage() {
        int total = isDynamic ? dynamicList.size() : staticCount;
        if (total == 0) {
            System.out.println("Danh sach trong! Khong the thong ke.");
            return;
        }

        Map<String, Integer> countMap = new HashMap<>();
        if (isDynamic) {
            for (Student s : dynamicList) {
                if (s != null) {
                    String ability = s.getAbility().getValue();
                    countMap.put(ability, countMap.getOrDefault(ability, 0) + 1);
                }
            }
        } else {
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null) {
                    String ability = staticArray[i].getAbility().getValue();
                    countMap.put(ability, countMap.getOrDefault(ability, 0) + 1);
                }
            }
        }
        System.out.println("\n--- THONG KE PHAN TRAM HOC LUC ---");
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            double percentage = (double) entry.getValue() / total * 100;
            System.out.printf("Hoc luc: %-15s | So luong: %-3d | Ty le: %.1f%%\n",
                    entry.getKey(), entry.getValue(), percentage);
        }
    }

    public void displayGpaPercentage() {
        int total = isDynamic ? dynamicList.size() : staticCount;
        if (total == 0) {
            System.out.println("Danh sach trong! Khong the thong ke.");
            return;
        }
        Map<Double, Integer> gpaMap = new HashMap<>();

        if (isDynamic) {
            for (Student s : dynamicList) {
                if (s != null) {
                    double gpa = s.getGpa();
                    gpaMap.put(gpa, gpaMap.getOrDefault(gpa, 0) + 1);
                }
            }
        } else {
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null) {
                    double gpa = staticArray[i].getGpa();
                    gpaMap.put(gpa, gpaMap.getOrDefault(gpa, 0) + 1);
                }
            }
        }

        System.out.println("\n--- THONG KE PHAN TRAM DIEM TRUNG BINH (GPA) ---");
        for (Map.Entry<Double, Integer> entry : gpaMap.entrySet()) {
            double percentage = (double) entry.getValue() / total * 100;
            System.out.printf("Diem GPA: %-4.1f | So luong: %-3d | Ty le: %.1f%%\n",
                    entry.getKey(), entry.getValue(), percentage);
        }
    }

    public void findStudentByAbility(String abilitySearch) {
        if (abilitySearch == null || abilitySearch.trim().isEmpty()) {
            System.out.println("Hoc luc tim kiem khong hop le!");
            return;
        }

        String cleanSearch = abilitySearch.trim().toLowerCase();
        boolean hasResult = false;

        System.out.println("\n--- DANH SACH SINH VIEN CO HOC LUC [" + abilitySearch + "] ---");

        if (isDynamic) {
            if (dynamicList.isEmpty()) {
                System.out.println("Danh sach trong!");
                return;
            }
            for (Student s : dynamicList) {
                if (s != null && s.getAbility().getValue().trim().toLowerCase().contains(cleanSearch)) {
                    System.out.println(s);
                    hasResult = true;
                }
            }
        } else {
            if (staticCount == 0) {
                System.out.println("Danh sach trong!");
                return;
            }
            for (int i = 0; i < staticCount; i++) {
                if (staticArray[i] != null && staticArray[i].getAbility().getValue().trim().toLowerCase().contains(cleanSearch)) {
                    System.out.println(staticArray[i]);
                    hasResult = true;
                }
            }
        }

        if (!hasResult) {
            System.out.println("Khong tim thay sinh vien nao co hoc luc hop voi tu khoa [" + abilitySearch + "].");
        }
    }
}
