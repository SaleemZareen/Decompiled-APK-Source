package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: RFC2965CommentUrlAttributeHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b0 implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
    }

    @Override // org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        return true;
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        if (mVar instanceof org.apache.http.cookie.l) {
            ((org.apache.http.cookie.l) mVar).v(str);
        }
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "commenturl";
    }
}
