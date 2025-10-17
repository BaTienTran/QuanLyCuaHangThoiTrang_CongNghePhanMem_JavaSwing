/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.util.Date;

/**
 *
 * @author DUY
 */
public class SearchDTO {
    private Integer maNcc;
    private Integer maNv;
    private Date startDate;
    private Date endDate;
    private Double minPrice;
    private Double maxPrice;
    private String searchText;

    public SearchDTO(Integer maNcc, Integer maNv, Date startDate, Date endDate, Double minPrice, Double maxPrice, String searchText) {
        this.maNcc = maNcc;
        this.maNv = maNv;
        this.startDate = startDate;
        this.endDate = endDate;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.searchText = searchText;
    }

    public Integer getMaNcc() {
        return maNcc;
    }

    public void setMaNcc(Integer maNcc) {
        this.maNcc = maNcc;
    }

    public Integer getMaNv() {
        return maNv;
    }

    public void setMaNv(Integer maNv) {
        this.maNv = maNv;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Double getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(Double minPrice) {
        this.minPrice = minPrice;
    }

    public Double getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(Double maxPrice) {
        this.maxPrice = maxPrice;
    }

    public String getSearchText() {
        return searchText;
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }
    
}
