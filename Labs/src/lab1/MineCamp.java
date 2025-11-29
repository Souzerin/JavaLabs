import java.util.ArrayList;
import java.util.Scanner;

public class MineCamp {
    private ArrayList <Mineral> minerals;
    private int spending;

    public MineCamp(ArrayList <Mineral> minerals,int spending){
        this.minerals = minerals;
        this.spending = spending;
    }

    public MineCamp(){
        this.minerals = new ArrayList<Mineral>();
    }
    public void init(ArrayList <Mineral> minerals,int spending){
        this.minerals = minerals;
        this.spending = spending;
    }
    public void read(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите информацию о руднике");
        System.out.println("Минералы");
        for (int i =0; i<3;i++){
            this.minerals.add( new Mineral().read());

        }
        System.out.println("Введите затраты на добычу: ");
        this.spending = scanner.nextInt();
    }
    public float calculateTotalValue(){
        int Total=0;
        for(Mineral el :this.minerals){
            Total +=el.calculateValue();
        }
        Total-=this.spending;
        return Total;
    }
    public Mineral mostValuable(){
        float maxValue = this.minerals.get(0).getPrice();
        for(Mineral el:this.minerals){
           if (el.getPrice()>maxValue){
               maxValue = el.getPrice();
           }
        }
        for(Mineral el:this.minerals){
            if (el.getPrice() == maxValue){
                return el;
            }
        }
        return null;
    }

}
