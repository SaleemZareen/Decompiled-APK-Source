package org.apache.http.c0;

import org.apache.http.j;

/* JADX INFO: compiled from: AbstractHttpEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected org.apache.http.d f12442f;
    protected org.apache.http.d g;
    protected boolean h;

    protected a() {
    }

    @Override // org.apache.http.j
    public org.apache.http.d d() {
        return this.g;
    }

    public void e(boolean z) {
        this.h = z;
    }

    @Override // org.apache.http.j
    public boolean g() {
        return this.h;
    }

    public void h(String str) {
        p(str != null ? new org.apache.http.f0.b("Content-Encoding", str) : null);
    }

    @Override // org.apache.http.j
    public org.apache.http.d k() {
        return this.f12442f;
    }

    public void p(org.apache.http.d dVar) {
        this.g = dVar;
    }

    public void q(String str) {
        r(str != null ? new org.apache.http.f0.b("Content-Type", str) : null);
    }

    public void r(org.apache.http.d dVar) {
        this.f12442f = dVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        if (this.f12442f != null) {
            sb.append("Content-Type: ");
            sb.append(this.f12442f.getValue());
            sb.append(',');
        }
        if (this.g != null) {
            sb.append("Content-Encoding: ");
            sb.append(this.g.getValue());
            sb.append(',');
        }
        long jC = c();
        if (jC >= 0) {
            sb.append("Content-Length: ");
            sb.append(jC);
            sb.append(',');
        }
        sb.append("Chunked: ");
        sb.append(this.h);
        sb.append(']');
        return sb.toString();
    }
}
