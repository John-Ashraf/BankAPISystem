package com.example.banksystem.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.util.*;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Branch {
    @Id
    @GeneratedValue
    private Long branchId;
    @NotNull
    private String branchName;
    @Column(unique = true,nullable = false)
    private String BranchCode;
    private String address;


    @OneToMany(cascade = CascadeType.ALL,mappedBy = "branch")
    @JsonBackReference
    List<User> users=new ArrayList<>();


}
