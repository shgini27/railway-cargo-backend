package com.turkmentranzit.demiryol.shared;

import java.io.Serializable;
import java.time.LocalDateTime;

public class CarriageRentDto implements Serializable {
    private static final long serialVersionUID = -7631098531335103541L;

    private Long id;
    private String carriageNo;
    // TODO add renter information
    private String renterName;
    private String renterCode;
    private String rentDate;
    private String returnDate;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCarriageNo() {
        return carriageNo;
    }

    public void setCarriageNo(String carriageNo) {
        this.carriageNo = carriageNo;
    }

    public String getRenterName() {
        return renterName;
    }

    public void setRenterName(String renterName) {
        this.renterName = renterName;
    }

    public String getRenterCode() {
        return renterCode;
    }

    public void setRenterCode(String renterCode) {
        this.renterCode = renterCode;
    }

    public String getRentDate() {
        return rentDate;
    }

    public void setRentDate(String rentDate) {
        this.rentDate = rentDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDateTime getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDateTime fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDateTime getToDate() {
        return toDate;
    }

    public void setToDate(LocalDateTime toDate) {
        this.toDate = toDate;
    }

    @Override
    public String toString() {
        return "CarriageRentDto{" +
                "id=" + id +
                ", carriageNo='" + carriageNo + '\'' +
                ", renterName='" + renterName + '\'' +
                ", renterCode='" + renterCode + '\'' +
                ", rentDate='" + rentDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}
