public class WaterBill {

    static void waterBillCalc(){
        int usage = 65;
        float amount = 0;
        if(usage>0 && usage<=20){
            amount = usage * 15;
        } else if(usage>20 && usage<=50){
            amount = (usage-20) * 28 + 20*15;
        } else if(usage>50){
            amount = (usage-50) * 42 + 30*28 + 20*15;
        }
        System.out.println("Usage Charges: "+amount);

        if(usage<15){
                amount = amount - 100;
                System.out.println("Discounted  : Rs100");
            }
        if(usage>60){
                System.out.println("Levy Charges : "+amount*0.12f);
                amount = amount * 1.12f;
            }

        System.out.println("Total Amount : "+amount);
    }
    public static void main(String[] args) {
        waterBillCalc();
    }
}
