package Main;


import Additional.Text;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Text text = new Text("Java is a widely-used programming language for coding web applications.It has been a popular choice among developers for over two decades, with millions of Java applications in use today.Java is a multi-platform, object-oriented, and network-centric language that can be used as a platform in itself.It is a fast, secure, reliable programming language for coding everything from mobile apps and enterprise software to big data applications and server-side technologies.");
        UI ui = new UI(text);
        //.Task1();
        //ui.Task2();
        //System.out.println(ui.Task3());
        //System.out.println(ui.Task4());
//        String[] result5 = ui.Task5();
//        for (String word : result5) {
//            System.out.print(word + " ");
//        }
//        System.out.println();
        //ui.Task6();
            //сортировка массива, игнорируя регистр;
//        Arrays.sort(words);
//        for (String word : words) {
//            System.out.print(word + " ");
//        }
            //удаление повторяющихся слов и возвращение нового массива
//        String[] temp = new String[words.length];
//        int count = 0;
//
//        for (int i = 0; i < words.length; i++) {
//            boolean found = false;
//
//            for (int j = 0; j < count; j++) {
//                if (words[i].equals(temp[j])) {
//                    found = true;
//                    break;
//                }
//            }
//
//            if (!found) {
//                temp[count] = words[i];
//                count++;
//            }
//        }
//
//        String[] newWords = new String[count];
//        for (int i = 0; i < count; i++) {
//            newWords[i] = temp[i];
//        }
//
//        for (String word : newWords) {
//            System.out.print(word + " ");
//        }
//        посчитать количество слов java
//        int totalAmount = 0;
//        for (String word : words) {
//            if (word.equals("java")) {
//                totalAmount++;
//            }
//        }
//        System.out.println(totalAmount);
        //количество букв a
//        int totalCount=0;
//        for (int i = 0; i < textFull.length(); i++) {
//            if (textFull.charAt(i) == 'a') {
//                totalCount++;
//            }
//        }
//        System.out.println(totalCount);
            //Выбрать нижний или верхний регист и выыести новый массив в новом виде
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("n - нижний регистр; w - верхний");
//        String input = scanner.next();
//        String[] tempCheck = new String[words.length];
//
//        for (int i = 0; i < words.length; i++) {
//            if (input.equals("n")) {
//                tempCheck[i] = words[i].toLowerCase();
//            } else if (input.equals("w")) {
//                tempCheck[i] = words[i].toUpperCase();
//            } else {
//                tempCheck[i] = words[i];
//            }
//        }
//
//        for (String word : tempCheck) {
//            System.out.print(word + " ");
//        }
            //reverse для строки
//        String[] reverseString = new String[words.length];
//        for(int i = 0; i<words.length; i++){
//            reverseString[i] = new StringBuilder(words[i]).reverse().toString();
//        }
//        for (String word : reverseString) {
//            System.out.print(word + " ");
//        }
        }
    }
