package payroll_thing;
import java.util.ArrayList;

public class CalculatePayRoll {
    public ArrayList<Double> calculateExpenses(double wage, double hrs, int insurancePlan, int children) {
        double pay = 0;
        ArrayList<Double> payInfo = new ArrayList<Double>();
        if(hrs > 40){
            pay += (hrs - 40) * wage * 1.5;
        }
        pay += hrs * wage;

        payInfo.add(pay);

        ArrayList<Double> expesnes = doTaxes(pay);
        for(int i = 0; i < expesnes.size(); i++){
            payInfo.add(expesnes.get(i));
        }

        if(children > 3){
            payInfo.add(35.0);
        }else{
            payInfo.add(15.0);
        }
        payInfo.add(10.00);
        payInfo.add((double)5*(insurancePlan - 1));

        double netPay = pay;
        for (int i = 1; i < payInfo.size(); i++){
            netPay -= payInfo.get(i);
        }
        payInfo.add(netPay);
        
        return payInfo;
        //Format is in [Gross, ss, fed, state, health insurance, union, life, net]
    }

    ArrayList<Double> doTaxes(double pay){
        ArrayList<Double> taxes = new ArrayList<Double>();
        double sstax = pay*0.06;
        double fedtax = Math.round((pay*0.14)*100.0) / 100.0;
        double statetax = pay*0.05;

        taxes.add(sstax);
        taxes.add(fedtax);
        taxes.add(statetax);

        return taxes;
    }
}

