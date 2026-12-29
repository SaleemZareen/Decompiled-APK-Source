package org.apache.http.f0;

import org.apache.http.x;

/* JADX INFO: compiled from: BasicHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends a implements org.apache.http.o {
    private final String h;
    private final String i;
    private x j;

    public g(String str, String str2, org.apache.http.v vVar) {
        this(new m(str, str2, vVar));
    }

    @Override // org.apache.http.n
    public org.apache.http.v a() {
        return l().a();
    }

    @Override // org.apache.http.o
    public x l() {
        if (this.j == null) {
            this.j = new m(this.h, this.i, org.apache.http.t.k);
        }
        return this.j;
    }

    public String toString() {
        return this.h + ' ' + this.i + ' ' + this.f12594f;
    }

    public g(x xVar) {
        org.apache.http.j0.a.i(xVar, "Request line");
        this.j = xVar;
        this.h = xVar.e();
        this.i = xVar.g();
    }
}
