package com.savvi.rangedatepicker;

import java.util.Date;

/* JADX INFO: compiled from: MonthCellDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f11308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11313f;
    private boolean g;
    private boolean h;
    private boolean i;
    private o j;

    f(Date date, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, o oVar) {
        this.f11308a = date;
        this.f11310c = z;
        this.f11313f = z2;
        this.g = z5;
        this.f11311d = z3;
        this.f11312e = z4;
        this.f11309b = i;
        this.j = oVar;
    }

    public Date a() {
        return this.f11308a;
    }

    public o b() {
        return this.j;
    }

    public int c() {
        return this.f11309b;
    }

    public boolean d() {
        return this.f11310c;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.f11313f;
    }

    public boolean g() {
        return this.f11311d;
    }

    public boolean h() {
        return this.f11312e;
    }

    public boolean i() {
        return this.i;
    }

    public void j(boolean z) {
        this.g = z;
    }

    public void k(o oVar) {
        this.j = oVar;
    }

    public void l(boolean z) {
        this.f11311d = z;
    }

    public void m(boolean z) {
        this.i = z;
    }

    public String toString() {
        return "MonthCellDescriptor{date=" + this.f11308a + ", value=" + this.f11309b + ", isCurrentMonth=" + this.f11310c + ", isSelected=" + this.f11311d + ", isToday=" + this.f11312e + ", isSelectable=" + this.f11313f + ", isHighlighted=" + this.g + ", rangeState=" + this.j + "isDeactivated=" + this.h + '}';
    }
}
