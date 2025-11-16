package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.AdminStatsDTO;
import com.rajnibhatia.smartbabysitting.model.*;
import com.rajnibhatia.smartbabysitting.model.enums.Role;
import com.rajnibhatia.smartbabysitting.model.enums.BookingStatus;
import com.rajnibhatia.smartbabysitting.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepo;
    private final BabysitterProfileRepository babysitterRepo;
    private final BookingRepository bookingRepo;
    private final PaymentRepository paymentRepo;

    // ---------------------------------------------------------
    // ADMIN LOGIN
    // ---------------------------------------------------------
    public String login(String email, String password) {
        User admin = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (!admin.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not an admin");
        }

        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        return "Login successful";
    }

    // ---------------------------------------------------------
    // APPROVE BABYSITTER
    // ---------------------------------------------------------
    public void approveBabysitter(Long id) {
        BabysitterProfile sitter = babysitterRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Babysitter not found"));

        sitter.setApproved(true);
        babysitterRepo.save(sitter);
    }

    // ---------------------------------------------------------
    // SUSPEND USER
    // ---------------------------------------------------------
    public void suspendUser(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setSuspended(true);
        userRepo.save(user);
    }

    // ---------------------------------------------------------
    // UNSUSPEND USER
    // ---------------------------------------------------------
    public void unsuspendUser(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setSuspended(false);
        userRepo.save(user);
    }

    // ---------------------------------------------------------
    // DELETE USER
    // ---------------------------------------------------------
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    // ---------------------------------------------------------
    // DASHBOARD STATS
    // ---------------------------------------------------------
    public AdminStatsDTO getAdminStats() {

        AdminStatsDTO stats = new AdminStatsDTO();

        stats.setTotalUsers(userRepo.count());
    // countByRole may not exist on repository; compute manually
    stats.setTotalParents((int) userRepo.findAll().stream().filter(u -> u.getRole() == Role.PARENT).count());
    stats.setTotalBabysitters((int) userRepo.findAll().stream().filter(u -> u.getRole() == Role.BABYSITTER).count());
        stats.setTotalBookings(bookingRepo.count());

    stats.setPendingBookings((int) bookingRepo.findAll().stream().filter(b -> b.getStatus() == BookingStatus.PENDING).count());
    stats.setApprovedBookings((int) bookingRepo.findAll().stream().filter(b -> b.getStatus() == BookingStatus.APPROVED).count());
    stats.setCompletedBookings((int) bookingRepo.findAll().stream().filter(b -> b.getStatus() == BookingStatus.COMPLETED).count());

    double total = paymentRepo.findAll().stream().mapToDouble(p -> p.getAmount()).sum();
    stats.setTotalRevenue(total);

        return stats;
    }
}

