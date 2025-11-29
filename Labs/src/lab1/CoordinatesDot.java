import java.util.Scanner;

public class CoordinatesDot {
    private float degrees;
    private float minutes;
    private float seconds;

    public CoordinatesDot(){
        this(0,0,0);
    }

    public CoordinatesDot(float _degrees, float _minutes, float _seconds){
        degrees = _degrees;
        minutes = _minutes;
        seconds = _seconds;
    }
    public void init(float _degrees, float _minutes, float _seconds){
        degrees = _degrees;
        minutes = _minutes;
        seconds = _seconds;
    }
    public void read(){
        System.out.println("Ввод значений координат: ");
        Scanner scanner = new Scanner(System.in);
        System.out.println("input degrees: ");
        degrees = scanner.nextFloat();
        System.out.println("input minutes: ");
        minutes = scanner.nextFloat();
        System.out.println("input seconds: ");
        seconds = scanner.nextFloat();
    }
    public void display(){
        System.out.println("Degrees: "+ degrees);
        System.out.println("Minutes: "+ minutes);
        System.out.println("Seconds: "+ seconds);
        System.out.println("------------------------------");
    }
    public int roundDegrees(){
        float RoundedDegrees =(float) (degrees + minutes / 60.0 + seconds / 3600.0);
        return(int) Math.round(RoundedDegrees);
    }
    public static CoordinatesDot add(CoordinatesDot one, CoordinatesDot two){
        float TotalDegrees= one.degrees + two.degrees;
        float TotalMinutes = one.minutes + two.minutes;
        float TotalSeconds = one.seconds + two.seconds;
        return new CoordinatesDot(TotalDegrees,TotalMinutes, TotalSeconds);
    }
    public void setDegrees(float _degrees){
        degrees = _degrees;
    }
    public float getDegrees() {
        return degrees;
    }
}
