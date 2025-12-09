public class Main {
    public static void main(String[] args) {
        //Задача 1
        int[] inputArray1 = {500, 100, 1000, 3000, 4000};
        int maxPay = 0;
        int sum = 0;
        int minPay = inputArray1[0];

        for (int pay : inputArray1) {
            sum += pay;
            if (pay > maxPay) {
                maxPay = pay;
            }
            if (pay < minPay) {
                minPay = pay;
            }
            System.out.print(pay + " ");
        }

        System.out.println();

        float average = (float) sum / inputArray1.length;
        float[] outputArray1 = {sum, maxPay, minPay, average};

        for (float pay : outputArray1) {
            System.out.print(pay + " ");
        }
        //Задача 2
        System.out.println();
        int[] inputArray2 = {50000, 80000, 100000, 20000, 45000};
        float percent = 0.13f;
        float[] outputArray2 = new float[inputArray2.length];
        int index = 0;
        for (int tax : inputArray2) {
            outputArray2[index] = tax * percent;
            index++;
            System.out.print(tax + " ");
        }
        System.out.println();
        for (float salary : outputArray2) {
            System.out.print(salary + " ");
        }
        //Задача 3
        System.out.println();
        int[] inputArray3 = {200, 8000, 9000, 1100, 2000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int suitableBonus = 5000;
        int i = 0;
        for (int bonuses : inputArray3) {
            outputArray3[i] = (bonuses > suitableBonus);
            i++;
            System.out.print(bonuses + " ");
        }
        System.out.println();
        for (boolean output : outputArray3) {
            System.out.print(output + " ");
        }
        //Задача 4
        System.out.println();
        int[] inputArray4 = {4500, 6200, -5800, 4900, 0};
        boolean positiveBalance = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                positiveBalance = false;
                break;
            }
            System.out.print(balance + " ");
        }
        boolean[] outputArray4 = {positiveBalance};
        System.out.println();
        for (boolean result : outputArray4) {
            System.out.print(result + " ");
        }
        //Задача 5
        System.out.println();
        int[] inputArray5 = {1, 4000, 30000, 11100, -88000};
        int indexes = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                indexes++;
            }
            System.out.print(profit + " ");
        }
        System.out.println();
        int[] outputArray5 = {indexes};
        System.out.print("Всего рентабепьных месяцев было: "+outputArray5[0]);
    }
}