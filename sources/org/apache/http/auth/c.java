package org.apache.http.auth;

/* JADX INFO: compiled from: AuthScheme.java */
/* JADX INFO: loaded from: classes2.dex */
public interface c {
    void b(org.apache.http.d dVar) throws MalformedChallengeException;

    boolean c();

    @Deprecated
    org.apache.http.d d(l lVar, org.apache.http.o oVar) throws AuthenticationException;

    String e();

    boolean f();

    String g();
}
