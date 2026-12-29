package org.apache.http.impl.auth;

import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: NTLMScheme.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends org.apache.http.impl.auth.a {
    private final k g;
    private a h;
    private String i;

    /* JADX INFO: compiled from: NTLMScheme.java */
    enum a {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        MSG_TYPE1_GENERATED,
        MSG_TYPE2_RECEVIED,
        MSG_TYPE3_GENERATED,
        FAILED
    }

    public m(k kVar) {
        org.apache.http.j0.a.i(kVar, "NTLM engine");
        this.g = kVar;
        this.h = a.UNINITIATED;
        this.i = null;
    }

    @Override // org.apache.http.auth.c
    public boolean c() {
        a aVar = this.h;
        return aVar == a.MSG_TYPE3_GENERATED || aVar == a.FAILED;
    }

    @Override // org.apache.http.auth.c
    public org.apache.http.d d(org.apache.http.auth.l lVar, org.apache.http.o oVar) throws AuthenticationException {
        String strA;
        try {
            org.apache.http.auth.n nVar = (org.apache.http.auth.n) lVar;
            a aVar = this.h;
            if (aVar == a.FAILED) {
                throw new AuthenticationException("NTLM authentication failed");
            }
            if (aVar == a.CHALLENGE_RECEIVED) {
                strA = this.g.b(nVar.c(), nVar.e());
                this.h = a.MSG_TYPE1_GENERATED;
            } else {
                if (aVar != a.MSG_TYPE2_RECEVIED) {
                    throw new AuthenticationException("Unexpected state: " + this.h);
                }
                strA = this.g.a(nVar.d(), nVar.a(), nVar.c(), nVar.e(), this.i);
                this.h = a.MSG_TYPE3_GENERATED;
            }
            org.apache.http.j0.d dVar = new org.apache.http.j0.d(32);
            if (h()) {
                dVar.b("Proxy-Authorization");
            } else {
                dVar.b("Authorization");
            }
            dVar.b(": NTLM ");
            dVar.b(strA);
            return new org.apache.http.f0.p(dVar);
        } catch (ClassCastException unused) {
            throw new InvalidCredentialsException("Credentials cannot be used for NTLM authentication: " + lVar.getClass().getName());
        }
    }

    @Override // org.apache.http.auth.c
    public String e() {
        return null;
    }

    @Override // org.apache.http.auth.c
    public boolean f() {
        return true;
    }

    @Override // org.apache.http.auth.c
    public String g() {
        return "ntlm";
    }

    @Override // org.apache.http.impl.auth.a
    protected void i(org.apache.http.j0.d dVar, int i, int i2) throws MalformedChallengeException {
        String strO = dVar.o(i, i2);
        this.i = strO;
        if (strO.isEmpty()) {
            if (this.h == a.UNINITIATED) {
                this.h = a.CHALLENGE_RECEIVED;
                return;
            } else {
                this.h = a.FAILED;
                return;
            }
        }
        a aVar = this.h;
        a aVar2 = a.MSG_TYPE1_GENERATED;
        if (aVar.compareTo(aVar2) < 0) {
            this.h = a.FAILED;
            throw new MalformedChallengeException("Out of sequence NTLM response message");
        }
        if (this.h == aVar2) {
            this.h = a.MSG_TYPE2_RECEVIED;
        }
    }

    public m() {
        this(new l());
    }
}
