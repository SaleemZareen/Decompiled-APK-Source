package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbn extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f5552b = Logger.getLogger(zzbn.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f5553c = y3.x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    n0 f5554a;

    static class a extends zzbn {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f5555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5557f;
        private int g;

        a(byte[] bArr, int i, int i2) {
            super();
            Objects.requireNonNull(bArr, "buffer");
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.f5555d = bArr;
            this.f5556e = i;
            this.g = i;
            this.f5557f = i3;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void B0(int i) throws IOException {
            try {
                byte[] bArr = this.f5555d;
                int i2 = this.g;
                int i3 = i2 + 1;
                this.g = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.g = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.g = i5;
                bArr[i4] = (byte) (i >> 16);
                this.g = i5 + 1;
                bArr[i5] = i >> 24;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void G(int i, int i2) throws IOException {
            z0((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void I(int i, a0 a0Var) throws IOException {
            G(1, 3);
            b0(2, i);
            m(3, a0Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void J(int i, i2 i2Var) throws IOException {
            G(1, 3);
            b0(2, i);
            n(3, i2Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void K(int i, boolean z) throws IOException {
            G(i, 0);
            g(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void L(long j) throws IOException {
            if (zzbn.f5553c && u() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.f5555d;
                    int i = this.g;
                    this.g = i + 1;
                    y3.k(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.f5555d;
                int i2 = this.g;
                this.g = i2 + 1;
                y3.k(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f5555d;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), 1), e2);
                }
            }
            byte[] bArr4 = this.f5555d;
            int i4 = this.g;
            this.g = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final int L0() {
            return this.g - this.f5556e;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void M(i2 i2Var) throws IOException {
            z0(i2Var.e());
            i2Var.g(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void T(int i, int i2) throws IOException {
            G(i, 0);
            y0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void U(int i, long j) throws IOException {
            G(i, 1);
            c0(j);
        }

        @Override // com.google.android.gms.internal.clearcut.z
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public void b() {
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void b0(int i, int i2) throws IOException {
            G(i, 0);
            z0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f5555d, this.g, i2);
                this.g += i2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), Integer.valueOf(i2)), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c0(long j) throws IOException {
            try {
                byte[] bArr = this.f5555d;
                int i = this.g;
                int i2 = i + 1;
                this.g = i2;
                bArr[i] = (byte) j;
                int i3 = i2 + 1;
                this.g = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i3 + 1;
                this.g = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i4 + 1;
                this.g = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i5 + 1;
                this.g = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i6 + 1;
                this.g = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i7 + 1;
                this.g = i8;
                bArr[i7] = (byte) (j >> 48);
                this.g = i8 + 1;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void d0(byte[] bArr, int i, int i2) throws IOException {
            z0(i2);
            c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void g(byte b2) throws IOException {
            try {
                byte[] bArr = this.f5555d;
                int i = this.g;
                this.g = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void j0(int i, int i2) throws IOException {
            G(i, 5);
            B0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void l(int i, long j) throws IOException {
            G(i, 0);
            L(j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void m(int i, a0 a0Var) throws IOException {
            G(i, 2);
            q(a0Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n(int i, i2 i2Var) throws IOException {
            G(i, 2);
            M(i2Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n0(String str) throws IOException {
            int i = this.g;
            try {
                int iE0 = zzbn.E0(str.length() * 3);
                int iE1 = zzbn.E0(str.length());
                if (iE1 != iE0) {
                    z0(a4.a(str));
                    this.g = a4.b(str, this.f5555d, this.g, u());
                    return;
                }
                int i2 = i + iE1;
                this.g = i2;
                int iB = a4.b(str, this.f5555d, i2, u());
                this.g = i;
                z0((iB - i) - iE1);
                this.g = iB;
            } catch (d4 e2) {
                this.g = i;
                s(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void o(int i, i2 i2Var, a3 a3Var) throws IOException {
            G(i, 2);
            q qVar = (q) i2Var;
            int iF = qVar.f();
            if (iF == -1) {
                iF = a3Var.f(qVar);
                qVar.b(iF);
            }
            z0(iF);
            a3Var.h(i2Var, this.f5554a);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void p(int i, String str) throws IOException {
            G(i, 2);
            n0(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void q(a0 a0Var) throws IOException {
            z0(a0Var.size());
            a0Var.e(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void r(i2 i2Var, a3 a3Var) throws IOException {
            q qVar = (q) i2Var;
            int iF = qVar.f();
            if (iF == -1) {
                iF = a3Var.f(qVar);
                qVar.b(iF);
            }
            z0(iF);
            a3Var.h(i2Var, this.f5554a);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int u() {
            return this.f5557f - this.g;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void y0(int i) throws IOException {
            if (i >= 0) {
                z0(i);
            } else {
                L(i);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void z0(int i) throws IOException {
            if (zzbn.f5553c && u() >= 10) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.f5555d;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    y3.k(bArr, i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.f5555d;
                int i3 = this.g;
                this.g = i3 + 1;
                y3.k(bArr2, i3, (byte) i);
                return;
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f5555d;
                    int i4 = this.g;
                    this.g = i4 + 1;
                    bArr3[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f5557f), 1), e2);
                }
            }
            byte[] bArr4 = this.f5555d;
            int i5 = this.g;
            this.g = i5 + 1;
            bArr4[i5] = (byte) i;
        }
    }

    static final class b extends a {
        private final ByteBuffer h;
        private int i;

        b(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.h = byteBuffer;
            this.i = byteBuffer.position();
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn.a, com.google.android.gms.internal.clearcut.zzbn
        public final void b() {
            this.h.position(this.i + L0());
        }
    }

    static final class c extends zzbn {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ByteBuffer f5558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ByteBuffer f5559e;

        c(ByteBuffer byteBuffer) {
            super();
            this.f5558d = byteBuffer;
            this.f5559e = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.position();
        }

        private final void L0(String str) throws IOException {
            try {
                a4.c(str, this.f5559e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void B0(int i) throws IOException {
            try {
                this.f5559e.putInt(i);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void G(int i, int i2) throws IOException {
            z0((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void I(int i, a0 a0Var) throws IOException {
            G(1, 3);
            b0(2, i);
            m(3, a0Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void J(int i, i2 i2Var) throws IOException {
            G(1, 3);
            b0(2, i);
            n(3, i2Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void K(int i, boolean z) throws IOException {
            G(i, 0);
            g(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void L(long j) throws IOException {
            while (((-128) & j) != 0) {
                try {
                    this.f5559e.put((byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                } catch (BufferOverflowException e2) {
                    throw new zzc(e2);
                }
            }
            this.f5559e.put((byte) j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void M(i2 i2Var) throws IOException {
            z0(i2Var.e());
            i2Var.g(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void T(int i, int i2) throws IOException {
            G(i, 0);
            y0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void U(int i, long j) throws IOException {
            G(i, 1);
            c0(j);
        }

        @Override // com.google.android.gms.internal.clearcut.z
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void b() {
            this.f5558d.position(this.f5559e.position());
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void b0(int i, int i2) throws IOException {
            G(i, 0);
            z0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            try {
                this.f5559e.put(bArr, i, i2);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            } catch (BufferOverflowException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c0(long j) throws IOException {
            try {
                this.f5559e.putLong(j);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void d0(byte[] bArr, int i, int i2) throws IOException {
            z0(i2);
            c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void g(byte b2) throws IOException {
            try {
                this.f5559e.put(b2);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void j0(int i, int i2) throws IOException {
            G(i, 5);
            B0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void l(int i, long j) throws IOException {
            G(i, 0);
            L(j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void m(int i, a0 a0Var) throws IOException {
            G(i, 2);
            q(a0Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n(int i, i2 i2Var) throws IOException {
            G(i, 2);
            M(i2Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n0(String str) throws IOException {
            int iPosition = this.f5559e.position();
            try {
                int iE0 = zzbn.E0(str.length() * 3);
                int iE1 = zzbn.E0(str.length());
                if (iE1 != iE0) {
                    z0(a4.a(str));
                    L0(str);
                    return;
                }
                int iPosition2 = this.f5559e.position() + iE1;
                this.f5559e.position(iPosition2);
                L0(str);
                int iPosition3 = this.f5559e.position();
                this.f5559e.position(iPosition);
                z0(iPosition3 - iPosition2);
                this.f5559e.position(iPosition3);
            } catch (d4 e2) {
                this.f5559e.position(iPosition);
                s(str, e2);
            } catch (IllegalArgumentException e3) {
                throw new zzc(e3);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void o(int i, i2 i2Var, a3 a3Var) throws IOException {
            G(i, 2);
            r(i2Var, a3Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void p(int i, String str) throws IOException {
            G(i, 2);
            n0(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void q(a0 a0Var) throws IOException {
            z0(a0Var.size());
            a0Var.e(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void r(i2 i2Var, a3 a3Var) throws IOException {
            q qVar = (q) i2Var;
            int iF = qVar.f();
            if (iF == -1) {
                iF = a3Var.f(qVar);
                qVar.b(iF);
            }
            z0(iF);
            a3Var.h(i2Var, this.f5554a);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int u() {
            return this.f5559e.remaining();
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void y0(int i) throws IOException {
            if (i >= 0) {
                z0(i);
            } else {
                L(i);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void z0(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    this.f5559e.put((byte) ((i & 127) | 128));
                    i >>>= 7;
                } catch (BufferOverflowException e2) {
                    throw new zzc(e2);
                }
            }
            this.f5559e.put((byte) i);
        }
    }

    static final class d extends zzbn {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ByteBuffer f5560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ByteBuffer f5561e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f5562f;
        private final long g;
        private final long h;
        private final long i;
        private long j;

        d(ByteBuffer byteBuffer) {
            super();
            this.f5560d = byteBuffer;
            this.f5561e = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jO = y3.o(byteBuffer);
            this.f5562f = jO;
            long jPosition = ((long) byteBuffer.position()) + jO;
            this.g = jPosition;
            long jLimit = jO + ((long) byteBuffer.limit());
            this.h = jLimit;
            this.i = jLimit - 10;
            this.j = jPosition;
        }

        private final void L0(long j) {
            this.f5561e.position((int) (j - this.f5562f));
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void B0(int i) throws IOException {
            this.f5561e.putInt((int) (this.j - this.f5562f), i);
            this.j += 4;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void G(int i, int i2) throws IOException {
            z0((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void I(int i, a0 a0Var) throws IOException {
            G(1, 3);
            b0(2, i);
            m(3, a0Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void J(int i, i2 i2Var) throws IOException {
            G(1, 3);
            b0(2, i);
            n(3, i2Var);
            G(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void K(int i, boolean z) throws IOException {
            G(i, 0);
            g(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void L(long j) throws IOException {
            long j2;
            if (this.j <= this.i) {
                while (true) {
                    long j3 = j & (-128);
                    j2 = this.j;
                    if (j3 == 0) {
                        break;
                    }
                    this.j = j2 + 1;
                    y3.c(j2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            } else {
                while (true) {
                    j2 = this.j;
                    if (j2 >= this.h) {
                        throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.j), Long.valueOf(this.h), 1));
                    }
                    if ((j & (-128)) != 0) {
                        this.j = j2 + 1;
                        y3.c(j2, (byte) ((((int) j) & 127) | 128));
                        j >>>= 7;
                    }
                }
            }
            this.j = 1 + j2;
            y3.c(j2, (byte) j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void M(i2 i2Var) throws IOException {
            z0(i2Var.e());
            i2Var.g(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void T(int i, int i2) throws IOException {
            G(i, 0);
            y0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void U(int i, long j) throws IOException {
            G(i, 1);
            c0(j);
        }

        @Override // com.google.android.gms.internal.clearcut.z
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void b() {
            this.f5560d.position((int) (this.j - this.f5562f));
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void b0(int i, int i2) throws IOException {
            G(i, 0);
            z0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c(byte[] bArr, int i, int i2) throws IOException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = i2;
                long j2 = this.h - j;
                long j3 = this.j;
                if (j2 >= j3) {
                    y3.l(bArr, i, j3, j);
                    this.j += j;
                    return;
                }
            }
            Objects.requireNonNull(bArr, "value");
            throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.j), Long.valueOf(this.h), Integer.valueOf(i2)));
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void c0(long j) throws IOException {
            this.f5561e.putLong((int) (this.j - this.f5562f), j);
            this.j += 8;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void d0(byte[] bArr, int i, int i2) throws IOException {
            z0(i2);
            c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void g(byte b2) throws IOException {
            long j = this.j;
            if (j >= this.h) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.j), Long.valueOf(this.h), 1));
            }
            this.j = 1 + j;
            y3.c(j, b2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void j0(int i, int i2) throws IOException {
            G(i, 5);
            B0(i2);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void l(int i, long j) throws IOException {
            G(i, 0);
            L(j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void m(int i, a0 a0Var) throws IOException {
            G(i, 2);
            q(a0Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n(int i, i2 i2Var) throws IOException {
            G(i, 2);
            M(i2Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void n0(String str) throws IOException {
            long j = this.j;
            try {
                int iE0 = zzbn.E0(str.length() * 3);
                int iE1 = zzbn.E0(str.length());
                if (iE1 != iE0) {
                    int iA = a4.a(str);
                    z0(iA);
                    L0(this.j);
                    a4.c(str, this.f5561e);
                    this.j += (long) iA;
                    return;
                }
                int i = ((int) (this.j - this.f5562f)) + iE1;
                this.f5561e.position(i);
                a4.c(str, this.f5561e);
                int iPosition = this.f5561e.position() - i;
                z0(iPosition);
                this.j += (long) iPosition;
            } catch (d4 e2) {
                this.j = j;
                L0(j);
                s(str, e2);
            } catch (IllegalArgumentException e3) {
                throw new zzc(e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzc(e4);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void o(int i, i2 i2Var, a3 a3Var) throws IOException {
            G(i, 2);
            r(i2Var, a3Var);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void p(int i, String str) throws IOException {
            G(i, 2);
            n0(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void q(a0 a0Var) throws IOException {
            z0(a0Var.size());
            a0Var.e(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void r(i2 i2Var, a3 a3Var) throws IOException {
            q qVar = (q) i2Var;
            int iF = qVar.f();
            if (iF == -1) {
                iF = a3Var.f(qVar);
                qVar.b(iF);
            }
            z0(iF);
            a3Var.h(i2Var, this.f5554a);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int u() {
            return (int) (this.h - this.j);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void y0(int i) throws IOException {
            if (i >= 0) {
                z0(i);
            } else {
                L(i);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void z0(int i) throws IOException {
            long j;
            if (this.j <= this.i) {
                while ((i & (-128)) != 0) {
                    long j2 = this.j;
                    this.j = j2 + 1;
                    y3.c(j2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                j = this.j;
            } else {
                while (true) {
                    j = this.j;
                    if (j >= this.h) {
                        throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.j), Long.valueOf(this.h), 1));
                    }
                    if ((i & (-128)) != 0) {
                        this.j = j + 1;
                        y3.c(j, (byte) ((i & 127) | 128));
                        i >>>= 7;
                    }
                }
            }
            this.j = 1 + j;
            y3.c(j, (byte) i);
        }
    }

    public static class zzc extends IOException {
        zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzc(String str) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzc(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }

        zzc(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private zzbn() {
    }

    public static int A(int i, p1 p1Var) {
        return (C0(1) << 1) + o0(2, i) + d(3, p1Var);
    }

    static int B(int i, i2 i2Var, a3 a3Var) {
        return C0(i) + E(i2Var, a3Var);
    }

    public static int C(int i, String str) {
        return C0(i) + r0(str);
    }

    public static int C0(int i) {
        return E0(i << 3);
    }

    public static int D(a0 a0Var) {
        int size = a0Var.size();
        return E0(size) + size;
    }

    public static int D0(int i) {
        if (i >= 0) {
            return E0(i);
        }
        return 10;
    }

    static int E(i2 i2Var, a3 a3Var) {
        q qVar = (q) i2Var;
        int iF = qVar.f();
        if (iF == -1) {
            iF = a3Var.f(qVar);
            qVar.b(iF);
        }
        return E0(iF) + iF;
    }

    public static int E0(int i) {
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

    public static int F(boolean z) {
        return 1;
    }

    public static int F0(int i) {
        return E0(J0(i));
    }

    public static int G0(int i) {
        return 4;
    }

    public static int H0(int i) {
        return 4;
    }

    public static int I0(int i) {
        return D0(i);
    }

    private static int J0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    @Deprecated
    public static int K0(int i) {
        return E0(i);
    }

    public static int N(int i, a0 a0Var) {
        int iC0 = C0(i);
        int size = a0Var.size();
        return iC0 + E0(size) + size;
    }

    public static int O(int i, i2 i2Var) {
        return C0(i) + R(i2Var);
    }

    @Deprecated
    static int P(int i, i2 i2Var, a3 a3Var) {
        int iC0 = C0(i) << 1;
        q qVar = (q) i2Var;
        int iF = qVar.f();
        if (iF == -1) {
            iF = a3Var.f(qVar);
            qVar.b(iF);
        }
        return iC0 + iF;
    }

    public static int Q(int i, boolean z) {
        return C0(i) + 1;
    }

    public static int R(i2 i2Var) {
        int iE = i2Var.e();
        return E0(iE) + iE;
    }

    public static zzbn S(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int W(int i, long j) {
        return C0(i) + i0(j);
    }

    public static int X(int i, a0 a0Var) {
        return (C0(1) << 1) + o0(2, i) + N(3, a0Var);
    }

    public static int Y(int i, i2 i2Var) {
        return (C0(1) << 1) + o0(2, i) + O(3, i2Var);
    }

    @Deprecated
    public static int Z(i2 i2Var) {
        return i2Var.e();
    }

    public static int a0(byte[] bArr) {
        int length = bArr.length;
        return E0(length) + length;
    }

    public static int d(int i, p1 p1Var) {
        int iC0 = C0(i);
        int iA = p1Var.a();
        return iC0 + E0(iA) + iA;
    }

    public static int e(p1 p1Var) {
        int iA = p1Var.a();
        return E0(iA) + iA;
    }

    public static int e0(int i, long j) {
        return C0(i) + i0(j);
    }

    public static zzbn f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return y3.y() ? new d(byteBuffer) : new c(byteBuffer);
    }

    public static int f0(long j) {
        return i0(j);
    }

    public static int h0(int i, long j) {
        return C0(i) + i0(v0(j));
    }

    public static int i0(long j) {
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

    public static int k0(int i, int i2) {
        return C0(i) + D0(i2);
    }

    public static int l0(int i, long j) {
        return C0(i) + 8;
    }

    public static int m0(long j) {
        return i0(v0(j));
    }

    public static int o0(int i, int i2) {
        return C0(i) + E0(i2);
    }

    public static int p0(int i, long j) {
        return C0(i) + 8;
    }

    public static int q0(long j) {
        return 8;
    }

    public static int r0(String str) {
        int length;
        try {
            length = a4.a(str);
        } catch (d4 unused) {
            length = str.getBytes(g1.f5426a).length;
        }
        return E0(length) + length;
    }

    public static int s0(int i, int i2) {
        return C0(i) + E0(J0(i2));
    }

    public static int t0(long j) {
        return 8;
    }

    public static int u0(int i, int i2) {
        return C0(i) + 4;
    }

    private static long v0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int w(double d2) {
        return 8;
    }

    public static int w0(int i, int i2) {
        return C0(i) + 4;
    }

    public static int x(float f2) {
        return 4;
    }

    public static int x0(int i, int i2) {
        return C0(i) + D0(i2);
    }

    public static int y(int i, double d2) {
        return C0(i) + 8;
    }

    public static int z(int i, float f2) {
        return C0(i) + 4;
    }

    public final void A0(int i) throws IOException {
        z0(J0(i));
    }

    public abstract void B0(int i) throws IOException;

    public abstract void G(int i, int i2) throws IOException;

    public final void H(int i, long j) throws IOException {
        l(i, v0(j));
    }

    public abstract void I(int i, a0 a0Var) throws IOException;

    public abstract void J(int i, i2 i2Var) throws IOException;

    public abstract void K(int i, boolean z) throws IOException;

    public abstract void L(long j) throws IOException;

    public abstract void M(i2 i2Var) throws IOException;

    public abstract void T(int i, int i2) throws IOException;

    public abstract void U(int i, long j) throws IOException;

    public final void V(long j) throws IOException {
        L(v0(j));
    }

    public abstract void b() throws IOException;

    public abstract void b0(int i, int i2) throws IOException;

    public abstract void c(byte[] bArr, int i, int i2) throws IOException;

    public abstract void c0(long j) throws IOException;

    abstract void d0(byte[] bArr, int i, int i2) throws IOException;

    public abstract void g(byte b2) throws IOException;

    public final void g0(int i, int i2) throws IOException {
        b0(i, J0(i2));
    }

    public final void h(double d2) throws IOException {
        c0(Double.doubleToRawLongBits(d2));
    }

    public final void i(float f2) throws IOException {
        B0(Float.floatToRawIntBits(f2));
    }

    public final void j(int i, double d2) throws IOException {
        U(i, Double.doubleToRawLongBits(d2));
    }

    public abstract void j0(int i, int i2) throws IOException;

    public final void k(int i, float f2) throws IOException {
        j0(i, Float.floatToRawIntBits(f2));
    }

    public abstract void l(int i, long j) throws IOException;

    public abstract void m(int i, a0 a0Var) throws IOException;

    public abstract void n(int i, i2 i2Var) throws IOException;

    public abstract void n0(String str) throws IOException;

    abstract void o(int i, i2 i2Var, a3 a3Var) throws IOException;

    public abstract void p(int i, String str) throws IOException;

    public abstract void q(a0 a0Var) throws IOException;

    abstract void r(i2 i2Var, a3 a3Var) throws IOException;

    final void s(String str, d4 d4Var) throws IOException {
        f5552b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) d4Var);
        byte[] bytes = str.getBytes(g1.f5426a);
        try {
            z0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (zzc e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzc(e3);
        }
    }

    public final void t(boolean z) throws IOException {
        g(z ? (byte) 1 : (byte) 0);
    }

    public abstract int u();

    public abstract void y0(int i) throws IOException;

    public abstract void z0(int i) throws IOException;
}
