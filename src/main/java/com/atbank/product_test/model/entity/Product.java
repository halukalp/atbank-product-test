package com.atbank.product_test.model.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;

@SequenceGenerator(name = "PRODUCTS_SEQUENCE", sequenceName = "ATB_PRODUCTS_SEQ", initialValue = 1, allocationSize = 1)
@Data
@Entity
@Table(name = "PRODUCTS")
public class Product
{
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "PRODUCTS_SEQUENCE")
    @Id
    @Column(name = "PRODUCT_ID")
    private Integer productID;

    @Column(length = 120)
    private String name;

    @Column(length = 80)
    private String category;

    private double price;

    private String description;

    private Date created;

    public void setPrice(double price)
    {
        if(price >= 100000)
        {
            this.price = 100000;
        }
        else
        {
            this.price = price;
        }
    }

    @Override
    public String toString() {
        return
                "productID=" + productID +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", description='" + description;
    }
}
