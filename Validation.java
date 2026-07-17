
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validation {

    public boolean confirmAnswer(String message) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print(message + " (Y/N): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            }
            if (input.equals("n")) {
                return false;
            }
            System.out.println("Lua chon khong hop le! Vui long chi nhap Y/y hoac N/n.\n");
        }
    }

    public int inputInt(Scanner sc, String prompt, int min, int max, boolean skipForUpdate) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (skipForUpdate && input.equalsIgnoreCase("skip")) {
                return -1;
            }
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Loi: Gia tri phai nam trong khoang tu " + min + " den " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap mot so nguyen hop le!");
            }
        }
    }

    public Double inputDouble(Scanner sc, String prompt, double min, double max, boolean skipForUpdate) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (skipForUpdate && input.equalsIgnoreCase("skip")) {
                return null;
            }
            try {
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Loi: Gia tri phai tu " + min + " den " + max);
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so!");
            }
        }
    }

    public LocalDate inputBirthDate(Scanner sc, boolean skipForUpdate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            if (skipForUpdate) {
                System.out.print("Nhap ngay sinh (dd/MM/yyyy) (Go \"skip\" de bo qua): ");
            } else {
                System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
            }
            String dateStr = sc.nextLine().trim();
            if (skipForUpdate && dateStr.equalsIgnoreCase("skip")) {
                return null;
            }
            try {
                LocalDate birthDate = LocalDate.parse(dateStr, formatter);
                if (birthDate.getYear() > Student.MIN_YEAR_SCHOOL && birthDate.isBefore(LocalDate.now())) {
                    return birthDate;
                }
                System.out.println("Loi: Ngay sinh phai sau nam " + Student.MIN_YEAR_SCHOOL + " va truoc hom nay.");

            } catch (DateTimeParseException e) {
                System.out.println("Loi: Sai dinh dang ngay (Vi du: 20/08/2002).");
            }
        }
    }

    public String inputString(Scanner sc, StudentManager manager, String prompt, int maxLength, int minLength, boolean exactLength, boolean isID, boolean isAlphabet, boolean skipForUpdate) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (skipForUpdate && input.trim().equalsIgnoreCase("skip")) {
                return null;
            }
            if (input.isEmpty()) {
                System.out.println("Khong duoc bo trong!");
                continue;
            }
            if (isID) {
                if (input.contains(" ")) {
                    System.out.println(" Ma sinh vien khong duoc chua khoang trang!");
                    continue;
                }
                if (manager.validCodeStudent(input) == false) {
                    System.out.println(" Ma sinh vien: [" + input + "] da ton tai, vui long nhap id khac!");
                    continue;
                }
            }
            if (isAlphabet) {
                String regex = "^[a-zA-Z\\s]+$";
                if (!input.matches(regex)) {
                    System.out.println("Ten chi duoc phep chua chu cai va khoang trang, khong duoc chua so hoac ky tu dac biet!");
                    continue;
                }
            }
            if (exactLength) {
                if (input.length() == maxLength) {
                    return input;
                }
                int leftChar = maxLength - input.length();
                System.out.println("Loi: Phai nhap dung " + maxLength + " ky tu!");
                if (leftChar > 0) {
                    System.out.println("Ban con thieu " + leftChar + " ky tu!");
                } else {
                    System.out.println("Ban da nhap thua " + (leftChar * -1) + " ky tu!");
                }
            } else {
                if (input.length() > minLength && input.length() <= maxLength) {
                    return input;
                }
                System.out.println("Loi: Khong duoc qua " + maxLength + " ky tu!");
            }
        }
    }
}
