package com.turkmentranzit.demiryol.shared;

import java.io.Serializable;

public class CarriageTypeDto implements Serializable {
    private static final long serialVersionUID = 8280718051852559004L;

    private Long id;
    private int zone1;
    private int zone2a;
    private int zone2b;
    private int zone3a;
    private int zone3b;
    private int zone4a;
    private int zone4b;
    private int zone5a;
    private int zone5b;
    private int zone6a;
    private int zone6b;
    private int zone7a;
    private int zone7b;
    private String type;
    private int sort;
    private String rodVag;
    private String dl;
    private float tr1;
    private float gr;
    private String osn;
    private int uchRod;
    private String name;
    private String dName;
    private int startCarriage;
    private int endCarriage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getZone1() {
        return zone1;
    }

    public void setZone1(int zone1) {
        this.zone1 = zone1;
    }

    public int getZone2a() {
        return zone2a;
    }

    public void setZone2a(int zone2a) {
        this.zone2a = zone2a;
    }

    public int getZone2b() {
        return zone2b;
    }

    public void setZone2b(int zone2b) {
        this.zone2b = zone2b;
    }

    public int getZone3a() {
        return zone3a;
    }

    public void setZone3a(int zone3a) {
        this.zone3a = zone3a;
    }

    public int getZone3b() {
        return zone3b;
    }

    public void setZone3b(int zone3b) {
        this.zone3b = zone3b;
    }

    public int getZone4a() {
        return zone4a;
    }

    public void setZone4a(int zone4a) {
        this.zone4a = zone4a;
    }

    public int getZone4b() {
        return zone4b;
    }

    public void setZone4b(int zone4b) {
        this.zone4b = zone4b;
    }

    public int getZone5a() {
        return zone5a;
    }

    public void setZone5a(int zone5a) {
        this.zone5a = zone5a;
    }

    public int getZone5b() {
        return zone5b;
    }

    public void setZone5b(int zone5b) {
        this.zone5b = zone5b;
    }

    public int getZone6a() {
        return zone6a;
    }

    public void setZone6a(int zone6a) {
        this.zone6a = zone6a;
    }

    public int getZone6b() {
        return zone6b;
    }

    public void setZone6b(int zone6b) {
        this.zone6b = zone6b;
    }

    public int getZone7a() {
        return zone7a;
    }

    public void setZone7a(int zone7a) {
        this.zone7a = zone7a;
    }

    public int getZone7b() {
        return zone7b;
    }

    public void setZone7b(int zone7b) {
        this.zone7b = zone7b;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getRodVag() {
        return rodVag;
    }

    public void setRodVag(String rodVag) {
        this.rodVag = rodVag;
    }

    public String getDl() {
        return dl;
    }

    public void setDl(String dl) {
        this.dl = dl;
    }

    public float getTr1() {
        return tr1;
    }

    public void setTr1(float tr1) {
        this.tr1 = tr1;
    }

    public float getGr() {
        return gr;
    }

    public void setGr(float gr) {
        this.gr = gr;
    }

    public String getOsn() {
        return osn;
    }

    public void setOsn(String osn) {
        this.osn = osn;
    }

    public int getUchRod() {
        return uchRod;
    }

    public void setUchRod(int uchRod) {
        this.uchRod = uchRod;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getdName() {
        return dName;
    }

    public void setdName(String dName) {
        this.dName = dName;
    }

    public int getStartCarriage() {
        return startCarriage;
    }

    public void setStartCarriage(int startCarriage) {
        this.startCarriage = startCarriage;
    }

    public int getEndCarriage() {
        return endCarriage;
    }

    public void setEndCarriage(int endCarriage) {
        this.endCarriage = endCarriage;
    }
}
