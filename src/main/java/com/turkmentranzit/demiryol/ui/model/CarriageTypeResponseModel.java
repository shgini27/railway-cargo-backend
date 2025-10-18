package com.turkmentranzit.demiryol.ui.model;

import com.turkmentranzit.demiryol.shared.CarriageTypeDto;

import java.util.List;

public class CarriageTypeResponseModel {
    private List<CarriageTypeDto> data;
    private int currentPage;
    private double totalPages;

    public CarriageTypeResponseModel() {
    }

    public CarriageTypeResponseModel(List<CarriageTypeDto> data, int currentPage, double totalPages) {
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<CarriageTypeDto> getData() {
        return data;
    }

    public void setData(List<CarriageTypeDto> data) {
        this.data = data;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public double getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(double totalPages) {
        this.totalPages = totalPages;
    }
}
