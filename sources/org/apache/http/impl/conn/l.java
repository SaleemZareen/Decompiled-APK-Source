package org.apache.http.impl.conn;

import java.io.IOException;

/* JADX INFO: compiled from: LoggingSessionInputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class l implements org.apache.http.e0.f, org.apache.http.e0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.e0.f f12733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.http.e0.b f12734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f12735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12736d;

    public l(org.apache.http.e0.f fVar, r rVar, String str) {
        this.f12733a = fVar;
        this.f12734b = fVar instanceof org.apache.http.e0.b ? (org.apache.http.e0.b) fVar : null;
        this.f12735c = rVar;
        this.f12736d = str == null ? org.apache.http.b.f12437b.name() : str;
    }

    @Override // org.apache.http.e0.f
    public org.apache.http.e0.e a() {
        return this.f12733a.a();
    }

    @Override // org.apache.http.e0.f
    public int b(org.apache.http.j0.d dVar) throws IOException {
        int iB = this.f12733a.b(dVar);
        if (this.f12735c.a() && iB >= 0) {
            this.f12735c.c((new String(dVar.g(), dVar.length() - iB, iB) + "\r\n").getBytes(this.f12736d));
        }
        return iB;
    }

    @Override // org.apache.http.e0.b
    public boolean c() {
        org.apache.http.e0.b bVar = this.f12734b;
        if (bVar != null) {
            return bVar.c();
        }
        return false;
    }

    @Override // org.apache.http.e0.f
    public boolean d(int i) throws IOException {
        return this.f12733a.d(i);
    }

    @Override // org.apache.http.e0.f
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f12733a.read(bArr, i, i2);
        if (this.f12735c.a() && i3 > 0) {
            this.f12735c.d(bArr, i, i3);
        }
        return i3;
    }

    @Override // org.apache.http.e0.f
    public int read() throws IOException {
        int i = this.f12733a.read();
        if (this.f12735c.a() && i != -1) {
            this.f12735c.b(i);
        }
        return i;
    }
}
