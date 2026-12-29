package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicSecureHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends a implements org.apache.http.cookie.b {
    @Override // org.apache.http.impl.cookie.a, org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        return !cVar.c() || fVar.d();
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        mVar.h(true);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "secure";
    }
}
