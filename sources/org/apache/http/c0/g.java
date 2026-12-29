package org.apache.http.c0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.j;

/* JADX INFO: compiled from: HttpEntityWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected j f12444f;

    public g(j jVar) {
        org.apache.http.j0.a.i(jVar, "Wrapped entity");
        this.f12444f = jVar;
    }

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        this.f12444f.a(outputStream);
    }

    @Override // org.apache.http.j
    public long c() {
        return this.f12444f.c();
    }

    @Override // org.apache.http.j
    public org.apache.http.d d() {
        return this.f12444f.d();
    }

    @Override // org.apache.http.j
    public boolean g() {
        return this.f12444f.g();
    }

    @Override // org.apache.http.j
    public boolean i() {
        return this.f12444f.i();
    }

    @Override // org.apache.http.j
    public org.apache.http.d k() {
        return this.f12444f.k();
    }

    @Override // org.apache.http.j
    public boolean l() {
        return this.f12444f.l();
    }

    @Override // org.apache.http.j
    public InputStream m() throws IOException {
        return this.f12444f.m();
    }
}
