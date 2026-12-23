public class GradeCalculator {

    public static String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 50) {
            return "C";
        } else {
            return "D";
        }
    }
}