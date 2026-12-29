package org.apache.http.impl.auth;

import java.net.InetAddress;
import java.net.UnknownHostException;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.Oid;

/* JADX INFO: compiled from: GGSSchemeBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends org.apache.http.impl.auth.a {
    private final boolean i;
    private final boolean j;
    private byte[] l;
    private final org.apache.commons.logging.a g = org.apache.commons.logging.h.n(getClass());
    private final org.apache.commons.codec.b.a h = new org.apache.commons.codec.b.a(0);
    private b k = b.UNINITIATED;

    /* JADX INFO: compiled from: GGSSchemeBase.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12638a;

        static {
            int[] iArr = new int[b.values().length];
            f12638a = iArr;
            try {
                iArr[b.UNINITIATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12638a[b.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12638a[b.CHALLENGE_RECEIVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12638a[b.TOKEN_GENERATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: GGSSchemeBase.java */
    enum b {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        TOKEN_GENERATED,
        FAILED
    }

    f(boolean z, boolean z2) {
        this.i = z;
        this.j = z2;
    }

    private String n(String str) throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(str);
        String canonicalHostName = byName.getCanonicalHostName();
        return byName.getHostAddress().contentEquals(canonicalHostName) ? str : canonicalHostName;
    }

    @Override // org.apache.http.impl.auth.a, org.apache.http.auth.k
    public org.apache.http.d a(org.apache.http.auth.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        org.apache.http.l lVarH;
        org.apache.http.j0.a.i(oVar, "HTTP request");
        int i = a.f12638a[this.k.ordinal()];
        if (i == 1) {
            throw new AuthenticationException(g() + " authentication has not been initiated");
        }
        if (i == 2) {
            throw new AuthenticationException(g() + " authentication has failed");
        }
        if (i == 3) {
            try {
                org.apache.http.conn.r.b bVar = (org.apache.http.conn.r.b) eVar.a("http.route");
                if (bVar == null) {
                    throw new AuthenticationException("Connection route is not available");
                }
                if (!h() || (lVarH = bVar.k()) == null) {
                    lVarH = bVar.h();
                }
                String strC = lVarH.c();
                if (this.j) {
                    try {
                        strC = n(strC);
                    } catch (UnknownHostException unused) {
                    }
                }
                if (!this.i) {
                    strC = strC + ":" + lVarH.d();
                }
                if (this.g.d()) {
                    this.g.a("init " + strC);
                }
                this.l = l(this.l, strC, lVar);
                this.k = b.TOKEN_GENERATED;
            } catch (GSSException e2) {
                this.k = b.FAILED;
                if (e2.getMajor() == 9 || e2.getMajor() == 8) {
                    throw new InvalidCredentialsException(e2.getMessage(), e2);
                }
                if (e2.getMajor() == 13) {
                    throw new InvalidCredentialsException(e2.getMessage(), e2);
                }
                if (e2.getMajor() == 10 || e2.getMajor() == 19 || e2.getMajor() == 20) {
                    throw new AuthenticationException(e2.getMessage(), e2);
                }
                throw new AuthenticationException(e2.getMessage());
            }
        } else if (i != 4) {
            throw new IllegalStateException("Illegal state: " + this.k);
        }
        String str = new String(this.h.f(this.l));
        if (this.g.d()) {
            this.g.a("Sending response '" + str + "' back to the auth server");
        }
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(32);
        if (h()) {
            dVar.b("Proxy-Authorization");
        } else {
            dVar.b("Authorization");
        }
        dVar.b(": Negotiate ");
        dVar.b(str);
        return new org.apache.http.f0.p(dVar);
    }

    @Override // org.apache.http.auth.c
    public boolean c() {
        b bVar = this.k;
        return bVar == b.TOKEN_GENERATED || bVar == b.FAILED;
    }

    @Override // org.apache.http.auth.c
    @Deprecated
    public org.apache.http.d d(org.apache.http.auth.l lVar, org.apache.http.o oVar) throws AuthenticationException {
        return a(lVar, oVar, null);
    }

    @Override // org.apache.http.impl.auth.a
    protected void i(org.apache.http.j0.d dVar, int i, int i2) throws MalformedChallengeException {
        String strO = dVar.o(i, i2);
        if (this.g.d()) {
            this.g.a("Received challenge '" + strO + "' from the auth server");
        }
        if (this.k == b.UNINITIATED) {
            this.l = org.apache.commons.codec.b.a.m(strO.getBytes());
            this.k = b.CHALLENGE_RECEIVED;
        } else {
            this.g.a("Authentication already attempted");
            this.k = b.FAILED;
        }
    }

    GSSContext j(GSSManager gSSManager, Oid oid, GSSName gSSName, GSSCredential gSSCredential) throws GSSException {
        GSSContext gSSContextCreateContext = gSSManager.createContext(gSSName.canonicalize(oid), oid, gSSCredential, 0);
        gSSContextCreateContext.requestMutualAuth(true);
        return gSSContextCreateContext;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.ietf.jgss.GSSException */
    protected byte[] k(byte[] bArr, Oid oid, String str, org.apache.http.auth.l lVar) throws GSSException {
        GSSManager gSSManagerM = m();
        GSSContext gSSContextJ = j(gSSManagerM, oid, gSSManagerM.createName("HTTP@" + str, GSSName.NT_HOSTBASED_SERVICE), lVar instanceof org.apache.http.auth.m ? ((org.apache.http.auth.m) lVar).c() : null);
        return bArr != null ? gSSContextJ.initSecContext(bArr, 0, bArr.length) : gSSContextJ.initSecContext(new byte[0], 0, 0);
    }

    protected abstract byte[] l(byte[] bArr, String str, org.apache.http.auth.l lVar) throws GSSException;

    protected GSSManager m() {
        return GSSManager.getInstance();
    }
}
