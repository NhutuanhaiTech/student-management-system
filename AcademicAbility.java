
public enum AcademicAbility {
    KEM("Kem"),
    YEU("Yeu"),
    TRUNG_BINH("Trung binh"),
    KHA("Kha"),
    GIOI("Gioi"),
    XUAT_SAC("Xuat sac");

    private final String value;

    AcademicAbility(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
