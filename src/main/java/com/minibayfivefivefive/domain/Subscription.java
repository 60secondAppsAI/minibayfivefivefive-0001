package com.minibayfivefivefive.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="subscriptions")
@Getter @Setter @NoArgsConstructor
public class Subscription {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="subscription_id")
	private Integer subscriptionId;
    
  	@Column(name="type")
	private String type;
    
  	@Column(name="expiration_date")
	private Date expirationDate;
    

}
