import java.util.Scanner;

public class PracticeBuilder {
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        //Task1
        StringBuilder emptyBuilder = new StringBuilder();
        emptyBuilder.append("Java");
        emptyBuilder.append(" is");
        emptyBuilder.append(" fun");
        emptyBuilder.append('.');
        System.out.println(emptyBuilder);
        System.out.println();

        //Task2
        StringBuilder wrongBuilder = new StringBuilder("I love programming.");
        wrongBuilder.insert(6, " Java");
        System.out.println(wrongBuilder);
        System.out.println();

        //Task3
        StringBuilder removeBuilder = new StringBuilder("Hello beautiful world");
        removeBuilder.delete(6, 16);
        System.out.println(removeBuilder);
        System.out.println();

        //Task4
        StringBuilder typoBuilder = new StringBuilder("I like Pythin");
        typoBuilder.setCharAt(typoBuilder.lastIndexOf("i"), 'o');
        System.out.println(typoBuilder);
        System.out.println();

        //Task5
        System.out.print("Enter word: ");
        String word = inp.next();
        StringBuilder reverseBuilder = new StringBuilder(word);
        System.out.println("Reversed: " + reverseBuilder.reverse());
        System.out.println("Original: " + reverseBuilder.reverse());
        System.out.println();
        inp.nextLine();

        //Task6
        System.out.print("Enter n: ");
        String nInput = inp.nextLine().trim();
        int limit = 0;
        boolean validLimit = true;
        try {
            limit = Integer.parseInt(nInput);
        } catch (NumberFormatException e) {
            validLimit = false;
        }
        if (!validLimit || limit < 1) {
            System.out.println("Invalid number.");
        } else {
            StringBuilder sequenceBuilder = new StringBuilder();
            for (int number = 1; number <= limit; number++) {
                sequenceBuilder.append(number);
                if (number < limit) {               // no comma after the last number
                    sequenceBuilder.append(", ");
                }
            }
            System.out.println("Result: " + sequenceBuilder);
        }
        System.out.println();

        //Task7
        System.out.print("Enter sentence: ");
        StringBuilder noSpaceBuilder = new StringBuilder(inp.nextLine());
        int spaceIndex = 0;
        while (spaceIndex < noSpaceBuilder.length()) {
            if (noSpaceBuilder.charAt(spaceIndex) == ' ') {
                noSpaceBuilder.deleteCharAt(spaceIndex);    // characters shift left: stay on this index
            } else {
                spaceIndex++;
            }
        }
        System.out.println("Result: " + noSpaceBuilder);
        System.out.println();

        //Task8
        System.out.print("Enter text: ");
        StringBuilder starBuilder = new StringBuilder(inp.nextLine());
        for (int position = 0; position < starBuilder.length(); position++) {
            char symbol = starBuilder.charAt(position);
            if (symbol >= '0' && symbol <= '9') {
                starBuilder.setCharAt(position, '*');
            }
        }
        System.out.println("Result: " + starBuilder);
        System.out.println();

        //Task9
        StringBuilder editorBuilder = new StringBuilder("Hello");
        boolean editorRunning = true;
        while (editorRunning) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            String editorChoice = inp.nextLine().trim();

            switch (editorChoice) {
                case "1":
                    System.out.print("Enter text to append: ");
                    editorBuilder.append(inp.nextLine());
                    System.out.println("Text appended.");
                    break;

                case "2":
                    System.out.print("Enter position (0 to " + editorBuilder.length() + "): ");
                    try {
                        int insertPosition = Integer.parseInt(inp.nextLine().trim());
                        if (insertPosition < 0 || insertPosition > editorBuilder.length()) {
                            System.out.println("Invalid position.");
                        } else {
                            System.out.print("Enter text to insert: ");
                            editorBuilder.insert(insertPosition, inp.nextLine());
                            System.out.println("Text inserted.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid position.");
                    }
                    break;

                case "3":
                    if (editorBuilder.length() == 0) {
                        System.out.println("The text is empty. Nothing to delete.");
                    } else {
                        System.out.print("Enter index to delete (0 to " + (editorBuilder.length() - 1) + "): ");
                        try {
                            int deleteIndex = Integer.parseInt(inp.nextLine().trim());
                            if (deleteIndex < 0 || deleteIndex >= editorBuilder.length()) {
                                System.out.println("Invalid index.");
                            } else {
                                editorBuilder.deleteCharAt(deleteIndex);
                                System.out.println("Character deleted.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid index.");
                        }
                    }
                    break;

                case "4":
                    editorBuilder.reverse();
                    System.out.println("Text reversed.");
                    break;

                case "5":
                    System.out.println("Current text: " + editorBuilder);
                    break;

                case "6":
                    editorRunning = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
            System.out.println();
        }

        //Task10
        final int STUDENT_COUNT = 3;
        String[] studentNames = new String[STUDENT_COUNT];
        int[] studentAges = new int[STUDENT_COUNT];
        int[] studentGrades = new int[STUDENT_COUNT];

        for (int student = 0; student < STUDENT_COUNT; student++) {
            System.out.println("--- Student " + (student + 1) + " ---");
            System.out.print("Name: ");
            studentNames[student] = inp.nextLine().trim();

            boolean ageValid = false;
            while (!ageValid) {
                System.out.print("Age: ");
                try {
                    int ageValue = Integer.parseInt(inp.nextLine().trim());
                    if (ageValue >= 0 && ageValue <= 150) {
                        studentAges[student] = ageValue;
                        ageValid = true;
                    } else {
                        System.out.println("Invalid age. Enter a number from 0 to 150.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age. Enter a number from 0 to 150.");
                }
            }

            boolean gradeValid = false;
            while (!gradeValid) {
                System.out.print("Grade (0-100): ");
                try {
                    int gradeValue = Integer.parseInt(inp.nextLine().trim());
                    if (gradeValue >= 0 && gradeValue <= 100) {
                        studentGrades[student] = gradeValue;
                        gradeValid = true;
                    } else {
                        System.out.println("Invalid grade. Grade must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid grade. Grade must be between 0 and 100.");
                }
            }
        }

        StringBuilder reportBuilder = new StringBuilder();
        reportBuilder.append("===== STUDENT REPORT =====\n");
        int gradeTotal = 0;
        for (int student = 0; student < STUDENT_COUNT; student++) {
            reportBuilder.append(student + 1).append(". ")
                    .append(studentNames[student])
                    .append(" | Age: ").append(studentAges[student])
                    .append(" | Grade: ").append(studentGrades[student])
                    .append("\n");
            gradeTotal += studentGrades[student];
        }
        double averageGrade = (double) gradeTotal / STUDENT_COUNT;
        reportBuilder.append("\n");
        reportBuilder.append(String.format("Average grade: %.2f", averageGrade));

        System.out.println();
        System.out.println(reportBuilder.toString());
    }
}
