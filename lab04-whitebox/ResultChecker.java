public class ResultChecker {
    public static String getResult(int marks, int attendance) {
        if (attendance < 75) {
            return "Not Eligible";
        } else if (marks >= 80) {
            return "Distinction";
        } else if (marks >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java ResultChecker.java <marks> <attendance>");
            return;
        }
        int marks = Integer.parseInt(args[0]);
        int attendance = Integer.parseInt(args[1]);
        System.out.println(getResult(marks, attendance));
    }
}
