package com.savvi.rangedatepicker;

import java.util.Date;

/* JADX INFO: compiled from: MonthDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11316c;

    public g(int i, int i2, Date date, String str) {
        this.f11314a = i;
        this.f11315b = i2;
        this.f11316c = str;
    }

    public String a() {
        return this.f11316c;
    }

    public int b() {
        return this.f11314a;
    }

    public int c() {
        return this.f11315b;
    }

    public String toString() {
        return "MonthDescriptor{label='" + this.f11316c + "', month=" + this.f11314a + ", year=" + this.f11315b + '}';
    }
}
