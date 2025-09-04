package com.example.employee_management.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonPropertyOrder({
        "PageNumber",
        "PageSize",
        "TotalNumberOfPages",
        "TotalNumberOfRecords",
        "NextPageUrl",
        "Results",
        "Messages"
})
public class PagedResponse<T> {
    private int PageNumber;
    private int PageSize;
    private int TotalNumberOfPages;
    private long TotalNumberOfRecords;
    private String NextPageUrl;
    private List<T> Results;
    private List<String> Messages;

}
