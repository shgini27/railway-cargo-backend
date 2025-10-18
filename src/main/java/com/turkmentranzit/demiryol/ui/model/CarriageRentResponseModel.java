package com.turkmentranzit.demiryol.ui.model;

import com.turkmentranzit.demiryol.shared.CarriageRentDto;

import java.util.List;

public class CarriageRentResponseModel {
    private List<CarriageRentDto> data;
    private int currentPage;
    private double totalPages;

    public CarriageRentResponseModel() {
    }

    public CarriageRentResponseModel(List<CarriageRentDto> data, int currentPage, double totalPages) {
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<CarriageRentDto> getData() {
        return data;
    }

    public void setData(List<CarriageRentDto> data) {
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
