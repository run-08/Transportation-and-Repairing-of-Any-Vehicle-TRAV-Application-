package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

@SuperBuilder
@Data
@Document(collection = "customer")
@NoArgsConstructor
public class TRAVCustomer extends Customer {
}
