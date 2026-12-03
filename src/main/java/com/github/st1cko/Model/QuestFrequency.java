package com.github.st1cko.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public enum QuestFrequency {
    ONE_TIME {
        @Override 
        public LocalDate getNextReset(LocalDate current) {
            return LocalDate.MAX;
        }
    },
    WEEKLY {
        @Override 
        public LocalDate getNextReset(LocalDate current) {
            return current.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        }
    },
    MONTHLY {
        @Override 
        public LocalDate getNextReset(LocalDate current) {
            return current.with(TemporalAdjusters.firstDayOfNextMonth());
        }
    };

    public abstract LocalDate getNextReset(LocalDate current);
}
