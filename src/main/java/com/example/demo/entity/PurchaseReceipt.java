package com.example.demo.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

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
@Table(name = "purchase_receipt_tbl")
public class PurchaseReceipt {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(
	        name = "receipt_number",
	        nullable = false,
	        unique = true
	    )
	    private String receipt_number;

	@CreationTimestamp
	@Column(name = "received_date")
	private LocalDate received_date;
	
	@ManyToOne
	@JoinColumn(name = "purchase_order_id")
	private PurchaseOrder purchaseOrder;
	
	@OneToMany(mappedBy = "purchaseReceipt")
	private List<PurchaseReceiptItem> purchaseReceiptItems=new ArrayList<>();
	
	@ManyToOne
	@JoinColumn(name = "received_by")
	private User received_by;
}
