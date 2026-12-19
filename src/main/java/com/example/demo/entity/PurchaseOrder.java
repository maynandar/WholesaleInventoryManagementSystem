package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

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
@Table(name = "purchase_order_tbl")
public class PurchaseOrder {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@CreationTimestamp
	@Column(name = "order_date")
	private LocalDate order_date;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "approval_status")
	private OrderStatus approval_status=OrderStatus.PENDING_APPROVAL;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "receiving_status")
	private ReceivingStatus receiving_status=ReceivingStatus.NOT_RECEIVED;
	
	@Column(name = "review_at")
	private LocalDateTime reviewAt;
	
	@Column(name = "rejection_reason", length = 255)
	private String reject_reason;
	
	
	@ManyToOne
	@JoinColumn(name = "supplier_id", nullable = false)
	private Supplier supplier;

	@ManyToOne
	@JoinColumn(name = "created_by", nullable = false)
	private User createdBy;

	@ManyToOne
	@JoinColumn(name = "reviewed_by")
	private User reviewedBy;
	
	@OneToMany(mappedBy = "purchaseOrder")
	private List<PurchaseOrderItem> purchaseOrderItems=new ArrayList<>();
	
	@OneToMany(mappedBy = "purchaseOrder")
	private List<PurchaseReceipt> purchaseReceipts=new ArrayList<>();
}
