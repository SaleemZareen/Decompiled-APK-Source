package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m5 extends w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f6384b = Logger.getLogger(m5.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f6385c = s8.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o5 f6386a;

    private m5() {
    }

    /* synthetic */ m5(k5 k5Var) {
    }

    public static int A(int i) {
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

    public static int B(long j) {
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

    public static int C(String str) {
        int length;
        try {
            length = y8.c(str);
        } catch (w8 unused) {
            length = str.getBytes(n6.f6394a).length;
        }
        return A(length) + length;
    }

    public static int D(p6 p6Var) {
        int iA = p6Var.a();
        return A(iA) + iA;
    }

    public static int a(g5 g5Var) {
        int iD = g5Var.d();
        return A(iD) + iD;
    }

    static int b(h7 h7Var, t7 t7Var) {
        q4 q4Var = (q4) h7Var;
        int iF = q4Var.f();
        if (iF == -1) {
            iF = t7Var.a(q4Var);
            q4Var.h(iF);
        }
        return A(iF) + iF;
    }

    @Deprecated
    static int e(int i, h7 h7Var, t7 t7Var) {
        int iA = A(i << 3);
        int i2 = iA + iA;
        q4 q4Var = (q4) h7Var;
        int iF = q4Var.f();
        if (iF == -1) {
            iF = t7Var.a(q4Var);
            q4Var.h(iF);
        }
        return i2 + iF;
    }

    public static m5 x(byte[] bArr) {
        return new l5(bArr, 0, bArr.length);
    }

    public static int y(int i) {
        return A(i << 3);
    }

    public static int z(int i) {
        if (i >= 0) {
            return A(i);
        }
        return 10;
    }

    public final void c() {
        if (w() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void d(String str, w8 w8Var) throws IOException {
        f6384b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) w8Var);
        byte[] bytes = str.getBytes(n6.f6394a);
        try {
            int length = bytes.length;
            r(length);
            v(bytes, 0, length);
        } catch (zzgy e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgy(e3);
        }
    }

    public abstract void g(int i, int i2) throws IOException;

    public abstract void h(int i, int i2) throws IOException;

    public abstract void i(int i, int i2) throws IOException;

    public abstract void j(int i, int i2) throws IOException;

    public abstract void k(int i, long j) throws IOException;

    public abstract void l(int i, long j) throws IOException;

    public abstract void m(int i, boolean z) throws IOException;

    public abstract void n(int i, String str) throws IOException;

    public abstract void o(int i, g5 g5Var) throws IOException;

    public abstract void p(byte b2) throws IOException;

    public abstract void q(int i) throws IOException;

    public abstract void r(int i) throws IOException;

    public abstract void s(int i) throws IOException;

    public abstract void t(long j) throws IOException;

    public abstract void u(long j) throws IOException;

    public abstract void v(byte[] bArr, int i, int i2) throws IOException;

    public abstract int w();
}
