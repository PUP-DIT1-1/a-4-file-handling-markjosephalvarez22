import java.io.*;
import java.util.Scanner;

public class PRSMJ{

    static String[] name = new String[100];
    static String[] section = new String[100];
    static int[][] grade = new int[100][3];
    static double[] avg = new double[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Persistent Record System (File Handling Integration) ===");
        String file = "students.txt";
        

        // LOAD FILE
        try {
            File f = new File(file);
            if (!f.exists()) f.createNewFile();

            Scanner r = new Scanner(f);
            while (r.hasNextLine()) {
                String line = r.nextLine();
                if (line.isEmpty()) continue;

                String[] d = line.split(",");
                if (d.length < 5) continue;

                name[count] = d[0];
                section[count] = d[1];
                grade[count][0] = Integer.parseInt(d[2]);
                grade[count][1] = Integer.parseInt(d[3]);
                grade[count][2] = Integer.parseInt(d[4]);
                avg[count] = (grade[count][0] + grade[count][1] + grade[count][2]) / 3.0;
                count++;
            }
            r.close();
        } catch (Exception e) {}

        int ch;

        do {
            System.out.println("\n1 Add\n2 View\n3 Search\n4 Update\n5 Delete\n6 Exit");
            System.out.print("Choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                try {
                    System.out.print("Name: ");
                    name[count] = sc.nextLine();
                    System.out.print("Section: ");
                    section[count] = sc.nextLine();

                    System.out.print("Eng: ");
                    grade[count][0] = sc.nextInt();
                    System.out.print("Fil: ");
                    grade[count][1] = sc.nextInt();
                    System.out.print("Math: ");
                    grade[count][2] = sc.nextInt();
                    sc.nextLine();

                    avg[count] = (grade[count][0] + grade[count][1] + grade[count][2]) / 3.0;
                    count++;
                } catch (Exception e) {
                    System.out.println("Invalid input.");
                    sc.nextLine();
                }
            }

            else if (ch == 2) {
                if (count == 0) System.out.println("No data.");
                else
                    for (int i = 0; i < count; i++)
                        System.out.println(i + ". " + name[i] + " | " + section[i] + " | " + avg[i]);
            }

            else if (ch == 3) {
                System.out.print("Search: ");
                String s = sc.nextLine();
                boolean f = false;

                for (int i = 0; i < count; i++) {
                    if (name[i].equalsIgnoreCase(s)) {
                        System.out.println(name[i] + " | " + section[i] + " | " + avg[i]);
                        f = true;
                        break;
                    }
                }
                if (!f) System.out.println("Not found.");
            }

            else if (ch == 4) {
                System.out.print("Index: ");
                int i = sc.nextInt();
                sc.nextLine();

                if (i >= 0 && i < count) {
                    try {
                        System.out.print("New name: ");
                        name[i] = sc.nextLine();
                        System.out.print("New section: ");
                        section[i] = sc.nextLine();

                        System.out.print("Eng: ");
                        grade[i][0] = sc.nextInt();
                        System.out.print("Fil: ");
                        grade[i][1] = sc.nextInt();
                        System.out.print("Math: ");
                        grade[i][2] = sc.nextInt();
                        sc.nextLine();

                        avg[i] = (grade[i][0] + grade[i][1] + grade[i][2]) / 3.0;
                    } catch (Exception e) {
                        System.out.println("Invalid.");
                        sc.nextLine();
                    }
                } else System.out.println("Wrong index.");
            }

            else if (ch == 5) {
                System.out.print("Index: ");
                int i = sc.nextInt();
                sc.nextLine();

                if (i >= 0 && i < count) {
                    for (int j = i; j < count - 1; j++) {
                        name[j] = name[j + 1];
                        section[j] = section[j + 1];
                        for (int k = 0; k < 3; k++)
                            grade[j][k] = grade[j + 1][k];
                        avg[j] = avg[j + 1];
                    }
                    count--;
                } else System.out.println("Wrong index.");
            }

            // SAVE FILE
            try {
                PrintWriter w = new PrintWriter(new FileWriter(file));
                for (int i = 0; i < count; i++)
                    w.println(name[i] + "," + section[i] + "," +
                              grade[i][0] + "," + grade[i][1] + "," + grade[i][2]);
                w.close();
            } catch (Exception e) {}

        } while (ch != 6);

        sc.close();
    }
}