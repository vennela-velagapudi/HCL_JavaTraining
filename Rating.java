package com.hcl.ecommerce.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

@Embeddable
public class Rating {

    @DecimalMin(value = "0.0", message = "Rating rate must be at least 0.0")
    @DecimalMax(value = "5.0", message = "Rating rate cannot exceed 5.0")
    private Double rate;

    @Min(value = 0, message = "Rating count cannot be negative")
    private Integer count;

    public Rating() {
    }

    public Rating(Double rate, Integer count) {
        this.rate = rate;
        this.count = count;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
