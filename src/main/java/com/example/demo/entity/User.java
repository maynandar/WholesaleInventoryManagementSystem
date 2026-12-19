 package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "user_tbl")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	private String username;
	private String password;
	private String email;
	private boolean active;
	
	@ManyToMany
	@JoinTable(name = "user_role_tbl",
	joinColumns =@JoinColumn(name= "user_id"),
			     inverseJoinColumns = @JoinColumn(name = "role_id"))
	private List<Role> roles=new ArrayList<>();
	
	@OneToMany(mappedBy = "createdBy")
	private List<PurchaseOrder> createdPurchaseOrders = new ArrayList<>();

	@OneToMany(mappedBy = "reviewedBy")
	private List<PurchaseOrder> reviewedPurchaseOrders = new ArrayList<>();
	
	@OneToMany(mappedBy = "received_by")
	private List<PurchaseReceipt> purchaseReceipts=new ArrayList<>();
	
	@OneToMany(mappedBy = "created_by")
	private List<SaleOrder> saleOrders=new ArrayList<>();
	
	
}
