package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.*;
import lombok.Data;

import java.util.List;

@Data
public class FilterRequest {
    private List<QPeriod> q;
    private List<PPeriod> p;
    private List<KPeriod> k;
    private List<Transaction> transactions;
}