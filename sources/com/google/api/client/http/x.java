package com.google.api.client.http;

import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamContent.java */
/* JADX INFO: loaded from: classes.dex */
public final class x extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InputStream f7796e;

    public x(String str, InputStream inputStream) {
        super(str);
        this.f7794c = -1L;
        b.d.b.a.d.x.d(inputStream);
        this.f7796e = inputStream;
    }

    @Override // com.google.api.client.http.i
    public long d() {
        return this.f7794c;
    }

    @Override // com.google.api.client.http.i
    public boolean e() {
        return this.f7795d;
    }

    @Override // com.google.api.client.http.b
    public InputStream f() {
        return this.f7796e;
    }

    public x i(boolean z) {
        super.g(z);
        return this;
    }

    public x j(long j) {
        this.f7794c = j;
        return this;
    }

    public x k(boolean z) {
        this.f7795d = z;
        return this;
    }

    @Override // com.google.api.client.http.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public x h(String str) {
        super.h(str);
        return this;
    }
}
