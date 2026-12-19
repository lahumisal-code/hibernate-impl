package com.example.hibernate_impl.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class EmpAddress {

    private String houseName;
    private String houseNo;
}
