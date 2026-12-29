package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: BasicScheme.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends o {
    private static final long serialVersionUID = -1931571557597830536L;
    private boolean i;

    public b(Charset charset) {
        super(charset);
        this.i = false;
    }

    @Override // org.apache.http.impl.auth.a, org.apache.http.auth.k
    public org.apache.http.d a(org.apache.http.auth.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        org.apache.http.j0.a.i(lVar, "Credentials");
        org.apache.http.j0.a.i(oVar, "HTTP request");
        StringBuilder sb = new StringBuilder();
        sb.append(lVar.b().getName());
        sb.append(":");
        sb.append(lVar.a() == null ? "null" : lVar.a());
        byte[] bArrF = new org.apache.commons.codec.b.a(0).f(org.apache.http.j0.f.b(sb.toString(), j(oVar)));
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(32);
        if (h()) {
            dVar.b("Proxy-Authorization");
        } else {
            dVar.b("Authorization");
        }
        dVar.b(": Basic ");
        dVar.e(bArrF, 0, bArrF.length);
        return new org.apache.http.f0.p(dVar);
    }

    @Override // org.apache.http.impl.auth.a, org.apache.http.auth.c
    public void b(org.apache.http.d dVar) throws MalformedChallengeException {
        super.b(dVar);
        this.i = true;
    }

    @Override // org.apache.http.auth.c
    public boolean c() {
        return this.i;
    }

    @Override // org.apache.http.auth.c
    @Deprecated
    public org.apache.http.d d(org.apache.http.auth.l lVar, org.apache.http.o oVar) throws AuthenticationException {
        return a(lVar, oVar, new org.apache.http.i0.a());
    }

    @Override // org.apache.http.auth.c
    public boolean f() {
        return false;
    }

    @Override // org.apache.http.auth.c
    public String g() {
        return "basic";
    }

    @Override // org.apache.http.impl.auth.a
    public String toString() {
        return "BASIC [complete=" + this.i + "]";
    }

    public b() {
        this(org.apache.http.b.f12437b);
    }
}
