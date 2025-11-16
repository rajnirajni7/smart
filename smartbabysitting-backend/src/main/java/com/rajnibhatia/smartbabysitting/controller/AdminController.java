package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.AdminStatsDTO;
import com.rajnibhatia.smartbabysitting.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // -------------------------------------------------------
    // 1. Admin Login
    // -------------------------------------------------------
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email, @RequestParam String password) {
        return ResponseEntity.ok(adminService.login(email, password));
    }

    // -------------------------------------------------------
    // 2. Approve babysitter
    // -------------------------------------------------------
    @PutMapping("/approve-babysitter/{id}")
    public ResponseEntity<String> approveBabysitter(@PathVariable Long id) {
        adminService.approveBabysitter(id);
        return ResponseEntity.ok("Babysitter approved");
    }

    // -------------------------------------------------------
    // 3. Suspend a user (parent or babysitter)
    // -------------------------------------------------------
    @PutMapping("/suspend-user/{id}")
    public ResponseEntity<String> suspendUser(@PathVariable Long id) {
        adminService.suspendUser(id);
        return ResponseEntity.ok("User suspended");
    }

    // -------------------------------------------------------
    // 4. Unsuspend user
    // -------------------------------------------------------
    @PutMapping("/unsuspend-user/{id}")
    public ResponseEntity<String> unsuspendUser(@PathVariable Long id) {
        adminService.unsuspendUser(id);
        return ResponseEntity.ok("User unsuspended");
    }

    // -------------------------------------------------------
    // 5. Delete user
    // -------------------------------------------------------
    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok("User deleted");
    }

    // -------------------------------------------------------
    // 6. Fetch Admin Dashboard Stats
    // -------------------------------------------------------
    @GetMapping("/stats")
    public ResponseEntity<AdminStatsDTO> getStats() {
        return ResponseEntity.ok(adminService.getAdminStats());
    }
}
