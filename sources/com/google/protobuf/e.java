package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: BinaryReader.java */
/* JADX INFO: loaded from: classes.dex */
abstract class e implements e1 {

    /* JADX INFO: compiled from: BinaryReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9758a;

        static {
            int[] iArr = new int[r1.b.values().length];
            f9758a = iArr;
            try {
                iArr[r1.b.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9758a[r1.b.s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9758a[r1.b.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9758a[r1.b.u.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9758a[r1.b.n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9758a[r1.b.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9758a[r1.b.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9758a[r1.b.l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9758a[r1.b.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9758a[r1.b.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9758a[r1.b.v.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9758a[r1.b.w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9758a[r1.b.x.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9758a[r1.b.y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9758a[r1.b.p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9758a[r1.b.t.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9758a[r1.b.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: BinaryReader.java */
    private static final class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f9759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f9760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9764f;

        public b(ByteBuffer byteBuffer, boolean z) {
            super(null);
            this.f9759a = z;
            this.f9760b = byteBuffer.array();
            this.f9761c = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f9762d = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean R() {
            return this.f9761c == this.f9762d;
        }

        private byte S() throws IOException {
            int i = this.f9761c;
            if (i == this.f9762d) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.f9760b;
            this.f9761c = i + 1;
            return bArr[i];
        }

        private Object T(r1.b bVar, Class<?> cls, o oVar) throws IOException {
            switch (a.f9758a[bVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(r());
                case 2:
                    return B();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(c());
                case 5:
                    return Integer.valueOf(p());
                case 6:
                    return Long.valueOf(f());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(E());
                case 9:
                    return Long.valueOf(L());
                case 10:
                    return m(cls, oVar);
                case 11:
                    return Integer.valueOf(G());
                case 12:
                    return Long.valueOf(v());
                case 13:
                    return Integer.valueOf(h());
                case 14:
                    return Long.valueOf(k());
                case 15:
                    return M();
                case 16:
                    return Integer.valueOf(D());
                case 17:
                    return Long.valueOf(d());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T U(f1<T> f1Var, o oVar) throws IOException {
            int i = this.f9764f;
            this.f9764f = r1.c(r1.a(this.f9763e), 4);
            try {
                T tG = f1Var.g();
                f1Var.h(tG, this, oVar);
                f1Var.e(tG);
                if (this.f9763e != this.f9764f) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f9764f = i;
                return tG;
            } catch (Throwable th) {
                this.f9764f = i;
                throw th;
            }
        }

        private int V() throws IOException {
            f0(4);
            return W();
        }

        private int W() {
            int i = this.f9761c;
            byte[] bArr = this.f9760b;
            this.f9761c = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long X() throws IOException {
            f0(8);
            return Y();
        }

        private long Y() {
            int i = this.f9761c;
            byte[] bArr = this.f9760b;
            this.f9761c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private <T> T Z(f1<T> f1Var, o oVar) throws IOException {
            int iC0 = c0();
            f0(iC0);
            int i = this.f9762d;
            int i2 = this.f9761c + iC0;
            this.f9762d = i2;
            try {
                T tG = f1Var.g();
                f1Var.h(tG, this, oVar);
                f1Var.e(tG);
                if (this.f9761c != i2) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f9762d = i;
                return tG;
            } catch (Throwable th) {
                this.f9762d = i;
                throw th;
            }
        }

        private int c0() throws IOException {
            int i;
            int i2 = this.f9761c;
            int i3 = this.f9762d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.f9760b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f9761c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return (int) e0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        i7 = i5 + 1;
                        byte b3 = bArr[i5];
                        i = (i9 ^ (b3 << 28)) ^ 266354560;
                        if (b3 < 0) {
                            i5 = i7 + 1;
                            if (bArr[i7] < 0) {
                                i7 = i5 + 1;
                                if (bArr[i5] < 0) {
                                    i5 = i7 + 1;
                                    if (bArr[i7] < 0) {
                                        i7 = i5 + 1;
                                        if (bArr[i5] < 0) {
                                            i5 = i7 + 1;
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.e();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i7;
            }
            this.f9761c = i5;
            return i;
        }

        private long e0() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bS = S();
                j |= ((long) (bS & 127)) << i;
                if ((bS & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.e();
        }

        private void f0(int i) throws IOException {
            if (i < 0 || i > this.f9762d - this.f9761c) {
                throw InvalidProtocolBufferException.j();
            }
        }

        private void g0(int i) throws IOException {
            if (this.f9761c != i) {
                throw InvalidProtocolBufferException.j();
            }
        }

        private void h0(int i) throws IOException {
            if (r1.b(this.f9763e) != i) {
                throw InvalidProtocolBufferException.d();
            }
        }

        private void i0(int i) throws IOException {
            f0(i);
            this.f9761c += i;
        }

        private void j0() throws IOException {
            int i = this.f9764f;
            this.f9764f = r1.c(r1.a(this.f9763e), 4);
            while (t() != Integer.MAX_VALUE && F()) {
            }
            if (this.f9763e != this.f9764f) {
                throw InvalidProtocolBufferException.g();
            }
            this.f9764f = i;
        }

        private void k0() throws IOException {
            int i = this.f9762d;
            int i2 = this.f9761c;
            if (i - i2 >= 10) {
                byte[] bArr = this.f9760b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.f9761c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            l0();
        }

        private void l0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (S() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.e();
        }

        private void m0(int i) throws IOException {
            f0(i);
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.g();
            }
        }

        private void n0(int i) throws IOException {
            f0(i);
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.g();
            }
        }

        @Override // com.google.protobuf.e1
        public <T> T A(f1<T> f1Var, o oVar) throws IOException {
            h0(3);
            return (T) U(f1Var, oVar);
        }

        @Override // com.google.protobuf.e1
        public h B() throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return h.g;
            }
            f0(iC0);
            h hVarG = this.f9759a ? h.G(this.f9760b, this.f9761c, iC0) : h.e(this.f9760b, this.f9761c, iC0);
            this.f9761c += iC0;
            return hVarG;
        }

        @Override // com.google.protobuf.e1
        public void C(List<Float> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof v)) {
                int iB = r1.b(this.f9763e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.f9761c + iC0;
                    while (this.f9761c < i3) {
                        list.add(Float.valueOf(Float.intBitsToFloat(W())));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            v vVar = (v) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.f9761c + iC1;
                while (this.f9761c < i4) {
                    vVar.e(Float.intBitsToFloat(W()));
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                vVar.e(readFloat());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public int D() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.e1
        public int E() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.e1
        public boolean F() throws IOException {
            int i;
            if (R() || (i = this.f9763e) == this.f9764f) {
                return false;
            }
            int iB = r1.b(i);
            if (iB == 0) {
                k0();
                return true;
            }
            if (iB == 1) {
                i0(8);
                return true;
            }
            if (iB == 2) {
                i0(c0());
                return true;
            }
            if (iB == 3) {
                j0();
                return true;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.d();
            }
            i0(4);
            return true;
        }

        @Override // com.google.protobuf.e1
        public int G() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.e1
        public void H(List<h> list) throws IOException {
            int i;
            if (r1.b(this.f9763e) != 2) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(B());
                if (R()) {
                    return;
                } else {
                    i = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i;
        }

        @Override // com.google.protobuf.e1
        public void I(List<Double> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l)) {
                int iB = r1.b(this.f9763e);
                if (iB == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.f9761c + iC0;
                while (this.f9761c < i3) {
                    list.add(Double.valueOf(Double.longBitsToDouble(Y())));
                }
                return;
            }
            l lVar = (l) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 1) {
                do {
                    lVar.e(readDouble());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.f9761c + iC1;
            while (this.f9761c < i4) {
                lVar.e(Double.longBitsToDouble(Y()));
            }
        }

        @Override // com.google.protobuf.e1
        public void J(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = r1.b(this.f9763e);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(L()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = this.f9761c + c0();
                while (this.f9761c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 0) {
                do {
                    h0Var.f(L());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = this.f9761c + c0();
            while (this.f9761c < iC1) {
                h0Var.f(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.e1
        public void K(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = r1.b(this.f9763e);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(v()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.f9761c + iC0;
                while (this.f9761c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 1) {
                do {
                    h0Var.f(v());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.f9761c + iC1;
            while (this.f9761c < i4) {
                h0Var.f(Y());
            }
        }

        @Override // com.google.protobuf.e1
        public long L() throws IOException {
            h0(0);
            return d0();
        }

        @Override // com.google.protobuf.e1
        public String M() throws IOException {
            return a0(true);
        }

        @Override // com.google.protobuf.e1
        public void N(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = r1.b(this.f9763e);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(f()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.f9761c + iC0;
                while (this.f9761c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 1) {
                do {
                    h0Var.f(f());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.f9761c + iC1;
            while (this.f9761c < i4) {
                h0Var.f(Y());
            }
        }

        @Override // com.google.protobuf.e1
        public void O(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB == 0) {
                    do {
                        list.add(Integer.valueOf(E()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = this.f9761c + c0();
                while (this.f9761c < iC0) {
                    list.add(Integer.valueOf(c0()));
                }
                g0(iC0);
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 0) {
                do {
                    yVar.p0(E());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = this.f9761c + c0();
            while (this.f9761c < iC1) {
                yVar.p0(c0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.e1
        public void P(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iC0 = this.f9761c + c0();
                    while (this.f9761c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(c()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC1 = this.f9761c + c0();
                while (this.f9761c < iC1) {
                    yVar.p0(c0());
                }
                return;
            }
            do {
                yVar.p0(c());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public int a() {
            return this.f9763e;
        }

        public String a0(boolean z) throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return BuildConfig.FLAVOR;
            }
            f0(iC0);
            if (z) {
                byte[] bArr = this.f9760b;
                int i = this.f9761c;
                if (!q1.n(bArr, i, i + iC0)) {
                    throw InvalidProtocolBufferException.c();
                }
            }
            String str = new String(this.f9760b, this.f9761c, iC0, z.f9878a);
            this.f9761c += iC0;
            return str;
        }

        @Override // com.google.protobuf.e1
        public void b(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iC0 = this.f9761c + c0();
                    while (this.f9761c < iC0) {
                        list.add(Integer.valueOf(i.b(c0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(h()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC1 = this.f9761c + c0();
                while (this.f9761c < iC1) {
                    yVar.p0(i.b(c0()));
                }
                return;
            }
            do {
                yVar.p0(h());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        public void b0(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (r1.b(this.f9763e) != 2) {
                throw InvalidProtocolBufferException.d();
            }
            if (!(list instanceof f0) || z) {
                do {
                    list.add(a0(z));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            f0 f0Var = (f0) list;
            do {
                f0Var.h0(B());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public int c() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.e1
        public long d() throws IOException {
            h0(0);
            return d0();
        }

        public long d0() throws IOException {
            long j;
            long j2;
            long j3;
            long j4;
            int i;
            int i2 = this.f9761c;
            int i3 = this.f9762d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.f9760b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f9761c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return e0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 >= 0) {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i5 = i7;
                    j4 = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        long j5 = i9;
                        int i10 = i5 + 1;
                        long j6 = j5 ^ (((long) bArr[i5]) << 28);
                        if (j6 >= 0) {
                            j3 = 266354560;
                        } else {
                            i5 = i10 + 1;
                            long j7 = j6 ^ (((long) bArr[i10]) << 35);
                            if (j7 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i10 = i5 + 1;
                                j6 = j7 ^ (((long) bArr[i5]) << 42);
                                if (j6 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i5 = i10 + 1;
                                    j7 = j6 ^ (((long) bArr[i10]) << 49);
                                    if (j7 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        int i11 = i5 + 1;
                                        j = (j7 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                        if (j < 0) {
                                            i5 = i11 + 1;
                                            if (bArr[i11] < 0) {
                                                throw InvalidProtocolBufferException.e();
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                    }
                                    j4 = j;
                                }
                            }
                            j = j7 ^ j2;
                            j4 = j;
                        }
                        j4 = j3 ^ j6;
                        i5 = i10;
                    }
                }
                this.f9761c = i5;
                return j4;
            }
            i = i6 ^ (-128);
            j4 = i;
            this.f9761c = i5;
            return j4;
        }

        @Override // com.google.protobuf.e1
        public void e(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.f9761c + iC0;
                    while (this.f9761c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Integer.valueOf(p()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.f9761c + iC1;
                while (this.f9761c < i4) {
                    yVar.p0(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                yVar.p0(p());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public long f() throws IOException {
            h0(1);
            return X();
        }

        @Override // com.google.protobuf.e1
        public void g(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.f9761c + iC0;
                    while (this.f9761c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Integer.valueOf(G()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.f9761c + iC1;
                while (this.f9761c < i4) {
                    yVar.p0(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                yVar.p0(G());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public int h() throws IOException {
            h0(0);
            return i.b(c0());
        }

        @Override // com.google.protobuf.e1
        public void i(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = r1.b(this.f9763e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iC0 = this.f9761c + c0();
                    while (this.f9761c < iC0) {
                        list.add(Long.valueOf(i.c(d0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(k()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC1 = this.f9761c + c0();
                while (this.f9761c < iC1) {
                    h0Var.f(i.c(d0()));
                }
                return;
            }
            do {
                h0Var.f(k());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.e1
        public <T> void j(List<T> list, f1<T> f1Var, o oVar) throws IOException {
            int i;
            if (r1.b(this.f9763e) != 3) {
                throw InvalidProtocolBufferException.d();
            }
            int i2 = this.f9763e;
            do {
                list.add(U(f1Var, oVar));
                if (R()) {
                    return;
                } else {
                    i = this.f9761c;
                }
            } while (c0() == i2);
            this.f9761c = i;
        }

        @Override // com.google.protobuf.e1
        public long k() throws IOException {
            h0(0);
            return i.c(d0());
        }

        @Override // com.google.protobuf.e1
        public void l(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof y)) {
                int iB = r1.b(this.f9763e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iC0 = this.f9761c + c0();
                    while (this.f9761c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(D()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            y yVar = (y) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC1 = this.f9761c + c0();
                while (this.f9761c < iC1) {
                    yVar.p0(c0());
                }
                return;
            }
            do {
                yVar.p0(D());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public <T> T m(Class<T> cls, o oVar) throws IOException {
            h0(2);
            return (T) Z(b1.a().d(cls), oVar);
        }

        @Override // com.google.protobuf.e1
        public void n(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof f)) {
                int iB = r1.b(this.f9763e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iC0 = this.f9761c + c0();
                    while (this.f9761c < iC0) {
                        list.add(Boolean.valueOf(c0() != 0));
                    }
                    g0(iC0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(r()));
                    if (R()) {
                        return;
                    } else {
                        i = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i;
                return;
            }
            f fVar = (f) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC1 = this.f9761c + c0();
                while (this.f9761c < iC1) {
                    fVar.f(c0() != 0);
                }
                g0(iC1);
                return;
            }
            do {
                fVar.f(r());
                if (R()) {
                    return;
                } else {
                    i2 = this.f9761c;
                }
            } while (c0() == this.f9763e);
            this.f9761c = i2;
        }

        @Override // com.google.protobuf.e1
        public String o() throws IOException {
            return a0(false);
        }

        @Override // com.google.protobuf.e1
        public int p() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.e1
        public <T> T q(Class<T> cls, o oVar) throws IOException {
            h0(3);
            return (T) U(b1.a().d(cls), oVar);
        }

        @Override // com.google.protobuf.e1
        public boolean r() throws IOException {
            h0(0);
            return c0() != 0;
        }

        @Override // com.google.protobuf.e1
        public double readDouble() throws IOException {
            h0(1);
            return Double.longBitsToDouble(X());
        }

        @Override // com.google.protobuf.e1
        public float readFloat() throws IOException {
            h0(5);
            return Float.intBitsToFloat(V());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.e1
        public <T> void s(List<T> list, f1<T> f1Var, o oVar) throws IOException {
            int i;
            if (r1.b(this.f9763e) != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int i2 = this.f9763e;
            do {
                list.add(Z(f1Var, oVar));
                if (R()) {
                    return;
                } else {
                    i = this.f9761c;
                }
            } while (c0() == i2);
            this.f9761c = i;
        }

        @Override // com.google.protobuf.e1
        public int t() throws IOException {
            if (R()) {
                return Integer.MAX_VALUE;
            }
            int iC0 = c0();
            this.f9763e = iC0;
            if (iC0 == this.f9764f) {
                return Integer.MAX_VALUE;
            }
            return r1.a(iC0);
        }

        @Override // com.google.protobuf.e1
        public void u(List<String> list) throws IOException {
            b0(list, false);
        }

        @Override // com.google.protobuf.e1
        public long v() throws IOException {
            h0(1);
            return X();
        }

        @Override // com.google.protobuf.e1
        public <T> T w(f1<T> f1Var, o oVar) throws IOException {
            h0(2);
            return (T) Z(f1Var, oVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.e1
        public <K, V> void x(Map<K, V> map, j0.a<K, V> aVar, o oVar) throws IOException {
            h0(2);
            int iC0 = c0();
            f0(iC0);
            int i = this.f9762d;
            this.f9762d = this.f9761c + iC0;
            try {
                Object objT = aVar.f9801b;
                Object objT2 = aVar.f9803d;
                while (true) {
                    int iT = t();
                    if (iT == Integer.MAX_VALUE) {
                        map.put(objT, objT2);
                        this.f9762d = i;
                        return;
                    } else if (iT == 1) {
                        objT = T(aVar.f9800a, null, null);
                    } else if (iT != 2) {
                        try {
                            if (!F()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!F()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objT2 = T(aVar.f9802c, aVar.f9803d.getClass(), oVar);
                    }
                }
            } catch (Throwable th) {
                this.f9762d = i;
                throw th;
            }
        }

        @Override // com.google.protobuf.e1
        public void y(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = r1.b(this.f9763e);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(d()));
                        if (R()) {
                            return;
                        } else {
                            i = this.f9761c;
                        }
                    } while (c0() == this.f9763e);
                    this.f9761c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iC0 = this.f9761c + c0();
                while (this.f9761c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = r1.b(this.f9763e);
            if (iB2 == 0) {
                do {
                    h0Var.f(d());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.f9761c;
                    }
                } while (c0() == this.f9763e);
                this.f9761c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iC1 = this.f9761c + c0();
            while (this.f9761c < iC1) {
                h0Var.f(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.e1
        public void z(List<String> list) throws IOException {
            b0(list, true);
        }
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e Q(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    private e() {
    }
}
