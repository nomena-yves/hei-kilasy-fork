package hei.school;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class LatePenalty {

    private LatePenalty() {
    }

    public static long lateDays(LocalDate deadline, LocalDateTime submittedAt) {
        if (deadline == null) {
            return 0; // exercice sans échéance : pas de pénalité
        }
        LocalDateTime cutoff = deadline.plusDays(1).atStartOfDay();
        if (submittedAt.isBefore(cutoff)) {
            return 0;
        }
        long seconds = Duration.between(cutoff, submittedAt).getSeconds();
        return Math.max(1, (seconds + 86_399) / 86_400);
    }

    public static LocalDate date(Object sqlDate) {
        return sqlDate == null ? null : ((java.sql.Date) sqlDate).toLocalDate();
    }

    public static int percent(LocalDate deadline, LocalDateTime submittedAt) {
        return (int) Math.min(50, lateDays(deadline, submittedAt) * 10);
    }

    public static BigDecimal factor(LocalDate deadline, LocalDateTime submittedAt) {
        return BigDecimal.valueOf(100 - percent(deadline, submittedAt), 2);
    }
}