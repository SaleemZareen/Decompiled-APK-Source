package com.jbs.hk.c.i.v;

/* JADX INFO: compiled from: ImageAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.u.c("name")
    @com.google.gson.u.a
    private String f11147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.u.c("formats")
    @com.google.gson.u.a
    private c f11148b;

    public c a() {
        return this.f11148b;
    }

    public void b(c cVar) {
        this.f11148b = cVar;
    }

    public void c(String str) {
        this.f11147a = str;
    }

    public String toString() {
        return "ImageAttributes{name='" + this.f11147a + "', formats=" + this.f11148b + '}';
    }
}
