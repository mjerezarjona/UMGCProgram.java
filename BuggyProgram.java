public class BuggyProgram {

    // Method 1: Fixed inverted grading thresholds
    public static String getGrade(int score) {
        if (score > 90) {
            return "Exceeds";
        } else {
            if (score > 80) {
                return "Meets";
            } else {
                return "Does Not Meet";
            }
        }
    }

    // Method 2: Fixed sum initialization (0 instead of 1) and array boundary loop (< instead of <=)
    public static int sumEvenNumbers(int[] values) {
        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] % 2 == 0) {
                sum += values[i];
            }
        }

        return sum;
    }

    // Method 3: Standard inclusive range sum (handles cases where start <= end)
    public static int sumRange(int start, int end) {
        int sum = 0;

        for (int i = start; i <= end; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args ){
        System.out.println("Test the program using the JUnit tests");
    }
    
}
