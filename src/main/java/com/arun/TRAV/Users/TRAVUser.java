package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;



@Data
@SuperBuilder
@Document(collection = "user")
@NoArgsConstructor
public class TRAVUser extends User{

}
