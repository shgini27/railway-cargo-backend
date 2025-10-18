package com.turkmentranzit.demiryol.ui.model;

import com.turkmentranzit.demiryol.shared.RouteHandbookDto;

import java.util.List;

public class RouteHandbookResponseModel {
    private List<RouteHandbookDto> data;
    private int currentPage;
    private double totalPages;

    public RouteHandbookResponseModel() {
    }

    public RouteHandbookResponseModel(List<RouteHandbookDto> data, int currentPage, double totalPages) {
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<RouteHandbookDto> getData() {
        return data;
    }

    public void setData(List<RouteHandbookDto> data) {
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
