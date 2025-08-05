public class EmployeeUtils {
    public static boolean validateID(String id) {
        if (id.length() != 5) return false;
        for (char c : id.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}
