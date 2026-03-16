package com.example.medicalsuppliesmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inventory_transactions")
public class InventoryTransaction extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id ;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
     @JoinColumn( name =  " supply_id "  , nullable = false )
    private Supply supply ;

    @Enumerated(EnumType.STRING)
    @Column( name = "type" , nullable = false , length =  20)
    private TransactionType type ;

    @Column( name = "amount", nullable = false)
    private Integer amount ;

    @Column(name = "quantity_before" , nullable = false)
    private Integer quantityBefore ;

    @Column( name = "quantity_after" ,nullable = false)
    private Integer quantityAfter ;

    @Column(name = "note", length = 500)
    private String note;

    @PrePersist
    public void prePersist() {
        if ( amount == null || amount <= 0 ) {
            throw new IllegalArgumentException(" amount must be greateed than  0") ;

        }
    }



}
