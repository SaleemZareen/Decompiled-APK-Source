package org.apache.commons.codec.b;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {
    static final byte[] k = {13, 10};
    private static final byte[] l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] m = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] n = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f12386f;
    private final byte[] g;
    private final byte[] h;
    private final int i;
    private final int j;

    public a() {
        this(0);
    }

    public static byte[] m(byte[] bArr) {
        return new a().d(bArr);
    }

    public static byte[] n(byte[] bArr) {
        return o(bArr, false);
    }

    public static byte[] o(byte[] bArr, boolean z) {
        return p(bArr, z, false);
    }

    public static byte[] p(byte[] bArr, boolean z, boolean z2) {
        return q(bArr, z, z2, Integer.MAX_VALUE);
    }

    public static byte[] q(byte[] bArr, boolean z, boolean z2, int i) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z ? new a(z2) : new a(0, k, z2);
        long jI = aVar.i(bArr);
        if (jI <= i) {
            return aVar.f(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + jI + ") than the specified maximum size of " + i);
    }

    @Override // org.apache.commons.codec.b.b
    void c(byte[] bArr, int i, int i2, b.a aVar) {
        byte b2;
        if (aVar.f12397f) {
            return;
        }
        if (i2 < 0) {
            aVar.f12397f = true;
        }
        int i3 = 0;
        while (i3 < i2) {
            byte[] bArrG = g(this.i, aVar);
            int i4 = i + 1;
            byte b3 = bArr[i];
            if (b3 == this.f12387a) {
                aVar.f12397f = true;
                break;
            }
            if (b3 >= 0) {
                byte[] bArr2 = n;
                if (b3 < bArr2.length && (b2 = bArr2[b3]) >= 0) {
                    int i5 = (aVar.h + 1) % 4;
                    aVar.h = i5;
                    int i6 = (aVar.f12392a << 6) + b2;
                    aVar.f12392a = i6;
                    if (i5 == 0) {
                        int i7 = aVar.f12395d;
                        int i8 = i7 + 1;
                        aVar.f12395d = i8;
                        bArrG[i7] = (byte) ((i6 >> 16) & 255);
                        int i9 = i8 + 1;
                        aVar.f12395d = i9;
                        bArrG[i8] = (byte) ((i6 >> 8) & 255);
                        aVar.f12395d = i9 + 1;
                        bArrG[i9] = (byte) (i6 & 255);
                    }
                }
            }
            i3++;
            i = i4;
        }
        if (!aVar.f12397f || aVar.h == 0) {
            return;
        }
        byte[] bArrG2 = g(this.i, aVar);
        int i10 = aVar.h;
        if (i10 != 1) {
            if (i10 == 2) {
                int i11 = aVar.f12392a >> 4;
                aVar.f12392a = i11;
                int i12 = aVar.f12395d;
                aVar.f12395d = i12 + 1;
                bArrG2[i12] = (byte) (i11 & 255);
                return;
            }
            if (i10 != 3) {
                throw new IllegalStateException("Impossible modulus " + aVar.h);
            }
            int i13 = aVar.f12392a >> 2;
            aVar.f12392a = i13;
            int i14 = aVar.f12395d;
            int i15 = i14 + 1;
            aVar.f12395d = i15;
            bArrG2[i14] = (byte) ((i13 >> 8) & 255);
            aVar.f12395d = i15 + 1;
            bArrG2[i15] = (byte) (i13 & 255);
        }
    }

    @Override // org.apache.commons.codec.b.b
    void e(byte[] bArr, int i, int i2, b.a aVar) {
        if (aVar.f12397f) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                byte[] bArrG = g(this.j, aVar);
                int i4 = (aVar.h + 1) % 3;
                aVar.h = i4;
                int i5 = i + 1;
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                int i7 = (aVar.f12392a << 8) + i6;
                aVar.f12392a = i7;
                if (i4 == 0) {
                    int i8 = aVar.f12395d;
                    int i9 = i8 + 1;
                    aVar.f12395d = i9;
                    byte[] bArr2 = this.f12386f;
                    bArrG[i8] = bArr2[(i7 >> 18) & 63];
                    int i10 = i9 + 1;
                    aVar.f12395d = i10;
                    bArrG[i9] = bArr2[(i7 >> 12) & 63];
                    int i11 = i10 + 1;
                    aVar.f12395d = i11;
                    bArrG[i10] = bArr2[(i7 >> 6) & 63];
                    int i12 = i11 + 1;
                    aVar.f12395d = i12;
                    bArrG[i11] = bArr2[i7 & 63];
                    int i13 = aVar.g + 4;
                    aVar.g = i13;
                    int i14 = this.f12390d;
                    if (i14 > 0 && i14 <= i13) {
                        byte[] bArr3 = this.h;
                        System.arraycopy(bArr3, 0, bArrG, i12, bArr3.length);
                        aVar.f12395d += this.h.length;
                        aVar.g = 0;
                    }
                }
                i3++;
                i = i5;
            }
            return;
        }
        aVar.f12397f = true;
        if (aVar.h == 0 && this.f12390d == 0) {
            return;
        }
        byte[] bArrG2 = g(this.j, aVar);
        int i15 = aVar.f12395d;
        int i16 = aVar.h;
        if (i16 != 0) {
            if (i16 == 1) {
                int i17 = i15 + 1;
                aVar.f12395d = i17;
                byte[] bArr4 = this.f12386f;
                int i18 = aVar.f12392a;
                bArrG2[i15] = bArr4[(i18 >> 2) & 63];
                int i19 = i17 + 1;
                aVar.f12395d = i19;
                bArrG2[i17] = bArr4[(i18 << 4) & 63];
                if (bArr4 == l) {
                    int i20 = i19 + 1;
                    aVar.f12395d = i20;
                    byte b2 = this.f12387a;
                    bArrG2[i19] = b2;
                    aVar.f12395d = i20 + 1;
                    bArrG2[i20] = b2;
                }
            } else {
                if (i16 != 2) {
                    throw new IllegalStateException("Impossible modulus " + aVar.h);
                }
                int i21 = i15 + 1;
                aVar.f12395d = i21;
                byte[] bArr5 = this.f12386f;
                int i22 = aVar.f12392a;
                bArrG2[i15] = bArr5[(i22 >> 10) & 63];
                int i23 = i21 + 1;
                aVar.f12395d = i23;
                bArrG2[i21] = bArr5[(i22 >> 4) & 63];
                int i24 = i23 + 1;
                aVar.f12395d = i24;
                bArrG2[i23] = bArr5[(i22 << 2) & 63];
                if (bArr5 == l) {
                    aVar.f12395d = i24 + 1;
                    bArrG2[i24] = this.f12387a;
                }
            }
        }
        int i25 = aVar.g;
        int i26 = aVar.f12395d;
        int i27 = i25 + (i26 - i15);
        aVar.g = i27;
        if (this.f12390d <= 0 || i27 <= 0) {
            return;
        }
        byte[] bArr6 = this.h;
        System.arraycopy(bArr6, 0, bArrG2, i26, bArr6.length);
        aVar.f12395d += this.h.length;
    }

    @Override // org.apache.commons.codec.b.b
    protected boolean j(byte b2) {
        if (b2 >= 0) {
            byte[] bArr = this.g;
            if (b2 < bArr.length && bArr[b2] != -1) {
                return true;
            }
        }
        return false;
    }

    public a(boolean z) {
        this(76, k, z);
    }

    public a(int i) {
        this(i, k);
    }

    public a(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public a(int i, byte[] bArr, boolean z) {
        super(3, 4, i, bArr == null ? 0 : bArr.length);
        this.g = n;
        if (bArr != null) {
            if (b(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + c.b(bArr) + "]");
            }
            if (i > 0) {
                this.j = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.h = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.j = 4;
                this.h = null;
            }
        } else {
            this.j = 4;
            this.h = null;
        }
        this.i = this.j - 1;
        this.f12386f = z ? m : l;
    }
}
