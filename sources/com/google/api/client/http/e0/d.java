package com.google.api.client.http.e0;

import b.d.b.a.d.a0;
import b.d.b.a.d.x;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ContentEntity.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends org.apache.http.c0.a {
    private final long i;
    private final a0 j;

    d(long j, a0 a0Var) {
        this.i = j;
        x.d(a0Var);
        this.j = a0Var;
    }

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        if (this.i != 0) {
            this.j.a(outputStream);
        }
    }

    @Override // org.apache.http.j
    public long c() {
        return this.i;
    }

    @Override // org.apache.http.j
    public boolean i() {
        return true;
    }

    @Override // org.apache.http.j
    public boolean l() {
        return false;
    }

    @Override // org.apache.http.j
    public InputStream m() {
        throw new UnsupportedOperationException();
    }
}
