public class ThermostatSelector {

    static void selector(){
        int temperature = 26;
        char season = 'S';
        String mode = "";

        if(season == 'S'){
            if(temperature > 28){
                mode = "High Cool";
            }

            else if(temperature<=28 && temperature>=23){
                mode = "Eco Cool";
            }

            else if(temperature<23){
                mode = "Fan Only";           
            }
        }

        else if(season == 'W'){
            if(temperature<16) mode = "High Heat";
            else if(temperature>=22 && temperature<=16) mode = "Eco Heat";
            else if(temperature>22) mode = "Fan Only";
        } 

        System.out.println("Temp: "+temperature+" C  -> Mode: "+mode);

    }

    public static void main(String[] args){
        selector();
    }
}
