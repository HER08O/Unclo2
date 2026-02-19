//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    static Scanner scanner;
    public static boolean out;
    private static ArrayList<Task> data;
    private static int inputUser;
    public static File file;

    public static void main(String[] args) throws IOException {
        fileExistTF();
    }

    public static void fileExistTF() throws IOException {
        System.out.println(file.exists());
        if (file.exists()) {
            read();
            mainMenu();
        } else {
            file.createNewFile();
            fileExistTF();
        }

    }

    public static void mainMenu() {
        while(out) {
            System.out.println("1. Показать задачи\n2. Добавить задачу\n0. Выход\nВведите число:\n");
            inputUser = scanner.nextInt();
            switch (inputUser) {
                case 0:
                    out = false;
                    System.out.println("Давай досвиданье");
                    break;
                case 1:
                    menuShowTasks();
                    break;
                case 2:
                    addTask();
            }
        }

    }

    public static void menuShowTasks() {
        showTask();
        System.out.println("1. Изменить задачу\n2. Удалить задачу\n0. Назад\nВведите число:\n");
        inputUser = scanner.nextInt();
        switch (inputUser) {
            case 0 -> mainMenu();
            case 1 -> chengeTask();
            case 2 -> deleteTask();
        }

    }

    public static void showTask() {
        for(int i = 0; i < data.size(); ++i) {
            PrintStream var10000 = System.out;
            int var10001 = ((Task)data.get(i)).getId();
            var10000.println("ID : " + var10001 + " : " + ((Task)data.get(i)).getName() + " | " + ((Task)data.get(i)).getTask());
        }

    }

    public static void addTask() {
        showTask();
        scanner.nextLine();
        System.out.println("Введите имя задачи: ");
        String setInputName = scanner.nextLine();
        System.out.println("Пишите задачу: ");
        String setInputDescription = scanner.nextLine();
        Task task = new Task(setInputName, setInputDescription);
        data.add(task);
        save();
    }

    public static void chengeTask() {
        showTask();
        scanner.nextLine();
        System.out.println("Введите ID задачи:");
        int inputTaskID = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Введитe название задачи:");
        String inputTaskName = scanner.nextLine();
        System.out.println("Введите задачу:");
        String inputTask = scanner.nextLine();
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == inputTaskID){
                data.set(inputTaskID-1, new Task(inputTaskID,inputTaskName, inputTask));
            }
        }
        save();
    }

    public static void deleteTask() {
        showTask();
        scanner.nextLine();
        System.out.println("Введите число задачи:");
        int inputTaskNum = scanner.nextInt();
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == inputTaskNum) {
                data.remove(data.get(i));
            }
        }
        save();
    }

    public static void read() {
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader("Task.txt"))) {
            while((line = br.readLine()) != null) {
                if (!line.isEmpty() && line.startsWith("id=")) {
                    try {
                        int inxID = line.indexOf("id=") + 3;
                        int sepID = line.indexOf(",", inxID);
                        int id = Integer.parseInt(line.substring(inxID, sepID).trim());
                        int inxName = line.indexOf("name='") + 5;
                        int sepName = line.indexOf("'", inxName);
                        String name = line.substring(inxName, sepName);
                        int inxDesc = line.indexOf("task='") + 6;
                        int sepDesc = line.indexOf("'", inxDesc);
                        String desc = line.substring(inxDesc, sepDesc);
                        Task task = new Task(name, desc);
                        task.setId(id);
                        data.add(task);
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println(e);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("что-то пошло не так");
        }

    }

    public static void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Task.txt"))) {
            for(Task datum : data) {
                bw.write(String.valueOf(datum));
                bw.newLine();
                bw.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("что-то пошло не так");
        }

    }

    static {
        scanner = new Scanner(System.in);
        out = true;
        data = new ArrayList();
        file = new File("Task.txt");
    }
}
