package com.jbs.hk.c.i.u;

import com.google.gson.u.c;

/* JADX INFO: compiled from: InvAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("Title")
    @com.google.gson.u.a
    private String f11136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("Content")
    @com.google.gson.u.a
    private String f11137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11138c;

    public String a() {
        return this.f11137b;
    }

    public String b() {
        return this.f11138c;
    }

    public String c() {
        return this.f11136a;
    }

    public void d(String str) {
        this.f11137b = str;
    }

    public void e(String str) {
        this.f11138c = str;
    }

    public void f(String str) {
        this.f11136a = str;
    }

    public String toString() {
        return "InvAttributes{title='" + this.f11136a + "', content='" + this.f11137b + "'}";
    }
}
