package com.amadin.ems.leaveRequest;

public record LeaveRequestSummaryDto(Long pending, Long approved, Long rejected, Long cancelled, Integer leaveLeft ) {

}
