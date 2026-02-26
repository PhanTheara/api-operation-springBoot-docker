package com.theara.OperationalizationApplication.common.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Metadata {
    private boolean hasNext;
    private long totalUsers;
    private boolean hasPrevious;
    private int currentPage;
    private int pageSize;

}
