package com.turkmentranzit.demiryol.shared;

import java.io.Serializable;

public class CargoHandbookDto implements Serializable {
    private static final long serialVersionUID = 6079182445759226197L;

    private Long id;
    private String code;
    private String latinName;
    private String russianName;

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

    public String getLatinName() {
        return latinName;
    }

    public void setLatinName(String latinName) {
        this.latinName = latinName;
    }

    public String getRussianName() {
        return russianName;
    }

    public void setRussianName(String russianName) {
        this.russianName = russianName;
    }
}
