package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import lombok.Data;
import java.util.List;

@Data
public class FilterResponse {
    private List<SavingsByDate> savingsByDates;
}