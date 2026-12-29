package org.apache.http.cookie;

import java.util.List;

/* JADX INFO: compiled from: CookieSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h {
    void a(c cVar, f fVar) throws MalformedCookieException;

    boolean b(c cVar, f fVar);

    List<c> c(org.apache.http.d dVar, f fVar) throws MalformedCookieException;

    int d();

    org.apache.http.d e();

    List<org.apache.http.d> f(List<c> list);
}
