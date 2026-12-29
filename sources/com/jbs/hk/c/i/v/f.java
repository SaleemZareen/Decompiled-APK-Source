package com.jbs.hk.c.i.v;

/* JADX INFO: compiled from: PartnersResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.u.c("id")
    @com.google.gson.u.a
    private long f11150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.u.c("attributes")
    @com.google.gson.u.a
    private a f11151b;

    public a a() {
        return this.f11151b;
    }

    public long b() {
        return this.f11150a;
    }

    public void c(a aVar) {
        this.f11151b = aVar;
    }

    public void d(long j) {
        this.f11150a = j;
    }

    public String toString() {
        return "PartnersResponse{id=" + this.f11150a + ", attributes=" + this.f11151b + '}';
    }
}
