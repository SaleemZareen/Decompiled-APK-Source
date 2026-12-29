package org.apache.http.impl.auth;

import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: HttpAuthenticator.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12640a;

    /* JADX INFO: compiled from: HttpAuthenticator.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12641a;

        static {
            int[] iArr = new int[org.apache.http.auth.b.values().length];
            f12641a = iArr;
            try {
                iArr[org.apache.http.auth.b.CHALLENGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12641a[org.apache.http.auth.b.HANDSHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12641a[org.apache.http.auth.b.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12641a[org.apache.http.auth.b.FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12641a[org.apache.http.auth.b.UNCHALLENGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public g(org.apache.commons.logging.a aVar) {
        this.f12640a = aVar == null ? org.apache.commons.logging.h.n(getClass()) : aVar;
    }

    public boolean a(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.client.c cVar, org.apache.http.auth.h hVar, org.apache.http.i0.e eVar) {
        Queue<org.apache.http.auth.a> queueB;
        try {
            if (this.f12640a.d()) {
                this.f12640a.a(lVar.g() + " requested authentication");
            }
            Map<String, org.apache.http.d> mapA = cVar.a(lVar, qVar, eVar);
            if (mapA.isEmpty()) {
                this.f12640a.a("Response contains no authentication challenges");
                return false;
            }
            org.apache.http.auth.c cVarB = hVar.b();
            int i = a.f12641a[hVar.d().ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    hVar.e();
                } else {
                    if (i == 4) {
                        return false;
                    }
                    if (i != 5) {
                    }
                }
                queueB = cVar.b(mapA, lVar, qVar, eVar);
                if (queueB != null || queueB.isEmpty()) {
                    return false;
                }
                if (this.f12640a.d()) {
                    this.f12640a.a("Selected authentication options: " + queueB);
                }
                hVar.f(org.apache.http.auth.b.CHALLENGED);
                hVar.g(queueB);
                return true;
            }
            if (cVarB == null) {
                this.f12640a.a("Auth scheme is null");
                cVar.e(lVar, null, eVar);
                hVar.e();
                hVar.f(org.apache.http.auth.b.FAILURE);
                return false;
            }
            if (cVarB != null) {
                org.apache.http.d dVar = mapA.get(cVarB.g().toLowerCase(Locale.ROOT));
                if (dVar != null) {
                    this.f12640a.a("Authorization challenge processed");
                    cVarB.b(dVar);
                    if (!cVarB.c()) {
                        hVar.f(org.apache.http.auth.b.HANDSHAKE);
                        return true;
                    }
                    this.f12640a.a("Authentication failed");
                    cVar.e(lVar, hVar.b(), eVar);
                    hVar.e();
                    hVar.f(org.apache.http.auth.b.FAILURE);
                    return false;
                }
                hVar.e();
            }
            queueB = cVar.b(mapA, lVar, qVar, eVar);
            if (queueB != null) {
            }
            return false;
        } catch (MalformedChallengeException e2) {
            if (this.f12640a.c()) {
                this.f12640a.f("Malformed challenge: " + e2.getMessage());
            }
            hVar.e();
            return false;
        }
    }

    public boolean b(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.client.c cVar, org.apache.http.auth.h hVar, org.apache.http.i0.e eVar) {
        if (cVar.c(lVar, qVar, eVar)) {
            this.f12640a.a("Authentication required");
            if (hVar.d() == org.apache.http.auth.b.SUCCESS) {
                cVar.e(lVar, hVar.b(), eVar);
            }
            return true;
        }
        int i = a.f12641a[hVar.d().ordinal()];
        if (i == 1 || i == 2) {
            this.f12640a.a("Authentication succeeded");
            hVar.f(org.apache.http.auth.b.SUCCESS);
            cVar.d(lVar, hVar.b(), eVar);
            return false;
        }
        if (i == 3) {
            return false;
        }
        hVar.f(org.apache.http.auth.b.UNCHALLENGED);
        return false;
    }
}
