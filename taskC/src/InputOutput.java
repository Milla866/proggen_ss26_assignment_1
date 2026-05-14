public class InputOutput {
    private static final int  FIRST_ARGUMENT_INDEX = 0;
    public static void main(String[] args) {
        InputOutput.concatenateUserInput(args[FIRST_ARGUMENT_INDEX]);
    }

    public static void concatenateUserInput(String separator) {
        String firstLine = IO.readln().toLowerCase();
        String secondLine = IO.readln().toLowerCase();
        String thirdLine = IO.readln().toLowerCase();

        System.out.println(firstLine + separator + secondLine + separator + thirdLine);
    }
}
