package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class AdminStatsDTO {
    private long totalUsers;
    private long totalParents;
    private long totalBabysitters;
    private long totalBookings;
    private long pendingBookings;
    private long approvedBookings;
    private long completedBookings;
    private double totalRevenue;
}

