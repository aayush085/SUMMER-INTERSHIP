public class command {
    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println(" hello mudit motuuu...... < name>  <AGE>");
        }
    String name = args[0];
      int age = Integer.parseInt(args[1]);
        System.out.println(" hello " + "  ! you are motu.. " + age+ " year old");

    }
}
