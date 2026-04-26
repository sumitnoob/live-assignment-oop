public class IT24045 {
    //Main Class
    public static void main(String[] args) {
        //Command Line Input
        for(int i = 0; i < args.length; i++) {
            Vehicle v2 = new Vehicle(args[i], args[++i]);
            v2.Drive();
        }
    }
}