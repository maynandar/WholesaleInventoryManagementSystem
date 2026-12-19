package com.example.demo.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "sale_order_item_batch_tbl")
public class SaleOrderItemBatch {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	
	@Column(name = "quantity_sold")
	private int quantity_sold;
	

	@ManyToOne
	@JoinColumn(name = "sale_order_item_id")
	private SaleOrderItem saleOrderItem;
	
	@ManyToOne
	@JoinColumn(name="product_batch_id")
	private ProductBatch productBatch;

}
