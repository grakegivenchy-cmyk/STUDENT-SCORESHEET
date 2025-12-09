import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); //school information collecting

        System.out.print("Enter School Name: ");
        String school = input.nextLine();

        System.out.print("Enter Teacher Name: ");
        String teacher = input.nextLine();

        System.out.print("Enter Grade: ");
        String grade = input.nextLine();

        System.out.print("Enter Year: ");
        int year = input.nextInt();


        int n = 12; // collecting marks for 12 students  in each subject

        String[] name = new String[n];
        double[] english = new double[n];
        double[] math = new double[n];
        double[] history = new double[n];
        double[] geography = new double[n];
        double[] science = new double[n];
        double[] programming = new double[n];
        double[] total = new double[n];
        char[] rank = new char[n];

        input.nextLine();
        // uses a loop to collect student marks
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Name: ");
            name[i] = input.nextLine();

            System.out.print("English: ");
            english[i] = input.nextDouble();

            System.out.print("Math: ");
            math[i] = input.nextDouble();

            System.out.print("History: ");
            history[i] = input.nextDouble();

            System.out.print("Geography: ");
            geography[i] = input.nextDouble();

            System.out.print("Science: ");
            science[i] = input.nextDouble();

            System.out.print("Programming: ");
            programming[i] = input.nextDouble();

            input.nextLine();
        }
        // loop  used by the program to calculate the total amerks  for each student and assigns a grade
        for (int i = 0; i < n; i++) {
            total[i] = english[i] + math[i] + history[i] + geography[i] + science[i] + programming[i];

            if (total[i] >= 540) rank[i] = 'A';
            else if (total[i] >= 480) rank[i] = 'B';
            else if (total[i] >= 420) rank[i] = 'C';
            else if (total[i] >= 360) rank[i] = 'D';
            else rank[i] = 'F';
        }


        double sumEng = 0, sumMath = 0, sumHist = 0, sumGeo = 0, sumSci = 0, sumProg = 0;
        int A = 0, B = 0, C = 0, D = 0, F = 0;

        for (int i = 0; i < n; i++) {

            sumEng += english[i];
            sumMath += math[i];
            sumHist += history[i];
            sumGeo += geography[i];
            sumSci += science[i];
            sumProg += programming[i];

            switch (rank[i]) {
                case 'A': A++; break;
                case 'B': B++; break;
                case 'C': C++; break;
                case 'D': D++; break;
                case 'F': F++; break;
            }
        }


        System.out.println("===========================================================================================");
        System.out.printf("%50s%n", "School Name: " + school);
        System.out.printf("%50s%n", "Teacher: " + teacher);
        System.out.printf("%50s%n", "Grade: " + grade);
        System.out.printf("%50s%n", "Year: " + year);
        System.out.println("===========================================================================================");

        System.out.printf("%-18s %-9s %-8s %-10s %-11s %-10s %-13s %-9s %-5s%n",
                "Student Name", "English", "Math", "History", "Geography", "Science", "Programming", "Total", "Rank");
        System.out.println("-------------------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-18s %-9.2f %-8.2f %-10.2f %-11.2f %-10.2f %-13.2f %-9.2f %-5c%n",
                    name[i], english[i], math[i], history[i], geography[i], science[i], programming[i], total[i], rank[i]);
        }

        System.out.println("-------------------------------------------------------------------------------------------");

        // TOTALS
        System.out.printf("%-18s %-9.2f %-8.2f %-10.2f %-11.2f %-10.2f %-13.2f%n",
                "Totals:", sumEng, sumMath, sumHist, sumGeo, sumSci, sumProg);

        // AVERAGES
        System.out.printf("%-18s %-9.2f %-8.2f %-10.2f %-11.2f %-10.2f %-13.2f%n",
                "Averages:", sumEng/n, sumMath/n, sumHist/n, sumGeo/n, sumSci/n, sumProg/n);

        System.out.println("===========================================================================================");
        System.out.println("Ranks:   A's: " + A + "   B's: " + B + "   C's: " + C + "   D's: " + D + "   F's: " + F);
        System.out.println("===========================================================================================");
    }
}
