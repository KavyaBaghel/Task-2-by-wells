package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Security {
@Id @GeneratedValue() private long securityId;
@Column(nullable=false) private String name;
@Column(nullable=false) private String category;
@Column(nullable=false) private LocalDate purchaseDate;
@Column(nullable=false) private BigDecimal purchasePrice;
@Column(nullable=false) private int quantity;
@ManyToOne @JoinColumn(name="portfolio_id", nullable=false) private Portfolio portfolio;
protected Security(){}
}
