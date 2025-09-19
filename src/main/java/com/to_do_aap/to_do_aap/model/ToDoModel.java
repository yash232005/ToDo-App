package com.to_do_aap.to_do_aap.model;

public class ToDoModel {
    private String id;
    private String content;

    public ToDoModel(String id, String content) {
        this.id = id;
        this.content = content;
    }
    public ToDoModel(){
        this.id = null;
        this.content = null;
    }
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
}