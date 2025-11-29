
public class Main {
    public static void main(String[] args) {
        //Ex1.run();
        // -------------Ex2
//        CoordinatesDot Coor1 = new CoordinatesDot();
//        Coor1.init(55, 53 , 64);
//        System.out.println("-Coor1-");
//        Coor1.display();
//
//        CoordinatesDot Coor2 = new CoordinatesDot(32,598,41);
//        System.out.println("Градусы: " + Coor2.getDegrees());
//        Coor2.setDegrees(23);
//        System.out.println("Градусы после изменения: " + Coor2.getDegrees());
//        System.out.println("-Coor2-");
//        Coor2.display();
//        System.out.println("Округленные градусы: " +  Coor2.roundDegrees());
//
//        CoordinatesDot Coor3 = CoordinatesDot.add(Coor1,Coor2);
//        System.out.println("-Coor3-");
//        Coor3.display();
////
//        CoordinatesDot Coor4 = new CoordinatesDot();
//        Coor4.read();
//        Coor4.display();
        // -------------Ex3
        MineCamp rudnik = new MineCamp();
        rudnik.read();
        System.out.println("Доходность рудника: " + rudnik.calculateTotalValue());
        System.out.println("Самый ценный минерал:");
        rudnik.mostValuable().display();


        // -------------Ex4




    }
}