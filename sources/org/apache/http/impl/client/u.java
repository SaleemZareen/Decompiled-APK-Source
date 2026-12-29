package org.apache.http.impl.client;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.ProtocolException;
import org.apache.http.x;

/* JADX INFO: compiled from: RequestWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class u extends org.apache.http.f0.a implements org.apache.http.client.p.n {
    private final org.apache.http.o h;
    private URI i;
    private String j;
    private org.apache.http.v k;
    private int l;

    public u(org.apache.http.o oVar) throws ProtocolException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        this.h = oVar;
        h(oVar.getParams());
        B(oVar.w());
        if (oVar instanceof org.apache.http.client.p.n) {
            org.apache.http.client.p.n nVar = (org.apache.http.client.p.n) oVar;
            this.i = nVar.s();
            this.j = nVar.e();
            this.k = null;
        } else {
            x xVarL = oVar.l();
            try {
                this.i = new URI(xVarL.g());
                this.j = xVarL.e();
                this.k = oVar.a();
            } catch (URISyntaxException e2) {
                throw new ProtocolException("Invalid request URI: " + xVarL.g(), e2);
            }
        }
        this.l = 0;
    }

    public int G() {
        return this.l;
    }

    public org.apache.http.o H() {
        return this.h;
    }

    public void J() {
        this.l++;
    }

    public boolean K() {
        return true;
    }

    public void L() {
        this.f12594f.c();
        B(this.h.w());
    }

    public void N(URI uri) {
        this.i = uri;
    }

    @Override // org.apache.http.n
    public org.apache.http.v a() {
        if (this.k == null) {
            this.k = org.apache.http.g0.f.b(getParams());
        }
        return this.k;
    }

    @Override // org.apache.http.client.p.n
    public String e() {
        return this.j;
    }

    @Override // org.apache.http.client.p.n
    public boolean i() {
        return false;
    }

    @Override // org.apache.http.o
    public x l() {
        org.apache.http.v vVarA = a();
        URI uri = this.i;
        String aSCIIString = uri != null ? uri.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new org.apache.http.f0.m(e(), aSCIIString, vVarA);
    }

    @Override // org.apache.http.client.p.n
    public URI s() {
        return this.i;
    }
}
