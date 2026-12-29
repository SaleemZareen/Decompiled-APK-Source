package org.apache.http.impl.conn;

import java.io.IOException;

/* JADX INFO: compiled from: LoggingSessionOutputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class m implements org.apache.http.e0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.e0.g f12737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f12738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12739c;

    public m(org.apache.http.e0.g gVar, r rVar, String str) {
        this.f12737a = gVar;
        this.f12738b = rVar;
        this.f12739c = str == null ? org.apache.http.b.f12437b.name() : str;
    }

    @Override // org.apache.http.e0.g
    public org.apache.http.e0.e a() {
        return this.f12737a.a();
    }

    @Override // org.apache.http.e0.g
    public void b(String str) throws IOException {
        this.f12737a.b(str);
        if (this.f12738b.a()) {
            this.f12738b.f((str + "\r\n").getBytes(this.f12739c));
        }
    }

    @Override // org.apache.http.e0.g
    public void c(org.apache.http.j0.d dVar) throws IOException {
        this.f12737a.c(dVar);
        if (this.f12738b.a()) {
            this.f12738b.f((new String(dVar.g(), 0, dVar.length()) + "\r\n").getBytes(this.f12739c));
        }
    }

    @Override // org.apache.http.e0.g
    public void d(int i) throws IOException {
        this.f12737a.d(i);
        if (this.f12738b.a()) {
            this.f12738b.e(i);
        }
    }

    @Override // org.apache.http.e0.g
    public void e(byte[] bArr, int i, int i2) throws IOException {
        this.f12737a.e(bArr, i, i2);
        if (this.f12738b.a()) {
            this.f12738b.g(bArr, i, i2);
        }
    }

    @Override // org.apache.http.e0.g
    public void flush() throws IOException {
        this.f12737a.flush();
    }
}
