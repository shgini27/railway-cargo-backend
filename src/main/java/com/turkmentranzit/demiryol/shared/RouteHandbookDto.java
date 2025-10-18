package com.turkmentranzit.demiryol.shared;

import java.io.Serializable;

public class RouteHandbookDto implements Serializable {
    private static final long serialVersionUID = -4517138851502072267L;

    private Long id;
    private String code;
    private String sob;
    private String name;
    private String keyName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSob() {
        return sob;
    }

    public void setSob(String sob) {
        this.sob = sob;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKeyName() {
        return keyName;
    }

    public void setKeyName(String keyName) {
        this.keyName = keyName;
    }
}
