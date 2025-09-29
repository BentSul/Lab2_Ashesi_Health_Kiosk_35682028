
import java.util.Scanner;
import java.util.Random;

public class HealthKiosk {
    public static void main(String[] args) {
        System.out.println("---------------------------------------------------");
        System.out.println("---------WELCOME TO THE ASHESI HEALTH KIOSK--------");
        System.out.println("---------------------------------------------------");

        try(Scanner input = new Scanner(System.in)) {
            System.out.print("Enter service code: (P/L/T/C) :");
            char service = input.nextLine().charAt(0);
            double BMI = 0;
            switch (Character.toLowerCase(service)) {
                case 'p':
                    System.out.println("Go to: Pharmacy Desk");








                    char letter = (char)('A' + (int)(Math.random()* 26));
                        Random rand = new Random();
                        
                        int rand_1 = rand.nextInt(7) + 3 , rand_2 = rand.nextInt(7) + 3, rand_3 =  rand.nextInt(7) + 3, rand_4 =  rand.nextInt(7) + 3;
                        
                        // System.out.printf("%c%d%d%d%d", letter, rand_1, rand_2, rand_3, rand_4);
                        String id = String.format("%c%d%d%d%d",letter,  rand_1, rand_2, rand_3, rand_4);
                        
                        if (id.length() < 5) {
                            System.out.println("Generated ID does not meet required format");
                        }
                        else if (!Character.isLetter(id.charAt(0))) {
                            System.out.println("The first character ought to be a letter");
                        }
                        else if (!Character.isDigit(id.charAt(1)) || !Character.isDigit(id.charAt(2)) || !Character.isDigit(id.charAt(3)) || !Character.isDigit(id.charAt(4))) {
                            System.out.println("Last 4 must be digits");
                        }
                        else {
                            System.out.println("ID meets the criteria...");
                        }

                        // 
                        input.nextLine();
                        System.out.print("Enter your first name: ");
                        char first_name_letter = input.nextLine().toUpperCase().charAt(0);
                        // System.out.println(first_name_letter);
                        char shifted = (char)('A' + (first_name_letter - 'A' + 2) % 26);
                        // System.out.println(shifted);
                        String last_two_chars = String.format("%c%c", id.charAt(3), id.charAt(4));
                        // System.out.println(last_two_chars);

                        // int rounded_bmi = (int) Math.round(BMI);
                        // System.out.printf("%c%s-%d", shifted,last_two_chars,rounded_bmi);

                        System.out.printf("PHARMACY | ID=%s | CODE=%c%s-23", id, shifted,last_two_chars);

                    break;
                case 'l':
                    System.out.println("Go to: Lad Desk");


                    char letter_1 = (char)('A' + (int)(Math.random()* 26));
                        Random rand_i = new Random();
                        
                        int rand_1i = rand_i.nextInt(7) + 3 , rand_2i = rand_i.nextInt(7) + 3, rand_3i =  rand_i.nextInt(7) + 3, rand_4i =  rand_i.nextInt(7) + 3;
                        
                        // System.out.printf("%c%d%d%d%d", letter, rand_1, rand_2, rand_3, rand_4);
                        String id_ = String.format("%c%d%d%d%d",letter_1,  rand_1i, rand_2i, rand_3i, rand_4i);
                        
                        if (id_.length() < 5) {
                            System.out.println("Generated ID does not meet required format");
                        }
                        else if (!Character.isLetter(id_.charAt(0))) {
                            System.out.println("The first character ought to be a letter");
                        }
                        else if (!Character.isDigit(id_.charAt(1)) || !Character.isDigit(id_.charAt(2)) || !Character.isDigit(id_.charAt(3)) || !Character.isDigit(id_.charAt(4))) {
                            System.out.println("Last 4 must be digits");
                        }
                        else {
                            System.out.println("ID meets the criteria...");
                        }

                        // 
                        input.nextLine();
                        System.out.print("Enter your first name: ");
                        char first_name_letteri = input.nextLine().toUpperCase().charAt(0);
                        // System.out.println(first_name_letter);
                        char shiftedi = (char)('A' + (first_name_letteri - 'A' + 2) % 26);
                        // System.out.println(shifted);
                        String last_two_charsi = String.format("%c%c", id_.charAt(3), id_.charAt(4));
                        // System.out.println(last_two_chars);

                        // int rounded_bmi = (int) Math.round(BMI);
                        // System.out.printf("%c%s-%d", shifted,last_two_chars,rounded_bmi);

                        System.out.printf("LAD DESK | ID=%s | CODE=%c%s-23", id_, shiftedi,last_two_charsi);

                    break;
                case 't':
                    System.out.println("Go to: Triage Desk");
                    System.out.println("Welcome to the Triage Desk");

                    System.out.println("1 - BMI\n2- Dosage Round up\n3- Simple trig helper");
                    System.out.print("Enter your health metric: ");
                    int health_metric = input.nextInt();
                    
                    if (health_metric == 1) {
                        System.out.println("-----BMI----- ");
                        System.out.print("Enter your weight (in kg): ");
                        double weight = input.nextDouble();

                        System.out.print("Enter your height (in meters): ");
                        double height = input.nextDouble();

                        BMI = weight / Math.pow(height, 2);
                        System.out.printf("Your BMI is %.1f\n", Math.round(BMI*10)/10.0);

                        if (BMI < 18.5) {
                            System.out.println("Category: Underweight");
                        }
                        else if (BMI >= 18.5 && BMI <= 24.9){
                            System.out.println("Category: Normal");  
                        }
                        else if (BMI >= 25.0 && BMI <= 29.9){
                            System.out.println("Category: Overweight");  
                        }
                        else if(BMI >= 20.0) {
                            System.out.println("Category: Obese");
                        }
                    }
                    else if (health_metric == 2) {
                        System.out.println("------Dosage Round Up--------");
                        System.out.print("Enter the required dosage (in mg): ");
                        double required_dosage = input.nextDouble();
                        int number_of_tablets = (int) Math.ceil(required_dosage / 250);
                        System.out.printf("The number of tablets: %d", number_of_tablets);


                    }
                    else if (health_metric == 3) {
                        System.out.println("-------Simple trig helper----------");
                        System.out.print("Enter an angle in degrees: ");
                        double degrees = input.nextDouble();
                        double sinOfDegrees = Math.sin(degrees);
                        double cosOfDegrees = Math.cos(degrees);

                        double roundedSinAngle = Math.round(sinOfDegrees*1000)/1000;
                        double roundedCosAngle = Math.round(cosOfDegrees*1000)/1000;
                        
                        
                    }
                    
                    break;
                case 'c':
                    System.out.println("Go to: Counseling Desk");
                    break;
                default:
                    System.out.println("Invalid Service Code");
            }
            
            // task 3 up next
            char letter = (char)('A' + (int)(Math.random()* 26));
            Random rand = new Random();
            
            int rand_1 = rand.nextInt(7) + 3 , rand_2 = rand.nextInt(7) + 3, rand_3 =  rand.nextInt(7) + 3, rand_4 =  rand.nextInt(7) + 3;
            
            // System.out.printf("%c%d%d%d%d", letter, rand_1, rand_2, rand_3, rand_4);
            String id = String.format("%c%d%d%d%d",letter,  rand_1, rand_2, rand_3, rand_4);
            
            if (id.length() < 5) {
                System.out.println("Generated ID does not meet required format");
            }
            else if (!Character.isLetter(id.charAt(0))) {
                System.out.println("The first character ought to be a letter");
            }
            else if (!Character.isDigit(id.charAt(1)) || !Character.isDigit(id.charAt(2)) || !Character.isDigit(id.charAt(3)) || !Character.isDigit(id.charAt(4))) {
                System.out.println("Last 4 must be digits");
            }
            else {
                System.out.println("ID meets the criteria...");
            }

            // 
            input.nextLine();
            System.out.print("Enter your first name: ");
            char first_name_letter = input.nextLine().toUpperCase().charAt(0);
            // System.out.println(first_name_letter);
            char shifted = (char)('A' + (first_name_letter - 'A' + 2) % 26);
            // System.out.println(shifted);
            String last_two_chars = String.format("%c%c", id.charAt(3), id.charAt(4));
            // System.out.println(last_two_chars);

            int rounded_bmi = (int) Math.round(BMI);
            // System.out.printf("%c%s-%d", shifted,last_two_chars,rounded_bmi);
            System.out.printf("TRIAGE | ID = %s | BMI = %.1f | CODE = %c%s-%d", id, BMI, shifted,last_two_chars,rounded_bmi);
        }



    }
}
