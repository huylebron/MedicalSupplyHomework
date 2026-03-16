package com.example.medicalsuppliesmanagement.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Length;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "supplies")
public class Supply extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name" , nullable = false , length = 100)
    private String name ;

    @Column(name = "description" , length = 255)
    private String description ;

    @Column(name = "specification", length = 500)
    private String specification;

    @Column(name = "provider", nullable = false, length = 255)
    private String provider;



    @Column(name = "unit" , nullable = false , length = 500)
    private String unit ;


    @Builder.Default
    @Setter(AccessLevel.NONE)
    @Column(name = "quantity", nullable = false)
    private Integer quantity = 0;

    @Builder.Default
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Builder.Default
    @OneToMany(mappedBy = "supply" , cascade = CascadeType.ALL , orphanRemoval =false)
    private List<InventoryTransaction> transactions = new ArrayList<>() ;
    @PrePersist
    public void prePersist() {
        if (quantity == null) {
            quantity = 0;
        }
        if (isDeleted == null) {
            isDeleted = false;
        }
    }

        public void incrementQuantity(int amount) {
            quantity += amount;
        }

        public void decreaseQuantity( int amount ){
        quantity-= amount ;

    }

    public void softDelete() {
        isDeleted = true;
    }









}
