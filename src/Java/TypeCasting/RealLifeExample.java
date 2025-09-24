package Java.TypeCasting;

public class RealLifeExample {
    int maxScore = 500;
    int userScore = 423;
    double percentage = (double) userScore / maxScore * 100.0d;

    public static void main(String[] args) {
        RealLifeExample rle = new RealLifeExample();  // create object so constructor runs
    }

    public RealLifeExample() {   // constructor name matches class name
        System.out.println("User's percentage is " + percentage);
    }
}
