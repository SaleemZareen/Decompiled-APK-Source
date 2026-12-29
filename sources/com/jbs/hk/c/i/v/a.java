package com.jbs.hk.c.i.v;

/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.u.c("Name")
    @com.google.gson.u.a
    private String f11141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.u.c("PartnerImage")
    @com.google.gson.u.a
    private e f11142b;

    public String a() {
        return this.f11141a;
    }

    public e b() {
        return this.f11142b;
    }

    public void c(String str) {
        this.f11141a = str;
    }

    public void d(e eVar) {
        this.f11142b = eVar;
    }

    public String toString() {
        return "Attributes{Name='" + this.f11141a + "', PartnerImage=" + this.f11142b + '}';
    }
}
