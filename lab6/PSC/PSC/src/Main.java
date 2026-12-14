public class Main {

    // (c) Joachim Parrow 2023

    public static void main(String[] args) {

        new Start("localhost", 31324);
        System.out.println(System.getProperty("java.class.path"));
        System.out.println(System.getProperty("user.dir"));
        System.out.println(
        PieceImages.class.getResource("/Pieces/BB.png"));

    }

}
