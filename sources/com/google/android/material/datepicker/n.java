package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeSource.java */
/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f7416c = new n(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f7417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f7418b;

    private n(Long l, TimeZone timeZone) {
        this.f7417a = l;
        this.f7418b = timeZone;
    }

    static n c() {
        return f7416c;
    }

    Calendar a() {
        return b(this.f7418b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f7417a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
