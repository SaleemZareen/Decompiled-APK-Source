package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicCommentHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends a implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        mVar.u(str);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "comment";
    }
}
