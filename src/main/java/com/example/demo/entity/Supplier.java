package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "supplier_tbl")
public class Supplier {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	private String supplierName;
	private String email;
	private String phoneNumber;
	private String address;
	
	@OneToMany(mappedBy = "supplier")
	private List<PurchaseOrder> purchaseOrders = new ArrayList<>();
	
	
	
}
