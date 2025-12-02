class Oblig1 {
    public static void main(String[] args) throws IllegalStepOutOfBoundsException {
        TestCode testCode = new TestCode();
        switch (args.length > 0 ? args[0] : "") {
            case "1":
                System.out.println("\nProgram 1 -- RUNNING");
                testCode.runProgram1();
                return;
            case "2":
                System.out.println("\nProgram 2 -- RUNNING");
                testCode.runProgram2();
                return;
            case "3":
                System.out.println("\nProgram 3 -- RUNNING");
                testCode.runProgram3();
                return;
            case "4": //we want an exception without program crashing
                System.out.println("\nProgram 4 -- RUNNING");
                try {
                    testCode.runProgram4();  
                } catch (Exception error) {
                    System.out.println("Error caught as expected:\n");
                    error.printStackTrace();
                    return;
                }
                System.out.println("Program did not crash when it should have! Your code has an error.");
                return;
            case "5":
                System.out.println("\nProgram 5 -- RUNNING");
                testCode.runProgram5();
                return;
            case "6":
                System.out.println("\nProgram 6 -- RUNNING");
                testCode.runProgram6();
                return;
            case "7":
                System.out.println("\nProgram 7 -- RUNNING");
                testCode.runProgram7();
                return;
            case "all":
                testCode.runAll();
                return;
            default:
                System.out.println("USAGE: java Oblig1 1|2|...|7|all");
                return;
        }
    }
}