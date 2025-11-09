package com.fptu.hk7.msaccount_se182750.shared.utils;

import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
public class DateUtils {
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }
}
