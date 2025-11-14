class SumAverage {
    public static void main(String args[]) {
        int n = args.length; 
        if (n == 0) {
            System.out.println("My Name Is Sudhanshu patel");
            System.out.println("Please enter numbers as command line arguments");
            return;
        }

        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += Double.parseDouble(args[i]);
        }

        double avg = sum / n;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}


