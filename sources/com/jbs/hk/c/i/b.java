package com.jbs.hk.c.i;

import com.jbs.hk.c.database.Hkb_voucher;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ActivitiesModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<Hkb_voucher> f11067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f11068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f11069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f11070d;

    public b(List<Hkb_voucher> list, double d2, double d3) {
        this.f11067a = list;
        this.f11068b = d2;
        this.f11069c = d3;
    }

    public List<Hkb_voucher> a() {
        return this.f11067a;
    }

    public double b() {
        return this.f11068b;
    }

    public double c() {
        return this.f11070d;
    }

    public double d() {
        return this.f11069c;
    }

    public void e(double d2) {
        this.f11068b = d2;
    }

    public void f(double d2) {
        this.f11070d = d2;
    }

    public void g(double d2) {
        this.f11069c = d2;
    }

    public b() {
        this.f11068b = 0.0d;
        this.f11069c = 0.0d;
        this.f11067a = new ArrayList();
        this.f11070d = 0.0d;
    }
}
