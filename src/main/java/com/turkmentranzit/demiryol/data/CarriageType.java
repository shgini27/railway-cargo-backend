package com.turkmentranzit.demiryol.data;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Entity
public class CarriageType implements Serializable {
    private static final long serialVersionUID = 6997011852537552316L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private int zone1;

    @Column(nullable = false)
    private int zone2a;

    @Column(nullable = false)
    private int zone2b;

    @Column(nullable = false)
    private int zone3a;

    @Column(nullable = false)
    private int zone3b;

    @Column(nullable = false)
    private int zone4a;

    @Column(nullable = false)
    private int zone4b;

    @Column(nullable = false)
    private int zone5a;

    @Column(nullable = false)
    private int zone5b;

    @Column(nullable = false)
    private int zone6a;

    @Column(nullable = false)
    private int zone6b;

    @Column(nullable = false)
    private int zone7a;

    @Column(nullable = false)
    private int zone7b;

    @Column(nullable = false)
    private int startCarriage;

    @Column(nullable = false)
    private int endCarriage;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private int sort;

    @Column(nullable = false)
    private String rodVag;

    @Column(nullable = false)
    private String dl;

    @Column(nullable = false)
    private float tr1;

    @Column(nullable = false)
    private float gr;

    @Column(nullable = false)
    private String osn;

    @Column(nullable = false)
    private int uchRod;

    @Size(max = 2048)
    private String name;

    @Size(max = 2048)
    private String dName;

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
}
