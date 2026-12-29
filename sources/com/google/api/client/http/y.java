package com.google.api.client.http;

import java.io.IOException;

/* JADX INFO: compiled from: LowLevelHttpRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7797a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.d.b.a.d.a0 f7800d;

    public abstract void a(String str, String str2) throws IOException;

    public abstract z b() throws IOException;

    public final String c() {
        return this.f7798b;
    }

    public final long d() {
        return this.f7797a;
    }

    public final String e() {
        return this.f7799c;
    }

    public final b.d.b.a.d.a0 f() {
        return this.f7800d;
    }

    public final void g(String str) throws IOException {
        this.f7798b = str;
    }

    public final void h(long j) throws IOException {
        this.f7797a = j;
    }

    public final void i(String str) throws IOException {
        this.f7799c = str;
    }

    public final void j(b.d.b.a.d.a0 a0Var) throws IOException {
        this.f7800d = a0Var;
    }

    public void k(int i, int i2) throws IOException {
    }
}
