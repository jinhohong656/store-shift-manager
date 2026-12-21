package com.mytoy.mytoy.dto;

public class zone {

    private Long id;        //일하는 구역 고유 id
    private String name;    //일하는 곳 이름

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
