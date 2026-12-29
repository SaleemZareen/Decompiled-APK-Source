package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class km extends ql {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f5949b = Logger.getLogger(km.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5950c = f1.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    lm f5951a;

    private km() {
    }

    /* synthetic */ km(gm gmVar) {
    }

    static int F(int i) {
        return i > 4096 ? RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT : i;
    }

    public static km G(OutputStream outputStream, int i) {
        return new jm(outputStream, i);
    }

    public static km H(byte[] bArr) {
        return new im(bArr, 0, bArr.length);
    }

    public static int I(int i) {
        return b(i << 3);
    }

    public static int J(int i) {
        if (i >= 0) {
            return b(i);
        }
        return 10;
    }

    public static int b(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int c(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int d(String str) {
        int length;
        try {
            length = l1.c(str);
        } catch (j1 unused) {
            length = str.getBytes(hn.f5899a).length;
        }
        return b(length) + length;
    }

    public static int e(jn jnVar) {
        int iA = jnVar.a();
        return b(iA) + iA;
    }

    public static int f(bm bmVar) {
        int iD = bmVar.d();
        return b(iD) + iD;
    }

    static int g(t tVar, g0 g0Var) {
        jl jlVar = (jl) tVar;
        int iC = jlVar.c();
        if (iC == -1) {
            iC = g0Var.a(jlVar);
            jlVar.d(iC);
        }
        return b(iC) + iC;
    }

    public static int h(int i) {
        return (i >> 31) ^ (i + i);
    }

    public static long i(long j) {
        return (j >> 63) ^ (j + j);
    }

    @Deprecated
    static int l(int i, t tVar, g0 g0Var) {
        int iB = b(i << 3);
        int i2 = iB + iB;
        jl jlVar = (jl) tVar;
        int iC = jlVar.c();
        if (iC == -1) {
            iC = g0Var.a(jlVar);
            jlVar.d(iC);
        }
        return i2 + iC;
    }

    public abstract void A(int i) throws IOException;

    public abstract void B(int i) throws IOException;

    public abstract void C(long j) throws IOException;

    public abstract void D(long j) throws IOException;

    public abstract void E() throws IOException;

    public final void j() {
        if (s() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void k(String str, j1 j1Var) throws IOException {
        f5949b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) j1Var);
        byte[] bytes = str.getBytes(hn.f5899a);
        try {
            int length = bytes.length;
            A(length);
            a(bytes, 0, length);
        } catch (zzyu e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzyu(e3);
        }
    }

    public abstract void n(int i, int i2) throws IOException;

    public abstract void o(int i, int i2) throws IOException;

    public abstract void p(int i, int i2) throws IOException;

    public abstract void q(int i, int i2) throws IOException;

    public abstract void r(int i, long j) throws IOException;

    public abstract int s();

    public abstract void t(int i, long j) throws IOException;

    public abstract void u(int i, boolean z) throws IOException;

    public abstract void v(int i, String str) throws IOException;

    public abstract void w(int i, bm bmVar) throws IOException;

    abstract void x(int i, t tVar, g0 g0Var) throws IOException;

    public abstract void y(byte b2) throws IOException;

    public abstract void z(int i) throws IOException;
}
