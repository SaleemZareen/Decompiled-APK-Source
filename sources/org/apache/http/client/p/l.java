package org.apache.http.client.p;

import java.net.URI;
import org.apache.http.v;
import org.apache.http.x;

/* JADX INFO: compiled from: HttpRequestBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends b implements n, d {
    private v j;
    private URI k;
    private org.apache.http.client.n.a l;

    public void J(org.apache.http.client.n.a aVar) {
        this.l = aVar;
    }

    public void K(v vVar) {
        this.j = vVar;
    }

    public void L(URI uri) {
        this.k = uri;
    }

    @Override // org.apache.http.n
    public v a() {
        v vVar = this.j;
        return vVar != null ? vVar : org.apache.http.g0.f.b(getParams());
    }

    public abstract String e();

    @Override // org.apache.http.o
    public x l() {
        String strE = e();
        v vVarA = a();
        URI uriS = s();
        String aSCIIString = uriS != null ? uriS.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new org.apache.http.f0.m(strE, aSCIIString, vVarA);
    }

    @Override // org.apache.http.client.p.d
    public org.apache.http.client.n.a m() {
        return this.l;
    }

    @Override // org.apache.http.client.p.n
    public URI s() {
        return this.k;
    }

    public String toString() {
        return e() + " " + s() + " " + a();
    }
}
