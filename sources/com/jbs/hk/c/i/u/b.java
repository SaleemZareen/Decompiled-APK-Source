package com.jbs.hk.c.i.u;

import com.google.gson.u.c;

/* JADX INFO: compiled from: InvestmentPlan.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("id")
    @com.google.gson.u.a
    private long f11139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("attributes")
    @com.google.gson.u.a
    private a f11140b;

    public a a() {
        return this.f11140b;
    }

    public long b() {
        return this.f11139a;
    }

    public void c(a aVar) {
        this.f11140b = aVar;
    }

    public void d(long j) {
        this.f11139a = j;
    }

    public String toString() {
        return "InvestmentPlan{id=" + this.f11139a + ", attributes=" + this.f11140b + '}';
    }
}
