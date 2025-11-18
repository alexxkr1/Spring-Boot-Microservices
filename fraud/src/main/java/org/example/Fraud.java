package org.example;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@Table(name = "fraud")
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Fraud {

    @Id
    @SequenceGenerator(
            name = "fraud_id_sequence",
            sequenceName = "fraud_id_sequence"
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fraud_id_sequence")
    private Integer id;

    @Column(name = "is_fraudster")
    private Boolean isFraudster;

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
