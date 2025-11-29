import java.util.Scanner;

public class Mineral {
    private String name;
    private float weight;
    private float price;

    public Mineral() {
    }

    public Mineral(String _name ,float _weight, float _price){
        name = _name;
        weight = _weight;
        price = _price;
    }
    public void init (String _name,float _weight, float _price){
        name = _name;
        weight = _weight;
        price = _price;
    }

    public void display(){
        System.out.println("Информация по минералу " + name);
        System.out.println("Вес: " + weight);
        System.out.println("Цена: " + price);
    }

    public Mineral read(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите информацию о минерале:");
        System.out.print("Name:");
        name = scanner.next();
        System.out.print("Weight:");
        weight = scanner.nextFloat();
        System.out.print("Price:");
        price = scanner.nextFloat();
        return new Mineral(name, weight,price);
    }

    public float getPrice() {
        return price;
    }

    public int calculateValue(){
        return (int) (weight * price);
    }

}