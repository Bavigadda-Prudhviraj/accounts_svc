package org.prudhviraj.accounts_svc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Long customerId;

    private String name;

    @Email(message = "Invalid email format")
    @Column(name = "email")
    private String email;

    @Column(name="mobile_number")
    private String mobileNumber;
}
