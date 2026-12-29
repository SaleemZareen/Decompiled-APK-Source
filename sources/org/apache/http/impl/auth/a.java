package org.apache.http.impl.auth;

import java.util.Locale;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: AuthSchemeBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements org.apache.http.auth.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected org.apache.http.auth.j f12635f;

    @Override // org.apache.http.auth.k
    public org.apache.http.d a(org.apache.http.auth.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        return d(lVar, oVar);
    }

    @Override // org.apache.http.auth.c
    public void b(org.apache.http.d dVar) throws MalformedChallengeException {
        org.apache.http.j0.d dVar2;
        int iC;
        org.apache.http.j0.a.i(dVar, "Header");
        String name = dVar.getName();
        if (name.equalsIgnoreCase("WWW-Authenticate")) {
            this.f12635f = org.apache.http.auth.j.TARGET;
        } else {
            if (!name.equalsIgnoreCase("Proxy-Authenticate")) {
                throw new MalformedChallengeException("Unexpected header name: " + name);
            }
            this.f12635f = org.apache.http.auth.j.PROXY;
        }
        if (dVar instanceof org.apache.http.c) {
            org.apache.http.c cVar = (org.apache.http.c) dVar;
            dVar2 = cVar.q();
            iC = cVar.c();
        } else {
            String value = dVar.getValue();
            if (value == null) {
                throw new MalformedChallengeException("Header value is null");
            }
            dVar2 = new org.apache.http.j0.d(value.length());
            dVar2.b(value);
            iC = 0;
        }
        while (iC < dVar2.length() && org.apache.http.i0.d.a(dVar2.charAt(iC))) {
            iC++;
        }
        int i = iC;
        while (i < dVar2.length() && !org.apache.http.i0.d.a(dVar2.charAt(i))) {
            i++;
        }
        String strN = dVar2.n(iC, i);
        if (strN.equalsIgnoreCase(g())) {
            i(dVar2, i, dVar2.length());
            return;
        }
        throw new MalformedChallengeException("Invalid scheme identifier: " + strN);
    }

    public boolean h() {
        org.apache.http.auth.j jVar = this.f12635f;
        return jVar != null && jVar == org.apache.http.auth.j.PROXY;
    }

    protected abstract void i(org.apache.http.j0.d dVar, int i, int i2) throws MalformedChallengeException;

    public String toString() {
        String strG = g();
        return strG != null ? strG.toUpperCase(Locale.ROOT) : super.toString();
    }
}
