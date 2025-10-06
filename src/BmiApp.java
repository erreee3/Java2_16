public class BmiApp {
    public static void main(String[] args) {
        BmiCalc bmiCalc = new BmiCalc();

        double bmi = bmiCalc.calcBMI(1.65, 50);
        String result = bmiCalc.judgeBMI(bmi);

        System.out.println("BMI：" + bmi + " → 判定：" + result);
    }
}
