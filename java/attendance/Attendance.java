public class Attendance  {
         public static double percentage(int attended, int total) {
        // CHANGED: Added validation
        if (total == 0 || total < attended) 
        {
            System.out.println("Total cannot be zero or less than attended.");
            return 0.0;
        }

        // CHANGED: Cast attended to double to prevent integer division
        return ((double) attended / total) * 100.0;
}

    public static void main(String[] args) {
        System.out.println("Attendance: " + percentage(18, 20) + "%");
    }
}

