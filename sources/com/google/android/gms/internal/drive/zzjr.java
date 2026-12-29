package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzjr extends z2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f5729b = Logger.getLogger(zzjr.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5730c = o6.r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m3 f5731a;

    static class a extends zzjr {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f5732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5733e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5734f;

        a(byte[] bArr, int i, int i2) {
            super();
            Objects.requireNonNull(bArr, "buffer");
            int i3 = i2 + 0;
            if ((i2 | 0 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.f5732d = bArr;
            this.f5734f = 0;
            this.f5733e = i3;
        }

        private final void G0(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f5732d, this.f5734f, i2);
                this.f5734f += i2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), Integer.valueOf(i2)), e2);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void D0(int i) throws IOException {
            if (i >= 0) {
                E0(i);
            } else {
                s0(i);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void E0(int i) throws IOException {
            if (!zzjr.f5730c || y2.a() || X() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f5732d;
                        int i2 = this.f5734f;
                        this.f5734f = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), 1), e2);
                    }
                }
                byte[] bArr2 = this.f5732d;
                int i3 = this.f5734f;
                this.f5734f = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
            if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f5732d;
                int i4 = this.f5734f;
                this.f5734f = i4 + 1;
                o6.i(bArr3, i4, (byte) i);
                return;
            }
            byte[] bArr4 = this.f5732d;
            int i5 = this.f5734f;
            this.f5734f = i5 + 1;
            o6.i(bArr4, i5, (byte) (i | 128));
            int i6 = i >>> 7;
            if ((i6 & (-128)) == 0) {
                byte[] bArr5 = this.f5732d;
                int i7 = this.f5734f;
                this.f5734f = i7 + 1;
                o6.i(bArr5, i7, (byte) i6);
                return;
            }
            byte[] bArr6 = this.f5732d;
            int i8 = this.f5734f;
            this.f5734f = i8 + 1;
            o6.i(bArr6, i8, (byte) (i6 | 128));
            int i9 = i6 >>> 7;
            if ((i9 & (-128)) == 0) {
                byte[] bArr7 = this.f5732d;
                int i10 = this.f5734f;
                this.f5734f = i10 + 1;
                o6.i(bArr7, i10, (byte) i9);
                return;
            }
            byte[] bArr8 = this.f5732d;
            int i11 = this.f5734f;
            this.f5734f = i11 + 1;
            o6.i(bArr8, i11, (byte) (i9 | 128));
            int i12 = i9 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr9 = this.f5732d;
                int i13 = this.f5734f;
                this.f5734f = i13 + 1;
                o6.i(bArr9, i13, (byte) i12);
                return;
            }
            byte[] bArr10 = this.f5732d;
            int i14 = this.f5734f;
            this.f5734f = i14 + 1;
            o6.i(bArr10, i14, (byte) (i12 | 128));
            byte[] bArr11 = this.f5732d;
            int i15 = this.f5734f;
            this.f5734f = i15 + 1;
            o6.i(bArr11, i15, (byte) (i12 >>> 7));
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void J(int i, int i2) throws IOException {
            E0((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void L(int i, a3 a3Var) throws IOException {
            J(1, 3);
            e0(2, i);
            j(3, a3Var);
            J(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void M(int i, boolean z) throws IOException {
            J(i, 0);
            T(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void N(d5 d5Var) throws IOException {
            E0(d5Var.g());
            d5Var.e(this);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void T(byte b2) throws IOException {
            try {
                byte[] bArr = this.f5732d;
                int i = this.f5734f;
                this.f5734f = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void U(int i, int i2) throws IOException {
            J(i, 0);
            D0(i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void V(int i, long j) throws IOException {
            J(i, 1);
            w0(j);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final int X() {
            return this.f5733e - this.f5734f;
        }

        @Override // com.google.android.gms.internal.drive.z2
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            G0(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void e0(int i, int i2) throws IOException {
            J(i, 0);
            E0(i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void f0(byte[] bArr, int i, int i2) throws IOException {
            E0(i2);
            G0(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void i(int i, long j) throws IOException {
            J(i, 0);
            s0(j);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void j(int i, a3 a3Var) throws IOException {
            J(i, 2);
            n(a3Var);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void j0(int i, int i2) throws IOException {
            J(i, 5);
            p(i2);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void k(int i, d5 d5Var) throws IOException {
            J(1, 3);
            e0(2, i);
            J(3, 2);
            N(d5Var);
            J(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        final void l(int i, d5 d5Var, r5 r5Var) throws IOException {
            J(i, 2);
            u2 u2Var = (u2) d5Var;
            int iF = u2Var.f();
            if (iF == -1) {
                iF = r5Var.d(u2Var);
                u2Var.i(iF);
            }
            E0(iF);
            r5Var.e(d5Var, this.f5731a);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void m(int i, String str) throws IOException {
            J(i, 2);
            t0(str);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void n(a3 a3Var) throws IOException {
            E0(a3Var.size());
            a3Var.e(this);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void p(int i) throws IOException {
            try {
                byte[] bArr = this.f5732d;
                int i2 = this.f5734f;
                int i3 = i2 + 1;
                this.f5734f = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.f5734f = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.f5734f = i5;
                bArr[i4] = (byte) (i >> 16);
                this.f5734f = i5 + 1;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void s0(long j) throws IOException {
            if (zzjr.f5730c && X() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f5732d;
                    int i = this.f5734f;
                    this.f5734f = i + 1;
                    o6.i(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f5732d;
                int i2 = this.f5734f;
                this.f5734f = i2 + 1;
                o6.i(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f5732d;
                    int i3 = this.f5734f;
                    this.f5734f = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), 1), e2);
                }
            }
            byte[] bArr4 = this.f5732d;
            int i4 = this.f5734f;
            this.f5734f = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void t0(String str) throws IOException {
            int i = this.f5734f;
            try {
                int iS = zzjr.s(str.length() * 3);
                int iS2 = zzjr.s(str.length());
                if (iS2 != iS) {
                    E0(q6.a(str));
                    this.f5734f = q6.b(str, this.f5732d, this.f5734f, X());
                    return;
                }
                int i2 = i + iS2;
                this.f5734f = i2;
                int iB = q6.b(str, this.f5732d, i2, X());
                this.f5734f = i;
                E0((iB - i) - iS2);
                this.f5734f = iB;
            } catch (t6 e2) {
                this.f5734f = i;
                o(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(e3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void w0(long j) throws IOException {
            try {
                byte[] bArr = this.f5732d;
                int i = this.f5734f;
                int i2 = i + 1;
                this.f5734f = i2;
                bArr[i] = (byte) j;
                int i3 = i2 + 1;
                this.f5734f = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i3 + 1;
                this.f5734f = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i4 + 1;
                this.f5734f = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i5 + 1;
                this.f5734f = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i6 + 1;
                this.f5734f = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i7 + 1;
                this.f5734f = i8;
                bArr[i7] = (byte) (j >> 48);
                this.f5734f = i8 + 1;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5734f), Integer.valueOf(this.f5733e), 1), e2);
            }
        }
    }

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

    private zzjr() {
    }

    public static int A(float f2) {
        return 4;
    }

    public static int A0(long j) {
        return 8;
    }

    public static int B(int i, double d2) {
        return q(i) + 8;
    }

    public static int B0(long j) {
        return 8;
    }

    public static int C(int i, float f2) {
        return q(i) + 4;
    }

    private static long C0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int D(int i, j4 j4Var) {
        return (q(1) << 1) + m0(2, i) + b(3, j4Var);
    }

    public static int E(int i, d5 d5Var) {
        return (q(1) << 1) + m0(2, i) + q(3) + R(d5Var);
    }

    static int F(int i, d5 d5Var, r5 r5Var) {
        return q(i) + d(d5Var, r5Var);
    }

    public static int G(int i, String str) {
        return q(i) + u0(str);
    }

    public static int H(a3 a3Var) {
        int size = a3Var.size();
        return s(size) + size;
    }

    public static zzjr I(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int O(int i, a3 a3Var) {
        int iQ = q(i);
        int size = a3Var.size();
        return iQ + s(size) + size;
    }

    @Deprecated
    static int P(int i, d5 d5Var, r5 r5Var) {
        int iQ = q(i) << 1;
        u2 u2Var = (u2) d5Var;
        int iF = u2Var.f();
        if (iF == -1) {
            iF = r5Var.d(u2Var);
            u2Var.i(iF);
        }
        return iQ + iF;
    }

    public static int Q(int i, boolean z) {
        return q(i) + 1;
    }

    public static int R(d5 d5Var) {
        int iG = d5Var.g();
        return s(iG) + iG;
    }

    public static int S(byte[] bArr) {
        int length = bArr.length;
        return s(length) + length;
    }

    public static int a0(int i, long j) {
        return q(i) + y0(j);
    }

    public static int b(int i, j4 j4Var) {
        int iQ = q(i);
        int iB = j4Var.b();
        return iQ + s(iB) + iB;
    }

    public static int b0(int i, a3 a3Var) {
        return (q(1) << 1) + m0(2, i) + O(3, a3Var);
    }

    public static int c(j4 j4Var) {
        int iB = j4Var.b();
        return s(iB) + iB;
    }

    @Deprecated
    public static int c0(d5 d5Var) {
        return d5Var.g();
    }

    static int d(d5 d5Var, r5 r5Var) {
        u2 u2Var = (u2) d5Var;
        int iF = u2Var.f();
        if (iF == -1) {
            iF = r5Var.d(u2Var);
            u2Var.i(iF);
        }
        return s(iF) + iF;
    }

    public static int d0(boolean z) {
        return 1;
    }

    public static int g0(int i, long j) {
        return q(i) + y0(j);
    }

    public static int i0(int i, long j) {
        return q(i) + y0(C0(j));
    }

    public static int k0(int i, int i2) {
        return q(i) + r(i2);
    }

    public static int l0(int i, long j) {
        return q(i) + 8;
    }

    public static int m0(int i, int i2) {
        return q(i) + s(i2);
    }

    public static int n0(int i, long j) {
        return q(i) + 8;
    }

    public static int o0(int i, int i2) {
        return q(i) + s(x(i2));
    }

    public static int p0(int i, int i2) {
        return q(i) + 4;
    }

    public static int q(int i) {
        return s(i << 3);
    }

    public static int q0(int i, int i2) {
        return q(i) + 4;
    }

    public static int r(int i) {
        if (i >= 0) {
            return s(i);
        }
        return 10;
    }

    public static int r0(int i, int i2) {
        return q(i) + r(i2);
    }

    public static int s(int i) {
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

    public static int t(int i) {
        return s(x(i));
    }

    public static int u(int i) {
        return 4;
    }

    public static int u0(String str) {
        int length;
        try {
            length = q6.a(str);
        } catch (t6 unused) {
            length = str.getBytes(b4.f5573a).length;
        }
        return s(length) + length;
    }

    public static int v(int i) {
        return 4;
    }

    public static int w(int i) {
        return r(i);
    }

    private static int x(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static int x0(long j) {
        return y0(j);
    }

    @Deprecated
    public static int y(int i) {
        return s(i);
    }

    public static int y0(long j) {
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

    public static int z(double d2) {
        return 8;
    }

    public static int z0(long j) {
        return y0(C0(j));
    }

    public abstract void D0(int i) throws IOException;

    public abstract void E0(int i) throws IOException;

    public final void F0(int i) throws IOException {
        E0(x(i));
    }

    public abstract void J(int i, int i2) throws IOException;

    public final void K(int i, long j) throws IOException {
        i(i, C0(j));
    }

    public abstract void L(int i, a3 a3Var) throws IOException;

    public abstract void M(int i, boolean z) throws IOException;

    public abstract void N(d5 d5Var) throws IOException;

    public abstract void T(byte b2) throws IOException;

    public abstract void U(int i, int i2) throws IOException;

    public abstract void V(int i, long j) throws IOException;

    public final void W(boolean z) throws IOException {
        T(z ? (byte) 1 : (byte) 0);
    }

    public abstract int X();

    public final void Y() {
        if (X() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void e(double d2) throws IOException {
        w0(Double.doubleToRawLongBits(d2));
    }

    public abstract void e0(int i, int i2) throws IOException;

    public final void f(float f2) throws IOException {
        p(Float.floatToRawIntBits(f2));
    }

    abstract void f0(byte[] bArr, int i, int i2) throws IOException;

    public final void g(int i, double d2) throws IOException {
        V(i, Double.doubleToRawLongBits(d2));
    }

    public final void h(int i, float f2) throws IOException {
        j0(i, Float.floatToRawIntBits(f2));
    }

    public final void h0(int i, int i2) throws IOException {
        e0(i, x(i2));
    }

    public abstract void i(int i, long j) throws IOException;

    public abstract void j(int i, a3 a3Var) throws IOException;

    public abstract void j0(int i, int i2) throws IOException;

    public abstract void k(int i, d5 d5Var) throws IOException;

    abstract void l(int i, d5 d5Var, r5 r5Var) throws IOException;

    public abstract void m(int i, String str) throws IOException;

    public abstract void n(a3 a3Var) throws IOException;

    final void o(String str, t6 t6Var) throws IOException {
        f5729b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) t6Var);
        byte[] bytes = str.getBytes(b4.f5573a);
        try {
            E0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (zzb e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzb(e3);
        }
    }

    public abstract void p(int i) throws IOException;

    public abstract void s0(long j) throws IOException;

    public abstract void t0(String str) throws IOException;

    public final void v0(long j) throws IOException {
        s0(C0(j));
    }

    public abstract void w0(long j) throws IOException;
}
