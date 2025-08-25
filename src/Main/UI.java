package Main;

import Additional.Text;

import java.util.Arrays;
import java.util.Scanner;

public class UI {
    private Text text;
    private String[] words;

    public UI(Text text) {
        this.text = text;
        this.words = text.getText().toLowerCase().split("\\W+");
    }

    public int Task1() {
        Arrays.sort(words);
        int count = 0;
        for (String word : words) {
            System.out.print(word + " ");
        }
        return count;
    }

    public int Task2() {
        String[] temp = new String[words.length];
        int count = 0;

        for (int i = 0; i < words.length; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (words[i].equals(temp[j])) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[count] = words[i];
                count++;
            }
        }

        String[] newWords = new String[count];
        for (int i = 0; i < count; i++) {
            newWords[i] = temp[i];
        }

        for (String word : newWords) {
            System.out.print(word + " ");
        }
        return count;
    }

    public int Task3() {
        int totalAmount = 0;
        for (String word : words) {
            if (word.equals("java")) {
                totalAmount++;
            }
        }
        return totalAmount;
    }

    public int Task4() {
        int totalCount = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals("a")) {
                totalCount++;
            }
        }
        return totalCount;
    }

    public String[] Task5() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("n - нижний регистр; w - верхний");
        String input = scanner.next();
        String[] tempCheck = new String[words.length];

        for (int i = 0; i < words.length; i++) {
            if (input.equalsIgnoreCase("n")) {
                tempCheck[i] = words[i].toLowerCase();
            } else if (input.equalsIgnoreCase("w")) {
                tempCheck[i] = words[i].toUpperCase();
            } else {
                tempCheck[i] = words[i];
            }
        }
        return tempCheck;
    }


    public String[] Task6() {
        String[] reverseString = new String[words.length];
        for (int i = 0; i < words.length; i++) {
            reverseString[i] = new StringBuilder(words[i]).reverse().toString();
        }
        for (String word : reverseString) {
            System.out.print(word + " ");
        }

        return reverseString;
    }
}

