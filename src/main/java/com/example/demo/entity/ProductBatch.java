package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "product_batch_tbl")
public class ProductBatch {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(name="manufacture_date")
	private LocalDate manufacture_date;
	
	@Column(name="expiry_date")
	private LocalDate expiry_date;
	
	@Column(name="received_quantity")
	private int received_quantity;
	
	@Column(name="remaing_quantity")
	private int remaing_quantity;
	
	@Column(name="unit_cost")
	private BigDecimal unit_cost;
	
	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;
	
	@OneToMany(mappedBy = "productBatch")
	private List<SaleOrderItemBatch> saleOrderItemBatchs=new ArrayList<>();
	
	@OneToMany(mappedBy = "productBatch")
	private List<PurchaseReceiptItem> purchaseReceiptItems=new ArrayList<>();
	
}
