package com.jbs.hk.c.i.v;

/* JADX INFO: compiled from: Data.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.u.c("id")
    @com.google.gson.u.a
    private long f11143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.u.c("attributes")
    @com.google.gson.u.a
    private d f11144b;

    public d a() {
        return this.f11144b;
    }

    public void b(d dVar) {
        this.f11144b = dVar;
    }

    public void c(long j) {
        this.f11143a = j;
    }

    public String toString() {
        return "Data{id=" + this.f11143a + ", attributes=" + this.f11144b + '}';
    }
}
