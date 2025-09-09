package com.example.todolist2025;

public class Task {
    private String content;
    private String deadLine;
    private boolean priority;
    private String id;
    public Task(){

    }

    public Task(String content,  String deadLine, boolean priority,String id) {
        this.content = content;
        this.priority = priority;
        this.deadLine = deadLine;
        this.id=id;
    }

//    test

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDeadLine() {
        return deadLine;
    }

    public void setDeadLine(String deadLine) {
        this.deadLine = deadLine;
    }

    public boolean isPriority() {
        return priority;
    }

    public void setPriority(boolean priority) {
        this.priority = priority;
    }
}
