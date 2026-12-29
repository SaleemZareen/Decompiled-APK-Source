package org.apache.http.client.r;

import java.util.Queue;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.k;
import org.apache.http.auth.l;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestAuthenticationBase.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
abstract class d implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final org.apache.commons.logging.a f12491f = org.apache.commons.logging.h.n(getClass());

    /* JADX INFO: compiled from: RequestAuthenticationBase.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12492a;

        static {
            int[] iArr = new int[org.apache.http.auth.b.values().length];
            f12492a = iArr;
            try {
                iArr[org.apache.http.auth.b.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12492a[org.apache.http.auth.b.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12492a[org.apache.http.auth.b.CHALLENGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private org.apache.http.d b(org.apache.http.auth.c cVar, l lVar, o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        org.apache.http.j0.b.b(cVar, "Auth scheme");
        return cVar instanceof k ? ((k) cVar).a(lVar, oVar, eVar) : cVar.d(lVar, oVar);
    }

    private void c(org.apache.http.auth.c cVar) {
        org.apache.http.j0.b.b(cVar, "Auth scheme");
    }

    void d(org.apache.http.auth.h hVar, o oVar, org.apache.http.i0.e eVar) {
        org.apache.http.auth.c cVarB = hVar.b();
        l lVarC = hVar.c();
        int i = a.f12492a[hVar.d().ordinal()];
        if (i != 1) {
            if (i == 2) {
                c(cVarB);
                if (cVarB.f()) {
                    return;
                }
            } else if (i == 3) {
                Queue<org.apache.http.auth.a> queueA = hVar.a();
                if (queueA != null) {
                    while (!queueA.isEmpty()) {
                        org.apache.http.auth.a aVarRemove = queueA.remove();
                        org.apache.http.auth.c cVarA = aVarRemove.a();
                        l lVarB = aVarRemove.b();
                        hVar.h(cVarA, lVarB);
                        if (this.f12491f.d()) {
                            this.f12491f.a("Generating response to an authentication challenge using " + cVarA.g() + " scheme");
                        }
                        try {
                            oVar.q(b(cVarA, lVarB, oVar, eVar));
                            return;
                        } catch (AuthenticationException e2) {
                            if (this.f12491f.c()) {
                                this.f12491f.f(cVarA + " authentication error: " + e2.getMessage());
                            }
                        }
                    }
                    return;
                }
                c(cVarB);
            }
            if (cVarB != null) {
                try {
                    oVar.q(b(cVarB, lVarC, oVar, eVar));
                } catch (AuthenticationException e3) {
                    if (this.f12491f.e()) {
                        this.f12491f.h(cVarB + " authentication error: " + e3.getMessage());
                    }
                }
            }
        }
    }
}
