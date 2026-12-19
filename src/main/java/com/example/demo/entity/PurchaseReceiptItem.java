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
@Table(name = "purchase_receipt_item_tbl")
public class PurchaseReceiptItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(name = "received_quantity")
	private int received_quantity;
	
	@ManyToOne
	@JoinColumn(name = "purchase_receipt_id")
	private PurchaseReceipt purchaseReceipt;
	
	@ManyToOne
	@JoinColumn(name = "purchase_order_item_id")
	private PurchaseOrderItem purchaseOrderItem;

	@ManyToOne
	@JoinColumn(name = "product_batch_id")
	private ProductBatch productBatch;

}
