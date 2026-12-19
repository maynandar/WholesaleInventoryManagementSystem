package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "product_tbl")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	private String productName;
	
	private BigDecimal sellPrice;
	
	@Enumerated(EnumType.STRING)
	private Unit unit=Unit.DARZON;
	
	private boolean active;
	
	@CreationTimestamp
	@Column(name = "create_at")
	private LocalDate create_at;
	
	@UpdateTimestamp
	@Column(name = "update_at")
	private LocalDate update_at;
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private Category category;
	
	@OneToMany(mappedBy = "product")
	private List<PurchaseOrderItem> purchaseOrderItems=new ArrayList<>();
	
	@OneToMany(mappedBy = "product")
	private List<ProductBatch> productBatchs=new ArrayList<>();
	
	@OneToMany(mappedBy = "product")
	private List<SaleOrderItem> saleOrderItems=new ArrayList<>();
	 
}
