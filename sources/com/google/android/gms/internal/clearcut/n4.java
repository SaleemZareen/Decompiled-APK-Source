package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes.dex */
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f5454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzbn f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5456c;

    private n4(ByteBuffer byteBuffer) {
        this.f5454a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private n4(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    private static int A(int i) {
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

    private static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char cCharAt2 = charSequence.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        long j = ((long) i3) + 4294967296L;
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(j);
        throw new IllegalArgumentException(sb2.toString());
    }

    private final void e(int i) throws IOException {
        byte b2 = (byte) i;
        if (!this.f5454a.hasRemaining()) {
            throw new zzft(this.f5454a.position(), this.f5454a.limit());
        }
        this.f5454a.put(b2);
    }

    private final void f(int i) throws IOException {
        while ((i & (-128)) != 0) {
            e((i & 127) | 128);
            i >>>= 7;
        }
        e(i);
    }

    public static int g(int i, t4 t4Var) {
        int iY = y(i);
        int iD = t4Var.d();
        return iY + A(iD) + iD;
    }

    public static int h(int i, String str) {
        return y(i) + r(str);
    }

    public static int i(int i, byte[] bArr) {
        return y(i) + s(bArr);
    }

    public static int m(int i, long j) {
        return y(i) + x(j);
    }

    private static void n(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int i2;
        char cCharAt;
        int i3;
        int i4;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        int i5 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i5 < length) {
                char cCharAt2 = charSequence.charAt(i5);
                if (cCharAt2 >= 128) {
                    if (cCharAt2 < 2048) {
                        i3 = (cCharAt2 >>> 6) | 960;
                    } else {
                        if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                            int i6 = i5 + 1;
                            if (i6 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i6);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i5 = i6;
                                } else {
                                    i5 = i6;
                                }
                            }
                            StringBuilder sb = new StringBuilder(39);
                            sb.append("Unpaired surrogate at index ");
                            sb.append(i5 - 1);
                            throw new IllegalArgumentException(sb.toString());
                        }
                        byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                        i3 = ((cCharAt2 >>> 6) & 63) | 128;
                    }
                    byteBuffer.put((byte) i3);
                    i4 = (cCharAt2 & '?') | 128;
                    i4 = cCharAt2;
                    byteBuffer.put((byte) i4);
                } else {
                    i4 = cCharAt2;
                    byteBuffer.put((byte) i4);
                }
                i5++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i7 = iRemaining + iArrayOffset;
            while (i5 < length2) {
                int i8 = i5 + iArrayOffset;
                if (i8 >= i7 || (cCharAt = charSequence.charAt(i5)) >= 128) {
                    break;
                }
                bArrArray[i8] = (byte) cCharAt;
                i5++;
            }
            if (i5 == length2) {
                i = iArrayOffset + length2;
            } else {
                i = iArrayOffset + i5;
                while (i5 < length2) {
                    char cCharAt4 = charSequence.charAt(i5);
                    if (cCharAt4 >= 128 || i >= i7) {
                        if (cCharAt4 < 2048 && i <= i7 - 2) {
                            int i9 = i + 1;
                            bArrArray[i] = (byte) ((cCharAt4 >>> 6) | 960);
                            i = i9 + 1;
                            bArrArray[i9] = (byte) ((cCharAt4 & '?') | 128);
                        } else {
                            if ((cCharAt4 >= 55296 && 57343 >= cCharAt4) || i > i7 - 3) {
                                if (i > i7 - 4) {
                                    StringBuilder sb2 = new StringBuilder(37);
                                    sb2.append("Failed writing ");
                                    sb2.append(cCharAt4);
                                    sb2.append(" at index ");
                                    sb2.append(i);
                                    throw new ArrayIndexOutOfBoundsException(sb2.toString());
                                }
                                int i10 = i5 + 1;
                                if (i10 != charSequence.length()) {
                                    char cCharAt5 = charSequence.charAt(i10);
                                    if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                        int i11 = i + 1;
                                        bArrArray[i] = (byte) ((codePoint2 >>> 18) | 240);
                                        int i12 = i11 + 1;
                                        bArrArray[i11] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                        int i13 = i12 + 1;
                                        bArrArray[i12] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                        i = i13 + 1;
                                        bArrArray[i13] = (byte) ((codePoint2 & 63) | 128);
                                        i5 = i10;
                                    } else {
                                        i5 = i10;
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder(39);
                                sb3.append("Unpaired surrogate at index ");
                                sb3.append(i5 - 1);
                                throw new IllegalArgumentException(sb3.toString());
                            }
                            int i14 = i + 1;
                            bArrArray[i] = (byte) ((cCharAt4 >>> '\f') | 480);
                            int i15 = i14 + 1;
                            bArrArray[i14] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                            i2 = i15 + 1;
                            bArrArray[i15] = (byte) ((cCharAt4 & '?') | 128);
                        }
                        i5++;
                    } else {
                        i2 = i + 1;
                        bArrArray[i] = (byte) cCharAt4;
                    }
                    i = i2;
                    i5++;
                }
            }
            byteBuffer.position(i - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e2) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e2);
            throw bufferOverflowException;
        }
    }

    public static n4 q(byte[] bArr) {
        return t(bArr, 0, bArr.length);
    }

    public static int r(String str) {
        int iA = a(str);
        return A(iA) + iA;
    }

    public static int s(byte[] bArr) {
        return A(bArr.length) + bArr.length;
    }

    public static n4 t(byte[] bArr, int i, int i2) {
        return new n4(bArr, 0, i2);
    }

    public static long v(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int x(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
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

    public final void b(int i, t4 t4Var) throws IOException {
        j(i, 2);
        if (t4Var.f5496f < 0) {
            t4Var.d();
        }
        f(t4Var.f5496f);
        t4Var.a(this);
    }

    public final void c(int i, String str) throws IOException {
        j(i, 2);
        try {
            int iA = A(str.length());
            if (iA != A(str.length() * 3)) {
                f(a(str));
                n(str, this.f5454a);
                return;
            }
            int iPosition = this.f5454a.position();
            if (this.f5454a.remaining() < iA) {
                throw new zzft(iPosition + iA, this.f5454a.limit());
            }
            this.f5454a.position(iPosition + iA);
            n(str, this.f5454a);
            int iPosition2 = this.f5454a.position();
            this.f5454a.position(iPosition);
            f((iPosition2 - iPosition) - iA);
            this.f5454a.position(iPosition2);
        } catch (BufferOverflowException e2) {
            zzft zzftVar = new zzft(this.f5454a.position(), this.f5454a.limit());
            zzftVar.initCause(e2);
            throw zzftVar;
        }
    }

    public final void d(int i, byte[] bArr) throws IOException {
        j(i, 2);
        f(bArr.length);
        int length = bArr.length;
        if (this.f5454a.remaining() < length) {
            throw new zzft(this.f5454a.position(), this.f5454a.limit());
        }
        this.f5454a.put(bArr, 0, length);
    }

    public final void j(int i, int i2) throws IOException {
        f((i << 3) | i2);
    }

    public final void k(int i, boolean z) throws IOException {
        j(25, 0);
        byte b2 = z ? (byte) 1 : (byte) 0;
        if (!this.f5454a.hasRemaining()) {
            throw new zzft(this.f5454a.position(), this.f5454a.limit());
        }
        this.f5454a.put(b2);
    }

    public final void l(int i, int i2) throws IOException {
        j(i, 0);
        if (i2 >= 0) {
            f(i2);
        } else {
            w(i2);
        }
    }

    public final void o(int i, i2 i2Var) throws IOException {
        if (this.f5455b != null) {
            if (this.f5456c != this.f5454a.position()) {
                this.f5455b.c(this.f5454a.array(), this.f5456c, this.f5454a.position() - this.f5456c);
            }
            zzbn zzbnVar = this.f5455b;
            zzbnVar.n(i, i2Var);
            zzbnVar.b();
            this.f5456c = this.f5454a.position();
        }
        this.f5455b = zzbn.f(this.f5454a);
        this.f5456c = this.f5454a.position();
        zzbn zzbnVar2 = this.f5455b;
        zzbnVar2.n(i, i2Var);
        zzbnVar2.b();
        this.f5456c = this.f5454a.position();
    }

    public final void p() {
        if (this.f5454a.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.f5454a.remaining())));
        }
    }

    public final void u(int i, long j) throws IOException {
        j(i, 0);
        w(j);
    }

    public final void w(long j) throws IOException {
        while (((-128) & j) != 0) {
            e((((int) j) & 127) | 128);
            j >>>= 7;
        }
        e((int) j);
    }
}
