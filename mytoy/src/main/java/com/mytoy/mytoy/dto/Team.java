package com.mytoy.mytoy.dto;

public class Team {

    private Long id;        //일하는 구역 고유 id
    private String name;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
