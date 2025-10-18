package com.turkmentranzit.demiryol.ui.model;

import com.turkmentranzit.demiryol.shared.StationHandbookDto;

import java.util.List;

public class StationHandbookResponseModel {
    private List<StationHandbookDto> data;
    private int currentPage;
    private double totalPages;

    public StationHandbookResponseModel() {
    }

    public StationHandbookResponseModel(List<StationHandbookDto> data, int currentPage, double totalPages) {
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<StationHandbookDto> getData() {
        return data;
    }

    public void setData(List<StationHandbookDto> data) {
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
