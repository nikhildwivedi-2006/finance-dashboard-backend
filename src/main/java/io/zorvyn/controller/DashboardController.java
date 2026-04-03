package io.zorvyn.controller;

import io.zorvyn.dto.response.DashboardSummaryResponse;
import io.zorvyn.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    /**
     * Returns a complete financial summary for the logged in user.
     * Includes total income, total expense, net balance,
     * category wise totals and recent activity.
     * All authenticated users can access this endpoint.
     */
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<DashboardSummaryResponse> getSummary(Authentication authentication) {
        return ResponseEntity.ok(dashboardService.getSummary(authentication.getName()));
    }
}