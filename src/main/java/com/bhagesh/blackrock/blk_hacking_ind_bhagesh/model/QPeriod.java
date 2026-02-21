package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class QPeriod {
    private double fixed;
    private LocalDateTime start;
    private LocalDateTime end;
}