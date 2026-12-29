package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzii extends u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f6678b = Logger.getLogger(zzii.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f6679c = x4.m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m1 f6680a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    private static class a extends zzii {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f6681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6683f;

        a(byte[] bArr, int i, int i2) {
            super();
            Objects.requireNonNull(bArr, "buffer");
            if ((i2 | 0 | (bArr.length - i2)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.f6681d = bArr;
            this.f6683f = 0;
            this.f6682e = i2;
        }

        private final void G0(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f6681d, this.f6683f, i2);
                this.f6683f += i2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), Integer.valueOf(i2)), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void O(int i) throws IOException {
            if (!zzii.f6679c || p0.b() || b() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f6681d;
                        int i2 = this.f6683f;
                        this.f6683f = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), 1), e2);
                    }
                }
                byte[] bArr2 = this.f6681d;
                int i3 = this.f6683f;
                this.f6683f = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
            if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f6681d;
                int i4 = this.f6683f;
                this.f6683f = i4 + 1;
                x4.l(bArr3, i4, (byte) i);
                return;
            }
            byte[] bArr4 = this.f6681d;
            int i5 = this.f6683f;
            this.f6683f = i5 + 1;
            x4.l(bArr4, i5, (byte) (i | 128));
            int i6 = i >>> 7;
            if ((i6 & (-128)) == 0) {
                byte[] bArr5 = this.f6681d;
                int i7 = this.f6683f;
                this.f6683f = i7 + 1;
                x4.l(bArr5, i7, (byte) i6);
                return;
            }
            byte[] bArr6 = this.f6681d;
            int i8 = this.f6683f;
            this.f6683f = i8 + 1;
            x4.l(bArr6, i8, (byte) (i6 | 128));
            int i9 = i6 >>> 7;
            if ((i9 & (-128)) == 0) {
                byte[] bArr7 = this.f6681d;
                int i10 = this.f6683f;
                this.f6683f = i10 + 1;
                x4.l(bArr7, i10, (byte) i9);
                return;
            }
            byte[] bArr8 = this.f6681d;
            int i11 = this.f6683f;
            this.f6683f = i11 + 1;
            x4.l(bArr8, i11, (byte) (i9 | 128));
            int i12 = i9 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr9 = this.f6681d;
                int i13 = this.f6683f;
                this.f6683f = i13 + 1;
                x4.l(bArr9, i13, (byte) i12);
                return;
            }
            byte[] bArr10 = this.f6681d;
            int i14 = this.f6683f;
            this.f6683f = i14 + 1;
            x4.l(bArr10, i14, (byte) (i12 | 128));
            byte[] bArr11 = this.f6681d;
            int i15 = this.f6683f;
            this.f6683f = i15 + 1;
            x4.l(bArr11, i15, (byte) (i12 >>> 7));
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void P(int i, int i2) throws IOException {
            m(i, 0);
            j(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void R(int i, x0 x0Var) throws IOException {
            m(1, 3);
            Y(2, i);
            o(3, x0Var);
            m(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void T(byte[] bArr, int i, int i2) throws IOException {
            O(i2);
            G0(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void Y(int i, int i2) throws IOException {
            m(i, 0);
            O(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void Z(int i, long j) throws IOException {
            m(i, 1);
            a0(j);
        }

        @Override // com.google.android.gms.internal.vision.u0
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            G0(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void a0(long j) throws IOException {
            try {
                byte[] bArr = this.f6681d;
                int i = this.f6683f;
                int i2 = i + 1;
                this.f6683f = i2;
                bArr[i] = (byte) j;
                int i3 = i2 + 1;
                this.f6683f = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i3 + 1;
                this.f6683f = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i4 + 1;
                this.f6683f = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i5 + 1;
                this.f6683f = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i6 + 1;
                this.f6683f = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i7 + 1;
                this.f6683f = i8;
                bArr[i7] = (byte) (j >> 48);
                this.f6683f = i8 + 1;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final int b() {
            return this.f6682e - this.f6683f;
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void f0(int i) throws IOException {
            try {
                byte[] bArr = this.f6681d;
                int i2 = this.f6683f;
                int i3 = i2 + 1;
                this.f6683f = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.f6683f = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.f6683f = i5;
                bArr[i4] = (byte) (i >> 16);
                this.f6683f = i5 + 1;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void g(byte b2) throws IOException {
            try {
                byte[] bArr = this.f6681d;
                int i = this.f6683f;
                this.f6683f = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void j(int i) throws IOException {
            if (i >= 0) {
                O(i);
            } else {
                t(i);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void k0(int i, int i2) throws IOException {
            m(i, 5);
            f0(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void m(int i, int i2) throws IOException {
            O((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void n(int i, long j) throws IOException {
            m(i, 0);
            t(j);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void o(int i, x0 x0Var) throws IOException {
            m(i, 2);
            u(x0Var);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void p(int i, j3 j3Var) throws IOException {
            m(1, 3);
            Y(2, i);
            m(3, 2);
            v(j3Var);
            m(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        final void q(int i, j3 j3Var, b4 b4Var) throws IOException {
            m(i, 2);
            m0 m0Var = (m0) j3Var;
            int iJ = m0Var.j();
            if (iJ == -1) {
                iJ = b4Var.zzb(m0Var);
                m0Var.f(iJ);
            }
            O(iJ);
            b4Var.a(j3Var, this.f6680a);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void r(int i, String str) throws IOException {
            m(i, 2);
            w(str);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void s(int i, boolean z) throws IOException {
            m(i, 0);
            g(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void t(long j) throws IOException {
            if (zzii.f6679c && b() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f6681d;
                    int i = this.f6683f;
                    this.f6683f = i + 1;
                    x4.l(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f6681d;
                int i2 = this.f6683f;
                this.f6683f = i2 + 1;
                x4.l(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f6681d;
                    int i3 = this.f6683f;
                    this.f6683f = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6683f), Integer.valueOf(this.f6682e), 1), e2);
                }
            }
            byte[] bArr4 = this.f6681d;
            int i4 = this.f6683f;
            this.f6683f = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void u(x0 x0Var) throws IOException {
            O(x0Var.c());
            x0Var.n(this);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void v(j3 j3Var) throws IOException {
            O(j3Var.g());
            j3Var.a(this);
        }

        @Override // com.google.android.gms.internal.vision.zzii
        public final void w(String str) throws IOException {
            int i = this.f6683f;
            try {
                int iP0 = zzii.p0(str.length() * 3);
                int iP1 = zzii.p0(str.length());
                if (iP1 != iP0) {
                    O(a5.d(str));
                    this.f6683f = a5.e(str, this.f6681d, this.f6683f, b());
                    return;
                }
                int i2 = i + iP1;
                this.f6683f = i2;
                int iE = a5.e(str, this.f6681d, i2, b());
                this.f6683f = i;
                O((iE - i) - iP1);
                this.f6683f = iE;
            } catch (d5 e2) {
                this.f6683f = i;
                x(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(e3);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static class zzb extends IOException {
        zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzb(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }
    }

    private zzii() {
    }

    public static int A(float f2) {
        return 4;
    }

    public static int A0(int i) {
        return 4;
    }

    public static int B(int i, double d2) {
        return p0(i << 3) + 8;
    }

    public static int B0(int i, int i2) {
        return p0(i << 3) + 4;
    }

    public static int C(int i, float f2) {
        return p0(i << 3) + 4;
    }

    public static int C0(int i) {
        return l0(i);
    }

    public static int D(int i, s2 s2Var) {
        return (p0(8) << 1) + q0(2, i) + c(3, s2Var);
    }

    public static int D0(int i, int i2) {
        return p0(i << 3) + l0(i2);
    }

    public static int E(int i, j3 j3Var) {
        return (p0(8) << 1) + q0(2, i) + p0(24) + J(j3Var);
    }

    @Deprecated
    public static int E0(int i) {
        return p0(i);
    }

    static int F(int i, j3 j3Var, b4 b4Var) {
        return p0(i << 3) + e(j3Var, b4Var);
    }

    private static int F0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static int G(int i, String str) {
        return p0(i << 3) + K(str);
    }

    public static int H(int i, boolean z) {
        return p0(i << 3) + 1;
    }

    public static int I(x0 x0Var) {
        int iC = x0Var.c();
        return p0(iC) + iC;
    }

    public static int J(j3 j3Var) {
        int iG = j3Var.g();
        return p0(iG) + iG;
    }

    public static int K(String str) {
        int length;
        try {
            length = a5.d(str);
        } catch (d5 unused) {
            length = str.getBytes(g2.f6571a).length;
        }
        return p0(length) + length;
    }

    public static int L(boolean z) {
        return 1;
    }

    public static int M(byte[] bArr) {
        int length = bArr.length;
        return p0(length) + length;
    }

    public static int U(int i, x0 x0Var) {
        int iP0 = p0(i << 3);
        int iC = x0Var.c();
        return iP0 + p0(iC) + iC;
    }

    @Deprecated
    static int V(int i, j3 j3Var, b4 b4Var) {
        int iP0 = p0(i << 3) << 1;
        m0 m0Var = (m0) j3Var;
        int iJ = m0Var.j();
        if (iJ == -1) {
            iJ = b4Var.zzb(m0Var);
            m0Var.f(iJ);
        }
        return iP0 + iJ;
    }

    @Deprecated
    public static int W(j3 j3Var) {
        return j3Var.g();
    }

    public static int c(int i, s2 s2Var) {
        int iP0 = p0(i << 3);
        int iB = s2Var.b();
        return iP0 + p0(iB) + iB;
    }

    public static int c0(int i, long j) {
        return p0(i << 3) + j0(j);
    }

    public static int d(s2 s2Var) {
        int iB = s2Var.b();
        return p0(iB) + iB;
    }

    public static int d0(int i, x0 x0Var) {
        return (p0(8) << 1) + q0(2, i) + U(3, x0Var);
    }

    static int e(j3 j3Var, b4 b4Var) {
        m0 m0Var = (m0) j3Var;
        int iJ = m0Var.j();
        if (iJ == -1) {
            iJ = b4Var.zzb(m0Var);
            m0Var.f(iJ);
        }
        return p0(iJ) + iJ;
    }

    public static int e0(long j) {
        return j0(j);
    }

    public static zzii f(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int h0(int i) {
        return p0(i << 3);
    }

    public static int i0(int i, long j) {
        return p0(i << 3) + j0(j);
    }

    public static int j0(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int l0(int i) {
        if (i >= 0) {
            return p0(i);
        }
        return 10;
    }

    public static int m0(int i, int i2) {
        return p0(i << 3) + l0(i2);
    }

    public static int n0(int i, long j) {
        return p0(i << 3) + j0(z0(j));
    }

    public static int o0(long j) {
        return j0(z0(j));
    }

    public static int p0(int i) {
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

    public static int q0(int i, int i2) {
        return p0(i << 3) + p0(i2);
    }

    public static int r0(int i, long j) {
        return p0(i << 3) + 8;
    }

    public static int s0(long j) {
        return 8;
    }

    public static int t0(int i) {
        return p0(F0(i));
    }

    public static int u0(int i, int i2) {
        return p0(i << 3) + p0(F0(i2));
    }

    public static int v0(int i, long j) {
        return p0(i << 3) + 8;
    }

    public static int w0(long j) {
        return 8;
    }

    public static int x0(int i) {
        return 4;
    }

    public static int y0(int i, int i2) {
        return p0(i << 3) + 4;
    }

    public static int z(double d2) {
        return 8;
    }

    private static long z0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public final void N() {
        if (b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void O(int i) throws IOException;

    public abstract void P(int i, int i2) throws IOException;

    public final void Q(int i, long j) throws IOException {
        n(i, z0(j));
    }

    public abstract void R(int i, x0 x0Var) throws IOException;

    public final void S(long j) throws IOException {
        t(z0(j));
    }

    abstract void T(byte[] bArr, int i, int i2) throws IOException;

    public final void X(int i) throws IOException {
        O(F0(i));
    }

    public abstract void Y(int i, int i2) throws IOException;

    public abstract void Z(int i, long j) throws IOException;

    public abstract void a0(long j) throws IOException;

    public abstract int b();

    public abstract void f0(int i) throws IOException;

    public abstract void g(byte b2) throws IOException;

    public final void g0(int i, int i2) throws IOException {
        Y(i, F0(i2));
    }

    public final void h(double d2) throws IOException {
        a0(Double.doubleToRawLongBits(d2));
    }

    public final void i(float f2) throws IOException {
        f0(Float.floatToRawIntBits(f2));
    }

    public abstract void j(int i) throws IOException;

    public final void k(int i, double d2) throws IOException {
        Z(i, Double.doubleToRawLongBits(d2));
    }

    public abstract void k0(int i, int i2) throws IOException;

    public final void l(int i, float f2) throws IOException {
        k0(i, Float.floatToRawIntBits(f2));
    }

    public abstract void m(int i, int i2) throws IOException;

    public abstract void n(int i, long j) throws IOException;

    public abstract void o(int i, x0 x0Var) throws IOException;

    public abstract void p(int i, j3 j3Var) throws IOException;

    abstract void q(int i, j3 j3Var, b4 b4Var) throws IOException;

    public abstract void r(int i, String str) throws IOException;

    public abstract void s(int i, boolean z) throws IOException;

    public abstract void t(long j) throws IOException;

    public abstract void u(x0 x0Var) throws IOException;

    public abstract void v(j3 j3Var) throws IOException;

    public abstract void w(String str) throws IOException;

    final void x(String str, d5 d5Var) throws IOException {
        f6678b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) d5Var);
        byte[] bytes = str.getBytes(g2.f6571a);
        try {
            O(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (zzb e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzb(e3);
        }
    }

    public final void y(boolean z) throws IOException {
        g(z ? (byte) 1 : (byte) 0);
    }
}
