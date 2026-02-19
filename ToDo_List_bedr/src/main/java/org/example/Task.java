//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example;

public class Task {
    private int id;
    private String name;
    private String task;
    private static int count;

    public Task(String name, String task) {
        ++count;
        this.id = count;
        this.name = name;
        this.task = task;
    }

    public  Task(int id,String name, String task){
        this.id = id;
        this.name = name;
        this.task = task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    public String getTask() {
        return this.task;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return "id=" + this.id + ", name='" + this.name + "', task='" + this.task + "'";
    }
}
