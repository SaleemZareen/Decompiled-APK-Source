package f;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] h = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f11589f;
    long g;

    /* JADX INFO: compiled from: Buffer.java */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            c.this.g0((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            c.this.b0(bArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: Buffer.java */
    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.g, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.g > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.read(bArr, i, i2);
        }
    }

    @Override // f.e
    public byte[] B0(long j) throws EOFException {
        v.b(this.g, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // f.s
    public void C(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        v.b(cVar.g, 0L, j);
        while (j > 0) {
            p pVar = cVar.f11589f;
            if (j < pVar.f11607c - pVar.f11606b) {
                p pVar2 = this.f11589f;
                p pVar3 = pVar2 != null ? pVar2.g : null;
                if (pVar3 != null && pVar3.f11609e) {
                    if ((((long) pVar3.f11607c) + j) - ((long) (pVar3.f11608d ? 0 : pVar3.f11606b)) <= 8192) {
                        pVar.f(pVar3, (int) j);
                        cVar.g -= j;
                        this.g += j;
                        return;
                    }
                }
                cVar.f11589f = pVar.e((int) j);
            }
            p pVar4 = cVar.f11589f;
            long j2 = pVar4.f11607c - pVar4.f11606b;
            cVar.f11589f = pVar4.b();
            p pVar5 = this.f11589f;
            if (pVar5 == null) {
                this.f11589f = pVar4;
                pVar4.g = pVar4;
                pVar4.f11610f = pVar4;
            } else {
                pVar5.g.c(pVar4);
                pVar4.a();
            }
            cVar.g -= j2;
            this.g += j2;
            j -= j2;
        }
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d D1(String str) throws IOException {
        p0(str);
        return this;
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d E1(long j) throws IOException {
        h0(j);
        return this;
    }

    public String F(long j) throws EOFException {
        return v(j, v.f11617a);
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d H(long j) throws IOException {
        i0(j);
        return this;
    }

    String K(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (k(j2) == 13) {
                String strF = F(j2);
                skip(2L);
                return strF;
            }
        }
        String strF2 = F(j);
        skip(1L);
        return strF2;
    }

    @Override // f.e
    public f L(long j) throws EOFException {
        return new f(B0(j));
    }

    @Override // f.e
    public long L1(byte b2) {
        return m(b2, 0L, Long.MAX_VALUE);
    }

    int N(m mVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        p pVar;
        p pVar2 = this.f11589f;
        int i5 = -2;
        if (pVar2 == null) {
            if (z) {
                return -2;
            }
            return mVar.indexOf(f.j);
        }
        byte[] bArr = pVar2.f11605a;
        int i6 = pVar2.f11606b;
        int i7 = pVar2.f11607c;
        int[] iArr = mVar.g;
        p pVar3 = pVar2;
        int i8 = 0;
        int i9 = -1;
        loop0: while (true) {
            int i10 = i8 + 1;
            int i11 = iArr[i8];
            int i12 = i10 + 1;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i9 = i13;
            }
            if (pVar3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr[i6] & 255;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i = iArr[i12 + i11];
                        if (i14 == i7) {
                            pVar3 = pVar3.f11610f;
                            i2 = pVar3.f11606b;
                            bArr = pVar3.f11605a;
                            i7 = pVar3.f11607c;
                            if (pVar3 == pVar2) {
                                pVar3 = null;
                            }
                        } else {
                            i2 = i14;
                        }
                    } else {
                        i12++;
                    }
                }
                return i9;
            }
            int i17 = i12 + (i11 * (-1));
            while (true) {
                int i18 = i6 + 1;
                int i19 = i12 + 1;
                if ((bArr[i6] & 255) != iArr[i12]) {
                    return i9;
                }
                boolean z2 = i19 == i17;
                if (i18 == i7) {
                    p pVar4 = pVar3.f11610f;
                    i4 = pVar4.f11606b;
                    byte[] bArr2 = pVar4.f11605a;
                    i3 = pVar4.f11607c;
                    if (pVar4 != pVar2) {
                        pVar = pVar4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        pVar = null;
                    }
                } else {
                    p pVar5 = pVar3;
                    i3 = i7;
                    i4 = i18;
                    pVar = pVar5;
                }
                if (z2) {
                    i = iArr[i19];
                    i2 = i4;
                    i7 = i3;
                    pVar3 = pVar;
                    break;
                }
                i6 = i4;
                i7 = i3;
                i12 = i19;
                pVar3 = pVar;
            }
            if (i >= 0) {
                return i;
            }
            i8 = -i;
            i6 = i2;
            i5 = -2;
        }
        return z ? i5 : i9;
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d O0(f fVar) throws IOException {
        V(fVar);
        return this;
    }

    @Override // f.e
    public long O1() {
        int i;
        int i2;
        if (this.g == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j = 0;
        boolean z = false;
        do {
            p pVar = this.f11589f;
            byte[] bArr = pVar.f11605a;
            int i4 = pVar.f11606b;
            int i5 = pVar.f11607c;
            while (i4 < i5) {
                byte b2 = bArr[i4];
                if (b2 < 48 || b2 > 57) {
                    if (b2 >= 97 && b2 <= 102) {
                        i = b2 - 97;
                    } else {
                        if (b2 < 65 || b2 > 70) {
                            if (i3 != 0) {
                                z = true;
                                break;
                            }
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                        }
                        i = b2 - 65;
                    }
                    i2 = i + 10;
                } else {
                    i2 = b2 - 48;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    c cVar = new c();
                    cVar.i0(j);
                    cVar.g0(b2);
                    throw new NumberFormatException("Number too large: " + cVar.y());
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.f11589f = pVar.b();
                q.a(pVar);
            } else {
                pVar.f11606b = i4;
            }
            if (z) {
                break;
            }
        } while (this.f11589f != null);
        this.g -= (long) i3;
        return j;
    }

    public final long P() {
        return this.g;
    }

    @Override // f.e
    public InputStream P1() {
        return new b();
    }

    public final f Q() {
        long j = this.g;
        if (j <= 2147483647L) {
            return S((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.g);
    }

    @Override // f.e
    public short Q0() {
        return v.d(readShort());
    }

    public final f S(int i) {
        return i == 0 ? f.j : new r(this, i);
    }

    p T(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        p pVar = this.f11589f;
        if (pVar == null) {
            p pVarB = q.b();
            this.f11589f = pVarB;
            pVarB.g = pVarB;
            pVarB.f11610f = pVarB;
            return pVarB;
        }
        p pVar2 = pVar.g;
        if (pVar2.f11607c + i <= 8192 && pVar2.f11609e) {
            return pVar2;
        }
        p pVarB2 = q.b();
        pVar2.c(pVarB2);
        return pVarB2;
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d U(int i) throws IOException {
        m0(i);
        return this;
    }

    public c V(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.U(this);
        return this;
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d V0() throws IOException {
        i();
        return this;
    }

    @Override // f.e
    public int V1(m mVar) {
        int iN = N(mVar, false);
        if (iN == -1) {
            return -1;
        }
        try {
            skip(mVar.f11601f[iN].O());
            return iN;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final void a() {
        try {
            skip(this.g);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public c a0(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        b0(bArr, 0, bArr.length);
        return this;
    }

    @Override // f.t
    public long a1(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.g;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        cVar.C(this, j);
        return j;
    }

    public c b0(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        v.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            p pVarT = T(1);
            int iMin = Math.min(i3 - i, 8192 - pVarT.f11607c);
            System.arraycopy(bArr, i, pVarT.f11605a, pVarT.f11607c, iMin);
            i += iMin;
            pVarT.f11607c += iMin;
        }
        this.g += j;
        return this;
    }

    @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.g == 0) {
            return cVar;
        }
        p pVarD = this.f11589f.d();
        cVar.f11589f = pVarD;
        pVarD.g = pVarD;
        pVarD.f11610f = pVarD;
        p pVar = this.f11589f;
        while (true) {
            pVar = pVar.f11610f;
            if (pVar == this.f11589f) {
                cVar.g = this.g;
                return cVar;
            }
            cVar.f11589f.g.c(pVar.d());
        }
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d d0(int i) throws IOException {
        k0(i);
        return this;
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d e(byte[] bArr, int i, int i2) throws IOException {
        b0(bArr, i, i2);
        return this;
    }

    public long e0(t tVar) throws IOException {
        if (tVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA1 = tVar.a1(this, 8192L);
            if (jA1 == -1) {
                return j;
            }
            j += jA1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.g;
        if (j != cVar.g) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        p pVar = this.f11589f;
        p pVar2 = cVar.f11589f;
        int i = pVar.f11606b;
        int i2 = pVar2.f11606b;
        while (j2 < this.g) {
            long jMin = Math.min(pVar.f11607c - i, pVar2.f11607c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (pVar.f11605a[i] != pVar2.f11605a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == pVar.f11607c) {
                pVar = pVar.f11610f;
                i = pVar.f11606b;
            }
            if (i2 == pVar2.f11607c) {
                pVar2 = pVar2.f11610f;
                i2 = pVar2.f11606b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // f.e
    public String f1(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jM = m((byte) 10, 0L, j2);
        if (jM != -1) {
            return K(jM);
        }
        if (j2 < P() && k(j2 - 1) == 13 && k(j2) == 10) {
            return K(j2);
        }
        c cVar = new c();
        h(cVar, 0L, Math.min(32L, P()));
        throw new EOFException("\\n not found: limit=" + Math.min(P(), j) + " content=" + cVar.u().v() + (char) 8230);
    }

    @Override // f.d, f.s, java.io.Flushable
    public void flush() {
    }

    public final long g() {
        long j = this.g;
        if (j == 0) {
            return 0L;
        }
        p pVar = this.f11589f.g;
        int i = pVar.f11607c;
        return (i >= 8192 || !pVar.f11609e) ? j : j - ((long) (i - pVar.f11606b));
    }

    public c g0(int i) {
        p pVarT = T(1);
        byte[] bArr = pVarT.f11605a;
        int i2 = pVarT.f11607c;
        pVarT.f11607c = i2 + 1;
        bArr[i2] = (byte) i;
        this.g++;
        return this;
    }

    public final c h(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        v.b(this.g, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.g += j2;
        p pVar = this.f11589f;
        while (true) {
            int i = pVar.f11607c;
            int i2 = pVar.f11606b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            pVar = pVar.f11610f;
        }
        while (j2 > 0) {
            p pVarD = pVar.d();
            int i3 = (int) (((long) pVarD.f11606b) + j);
            pVarD.f11606b = i3;
            pVarD.f11607c = Math.min(i3 + ((int) j2), pVarD.f11607c);
            p pVar2 = cVar.f11589f;
            if (pVar2 == null) {
                pVarD.g = pVarD;
                pVarD.f11610f = pVarD;
                cVar.f11589f = pVarD;
            } else {
                pVar2.g.c(pVarD);
            }
            j2 -= (long) (pVarD.f11607c - pVarD.f11606b);
            pVar = pVar.f11610f;
            j = 0;
        }
        return this;
    }

    public c h0(long j) {
        if (j == 0) {
            g0(48);
            return this;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                p0("-9223372036854775808");
                return this;
            }
            z = true;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        p pVarT = T(i);
        byte[] bArr = pVarT.f11605a;
        int i2 = pVarT.f11607c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = h[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        pVarT.f11607c += i;
        this.g += (long) i;
        return this;
    }

    public int hashCode() {
        p pVar = this.f11589f;
        if (pVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = pVar.f11607c;
            for (int i3 = pVar.f11606b; i3 < i2; i3++) {
                i = (i * 31) + pVar.f11605a[i3];
            }
            pVar = pVar.f11610f;
        } while (pVar != this.f11589f);
        return i;
    }

    public c i() {
        return this;
    }

    public c i0(long j) {
        if (j == 0) {
            g0(48);
            return this;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        p pVarT = T(iNumberOfTrailingZeros);
        byte[] bArr = pVarT.f11605a;
        int i = pVarT.f11607c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = h[(int) (15 & j)];
            j >>>= 4;
        }
        pVarT.f11607c += iNumberOfTrailingZeros;
        this.g += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // f.e
    public long j1(s sVar) throws IOException {
        long j = this.g;
        if (j > 0) {
            sVar.C(this, j);
        }
        return j;
    }

    public final byte k(long j) {
        int i;
        v.b(this.g, j, 1L);
        long j2 = this.g;
        if (j2 - j <= j) {
            long j3 = j - j2;
            p pVar = this.f11589f;
            do {
                pVar = pVar.g;
                int i2 = pVar.f11607c;
                i = pVar.f11606b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return pVar.f11605a[i + ((int) j3)];
        }
        p pVar2 = this.f11589f;
        while (true) {
            int i3 = pVar2.f11607c;
            int i4 = pVar2.f11606b;
            long j4 = i3 - i4;
            if (j < j4) {
                return pVar2.f11605a[i4 + ((int) j)];
            }
            j -= j4;
            pVar2 = pVar2.f11610f;
        }
    }

    public c k0(int i) {
        p pVarT = T(4);
        byte[] bArr = pVarT.f11605a;
        int i2 = pVarT.f11607c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        pVarT.f11607c = i5 + 1;
        this.g += 4;
        return this;
    }

    @Override // f.e, f.d
    public c l() {
        return this;
    }

    public long m(byte b2, long j, long j2) {
        p pVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.g), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.g;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (pVar = this.f11589f) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                pVar = pVar.g;
                j4 -= (long) (pVar.f11607c - pVar.f11606b);
            }
        } else {
            while (true) {
                long j6 = ((long) (pVar.f11607c - pVar.f11606b)) + j3;
                if (j6 >= j) {
                    break;
                }
                pVar = pVar.f11610f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = pVar.f11605a;
            int iMin = (int) Math.min(pVar.f11607c, (((long) pVar.f11606b) + j5) - j4);
            for (int i = (int) ((((long) pVar.f11606b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - pVar.f11606b)) + j4;
                }
            }
            j4 += (long) (pVar.f11607c - pVar.f11606b);
            pVar = pVar.f11610f;
            j7 = j4;
        }
        return -1L;
    }

    public c m0(int i) {
        p pVarT = T(2);
        byte[] bArr = pVarT.f11605a;
        int i2 = pVarT.f11607c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        pVarT.f11607c = i3 + 1;
        this.g += 2;
        return this;
    }

    public c n0(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(v.f11617a)) {
            v0(str, i, i2);
            return this;
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        b0(bytes, 0, bytes.length);
        return this;
    }

    @Override // f.e
    public String o0() throws EOFException {
        return f1(Long.MAX_VALUE);
    }

    public OutputStream p() {
        return new a();
    }

    public c p0(String str) {
        v0(str, 0, str.length());
        return this;
    }

    @Override // f.e
    public c q() {
        return this;
    }

    @Override // f.t
    public u r() {
        return u.f11613d;
    }

    public int read(byte[] bArr, int i, int i2) {
        v.b(bArr.length, i, i2);
        p pVar = this.f11589f;
        if (pVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, pVar.f11607c - pVar.f11606b);
        System.arraycopy(pVar.f11605a, pVar.f11606b, bArr, i, iMin);
        int i3 = pVar.f11606b + iMin;
        pVar.f11606b = i3;
        this.g -= (long) iMin;
        if (i3 == pVar.f11607c) {
            this.f11589f = pVar.b();
            q.a(pVar);
        }
        return iMin;
    }

    @Override // f.e
    public byte readByte() {
        long j = this.g;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        p pVar = this.f11589f;
        int i = pVar.f11606b;
        int i2 = pVar.f11607c;
        int i3 = i + 1;
        byte b2 = pVar.f11605a[i];
        this.g = j - 1;
        if (i3 == i2) {
            this.f11589f = pVar.b();
            q.a(pVar);
        } else {
            pVar.f11606b = i3;
        }
        return b2;
    }

    @Override // f.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // f.e
    public int readInt() {
        long j = this.g;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.g);
        }
        p pVar = this.f11589f;
        int i = pVar.f11606b;
        int i2 = pVar.f11607c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = pVar.f11605a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.g = j - 4;
        if (i8 == i2) {
            this.f11589f = pVar.b();
            q.a(pVar);
        } else {
            pVar.f11606b = i8;
        }
        return i9;
    }

    @Override // f.e
    public short readShort() {
        long j = this.g;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.g);
        }
        p pVar = this.f11589f;
        int i = pVar.f11606b;
        int i2 = pVar.f11607c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = pVar.f11605a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.g = j - 2;
        if (i4 == i2) {
            this.f11589f = pVar.b();
            q.a(pVar);
        } else {
            pVar.f11606b = i4;
        }
        return (short) i5;
    }

    public byte[] s() {
        try {
            return B0(this.g);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // f.e
    public void skip(long j) throws EOFException {
        while (j > 0) {
            p pVar = this.f11589f;
            if (pVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, pVar.f11607c - pVar.f11606b);
            long j2 = iMin;
            this.g -= j2;
            j -= j2;
            p pVar2 = this.f11589f;
            int i = pVar2.f11606b + iMin;
            pVar2.f11606b = i;
            if (i == pVar2.f11607c) {
                this.f11589f = pVar2.b();
                q.a(pVar2);
            }
        }
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d t(byte[] bArr) throws IOException {
        a0(bArr);
        return this;
    }

    @Override // f.e
    public int t0() {
        return v.c(readInt());
    }

    public String toString() {
        return Q().toString();
    }

    public f u() {
        return new f(s());
    }

    public String v(long j, Charset charset) throws EOFException {
        v.b(this.g, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return BuildConfig.FLAVOR;
        }
        p pVar = this.f11589f;
        if (((long) pVar.f11606b) + j > pVar.f11607c) {
            return new String(B0(j), charset);
        }
        String str = new String(pVar.f11605a, pVar.f11606b, (int) j, charset);
        int i = (int) (((long) pVar.f11606b) + j);
        pVar.f11606b = i;
        this.g -= j;
        if (i == pVar.f11607c) {
            this.f11589f = pVar.b();
            q.a(pVar);
        }
        return str;
    }

    public c v0(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                p pVarT = T(1);
                byte[] bArr = pVarT.f11605a;
                int i3 = pVarT.f11607c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = pVarT.f11607c;
                int i6 = (i3 + i4) - i5;
                pVarT.f11607c = i5 + i6;
                this.g += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    g0((cCharAt >> 6) | 192);
                    g0((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    g0((cCharAt >> '\f') | 224);
                    g0(((cCharAt >> 6) & 63) | 128);
                    g0((cCharAt & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        g0(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        g0((i8 >> 18) | 240);
                        g0(((i8 >> 12) & 63) | 128);
                        g0(((i8 >> 6) & 63) | 128);
                        g0((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            p pVarT = T(1);
            int iMin = Math.min(i, 8192 - pVarT.f11607c);
            byteBuffer.get(pVarT.f11605a, pVarT.f11607c, iMin);
            i -= iMin;
            pVarT.f11607c += iMin;
        }
        this.g += (long) iRemaining;
        return iRemaining;
    }

    @Override // f.e
    public boolean x0() {
        return this.g == 0;
    }

    public String y() {
        try {
            return v(this.g, v.f11617a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // f.d
    public /* bridge */ /* synthetic */ d y0(int i) throws IOException {
        g0(i);
        return this;
    }

    public c z0(int i) {
        if (i < 128) {
            g0(i);
        } else if (i < 2048) {
            g0((i >> 6) | 192);
            g0((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                g0((i >> 12) | 224);
                g0(((i >> 6) & 63) | 128);
                g0((i & 63) | 128);
            } else {
                g0(63);
            }
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
            }
            g0((i >> 18) | 240);
            g0(((i >> 12) & 63) | 128);
            g0(((i >> 6) & 63) | 128);
            g0((i & 63) | 128);
        }
        return this;
    }

    @Override // f.e
    public void z1(long j) throws EOFException {
        if (this.g < j) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        p pVar = this.f11589f;
        if (pVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pVar.f11607c - pVar.f11606b);
        byteBuffer.put(pVar.f11605a, pVar.f11606b, iMin);
        int i = pVar.f11606b + iMin;
        pVar.f11606b = i;
        this.g -= (long) iMin;
        if (i == pVar.f11607c) {
            this.f11589f = pVar.b();
            q.a(pVar);
        }
        return iMin;
    }
}
