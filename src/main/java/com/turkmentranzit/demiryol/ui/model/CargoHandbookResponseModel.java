package com.turkmentranzit.demiryol.ui.model;

import com.turkmentranzit.demiryol.shared.CargoHandbookDto;

import java.util.List;

public class CargoHandbookResponseModel {
    private List<CargoHandbookDto> data;
    private int currentPage;
    private double totalPages;

    public CargoHandbookResponseModel() {
    }

    public CargoHandbookResponseModel(List<CargoHandbookDto> data, int currentPage, double totalPages) {
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<CargoHandbookDto> getData() {
        return data;
    }

    public void setData(List<CargoHandbookDto> data) {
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
