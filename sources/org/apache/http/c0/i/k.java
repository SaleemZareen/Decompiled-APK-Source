package org.apache.http.c0.i;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: MultipartFormEntity.java */
/* JADX INFO: loaded from: classes2.dex */
class k implements org.apache.http.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f12469f;
    private final org.apache.http.d g;
    private final long h;

    k(a aVar, String str, long j) {
        this.f12469f = aVar;
        this.g = new org.apache.http.f0.b("Content-Type", str);
        this.h = j;
    }

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        this.f12469f.l(outputStream);
    }

    @Override // org.apache.http.j
    public long c() {
        return this.h;
    }

    @Override // org.apache.http.j
    public org.apache.http.d d() {
        return null;
    }

    @Override // org.apache.http.j
    public boolean g() {
        return !l();
    }

    @Override // org.apache.http.j
    public boolean i() {
        return !l();
    }

    @Override // org.apache.http.j
    public org.apache.http.d k() {
        return this.g;
    }

    @Override // org.apache.http.j
    public boolean l() {
        return this.h != -1;
    }

    @Override // org.apache.http.j
    public InputStream m() throws IOException {
        throw new UnsupportedOperationException("Multipart form entity does not implement #getContent()");
    }
}
