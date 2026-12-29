package e;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final m[] f11535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m[] f11536f;
    public static final p g;
    public static final p h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f11537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f11538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String[] f11539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String[] f11540d;

    static {
        m mVar = m.q;
        m mVar2 = m.r;
        m mVar3 = m.s;
        m mVar4 = m.k;
        m mVar5 = m.m;
        m mVar6 = m.l;
        m mVar7 = m.n;
        m mVar8 = m.p;
        m mVar9 = m.o;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8, mVar9};
        f11535e = mVarArr;
        m[] mVarArr2 = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8, mVar9, m.i, m.j, m.g, m.h, m.f11462e, m.f11463f, m.f11461d};
        f11536f = mVarArr2;
        a aVar = new a(true);
        aVar.c(mVarArr);
        l0 l0Var = l0.TLS_1_3;
        l0 l0Var2 = l0.TLS_1_2;
        aVar.f(l0Var, l0Var2);
        aVar.d(true);
        aVar.a();
        a aVar2 = new a(true);
        aVar2.c(mVarArr2);
        aVar2.f(l0Var, l0Var2);
        aVar2.d(true);
        g = aVar2.a();
        a aVar3 = new a(true);
        aVar3.c(mVarArr2);
        aVar3.f(l0Var, l0Var2, l0.TLS_1_1, l0.TLS_1_0);
        aVar3.d(true);
        aVar3.a();
        h = new a(false).a();
    }

    p(a aVar) {
        this.f11537a = aVar.f11541a;
        this.f11539c = aVar.f11542b;
        this.f11540d = aVar.f11543c;
        this.f11538b = aVar.f11544d;
    }

    private p e(SSLSocket sSLSocket, boolean z) {
        String[] strArrY = this.f11539c != null ? e.m0.e.y(m.f11459b, sSLSocket.getEnabledCipherSuites(), this.f11539c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrY2 = this.f11540d != null ? e.m0.e.y(e.m0.e.i, sSLSocket.getEnabledProtocols(), this.f11540d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iV = e.m0.e.v(m.f11459b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iV != -1) {
            strArrY = e.m0.e.h(strArrY, supportedCipherSuites[iV]);
        }
        a aVar = new a(this);
        aVar.b(strArrY);
        aVar.e(strArrY2);
        return aVar.a();
    }

    void a(SSLSocket sSLSocket, boolean z) {
        p pVarE = e(sSLSocket, z);
        String[] strArr = pVarE.f11540d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = pVarE.f11539c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public List<m> b() {
        String[] strArr = this.f11539c;
        if (strArr != null) {
            return m.b(strArr);
        }
        return null;
    }

    public boolean c(SSLSocket sSLSocket) {
        if (!this.f11537a) {
            return false;
        }
        String[] strArr = this.f11540d;
        if (strArr != null && !e.m0.e.B(e.m0.e.i, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f11539c;
        return strArr2 == null || e.m0.e.B(m.f11459b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean d() {
        return this.f11537a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        p pVar = (p) obj;
        boolean z = this.f11537a;
        if (z != pVar.f11537a) {
            return false;
        }
        return !z || (Arrays.equals(this.f11539c, pVar.f11539c) && Arrays.equals(this.f11540d, pVar.f11540d) && this.f11538b == pVar.f11538b);
    }

    public boolean f() {
        return this.f11538b;
    }

    public List<l0> g() {
        String[] strArr = this.f11540d;
        if (strArr != null) {
            return l0.g(strArr);
        }
        return null;
    }

    public int hashCode() {
        if (this.f11537a) {
            return ((((527 + Arrays.hashCode(this.f11539c)) * 31) + Arrays.hashCode(this.f11540d)) * 31) + (!this.f11538b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f11537a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(b(), "[all enabled]") + ", tlsVersions=" + Objects.toString(g(), "[all enabled]") + ", supportsTlsExtensions=" + this.f11538b + ")";
    }

    /* JADX INFO: compiled from: ConnectionSpec.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String[] f11542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String[] f11543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11544d;

        a(boolean z) {
            this.f11541a = z;
        }

        public p a() {
            return new p(this);
        }

        public a b(String... strArr) {
            if (!this.f11541a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f11542b = (String[]) strArr.clone();
            return this;
        }

        public a c(m... mVarArr) {
            if (!this.f11541a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[mVarArr.length];
            for (int i = 0; i < mVarArr.length; i++) {
                strArr[i] = mVarArr[i].f11464a;
            }
            b(strArr);
            return this;
        }

        public a d(boolean z) {
            if (!this.f11541a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f11544d = z;
            return this;
        }

        public a e(String... strArr) {
            if (!this.f11541a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f11543c = (String[]) strArr.clone();
            return this;
        }

        public a f(l0... l0VarArr) {
            if (!this.f11541a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[l0VarArr.length];
            for (int i = 0; i < l0VarArr.length; i++) {
                strArr[i] = l0VarArr[i].f11458f;
            }
            e(strArr);
            return this;
        }

        public a(p pVar) {
            this.f11541a = pVar.f11537a;
            this.f11542b = pVar.f11539c;
            this.f11543c = pVar.f11540d;
            this.f11544d = pVar.f11538b;
        }
    }
}
