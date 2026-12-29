package com.fasterxml.jackson.core.io;

/* JADX INFO: compiled from: NumberOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4267a = 1000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4268b = 1000000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f4269c = 1000000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f4270d = -2147483648L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f4271e = 2147483647L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f4272f = String.valueOf(Integer.MIN_VALUE);
    static final String g = String.valueOf(Long.MIN_VALUE);
    private static final int[] h = new int[com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS];

    static {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                int i4 = 0;
                while (i4 < 10) {
                    h[i] = ((i2 + 48) << 16) | ((i3 + 48) << 8) | (i4 + 48);
                    i4++;
                    i++;
                }
            }
        }
    }

    private static int a(int i, byte[] bArr, int i2) {
        int i3 = h[i];
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) i3;
        return i6;
    }

    private static int b(int i, char[] cArr, int i2) {
        int i3 = h[i];
        int i4 = i2 + 1;
        cArr[i2] = (char) (i3 >> 16);
        int i5 = i4 + 1;
        cArr[i4] = (char) ((i3 >> 8) & 127);
        int i6 = i5 + 1;
        cArr[i5] = (char) (i3 & 127);
        return i6;
    }

    private static int c(int i, byte[] bArr, int i2) {
        int i3 = h[i];
        if (i > 9) {
            if (i > 99) {
                bArr[i2] = (byte) (i3 >> 16);
                i2++;
            }
            bArr[i2] = (byte) (i3 >> 8);
            i2++;
        }
        int i4 = i2 + 1;
        bArr[i2] = (byte) i3;
        return i4;
    }

    private static int d(int i, char[] cArr, int i2) {
        int i3 = h[i];
        if (i > 9) {
            if (i > 99) {
                cArr[i2] = (char) (i3 >> 16);
                i2++;
            }
            cArr[i2] = (char) ((i3 >> 8) & 127);
            i2++;
        }
        int i4 = i2 + 1;
        cArr[i2] = (char) (i3 & 127);
        return i4;
    }

    private static int e(int i, byte[] bArr, int i2) {
        int i3 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i4 = i - (i3 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int i5 = i3 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i6 = i3 - (i5 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int[] iArr = h;
        int i7 = iArr[i5];
        int i8 = i2 + 1;
        bArr[i2] = (byte) (i7 >> 16);
        int i9 = i8 + 1;
        bArr[i8] = (byte) (i7 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) i7;
        int i11 = iArr[i6];
        int i12 = i10 + 1;
        bArr[i10] = (byte) (i11 >> 16);
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i11 >> 8);
        int i14 = i13 + 1;
        bArr[i13] = (byte) i11;
        int i15 = iArr[i4];
        int i16 = i14 + 1;
        bArr[i14] = (byte) (i15 >> 16);
        int i17 = i16 + 1;
        bArr[i16] = (byte) (i15 >> 8);
        int i18 = i17 + 1;
        bArr[i17] = (byte) i15;
        return i18;
    }

    private static int f(int i, char[] cArr, int i2) {
        int i3 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i4 = i - (i3 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int i5 = i3 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int[] iArr = h;
        int i6 = iArr[i5];
        int i7 = i2 + 1;
        cArr[i2] = (char) (i6 >> 16);
        int i8 = i7 + 1;
        cArr[i7] = (char) ((i6 >> 8) & 127);
        int i9 = i8 + 1;
        cArr[i8] = (char) (i6 & 127);
        int i10 = iArr[i3 - (i5 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS)];
        int i11 = i9 + 1;
        cArr[i9] = (char) (i10 >> 16);
        int i12 = i11 + 1;
        cArr[i11] = (char) ((i10 >> 8) & 127);
        int i13 = i12 + 1;
        cArr[i12] = (char) (i10 & 127);
        int i14 = iArr[i4];
        int i15 = i13 + 1;
        cArr[i13] = (char) (i14 >> 16);
        int i16 = i15 + 1;
        cArr[i15] = (char) ((i14 >> 8) & 127);
        int i17 = i16 + 1;
        cArr[i16] = (char) (i14 & 127);
        return i17;
    }

    private static int g(byte[] bArr, int i) {
        int length = f4272f.length();
        int i2 = 0;
        while (i2 < length) {
            bArr[i] = (byte) f4272f.charAt(i2);
            i2++;
            i++;
        }
        return i;
    }

    private static int h(char[] cArr, int i) {
        String str = f4272f;
        int length = str.length();
        str.getChars(0, length, cArr, i);
        return i + length;
    }

    private static int i(byte[] bArr, int i) {
        int length = g.length();
        int i2 = 0;
        while (i2 < length) {
            bArr[i] = (byte) g.charAt(i2);
            i2++;
            i++;
        }
        return i;
    }

    private static int j(char[] cArr, int i) {
        String str = g;
        int length = str.length();
        str.getChars(0, length, cArr, i);
        return i + length;
    }

    private static int k(int i, byte[] bArr, int i2) {
        if (i < f4267a) {
            if (i < 1000) {
                return c(i, bArr, i2);
            }
            int i3 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            return m(bArr, i2, i3, i - (i3 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS));
        }
        int i4 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i5 = i - (i4 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int i6 = i4 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i7 = i4 - (i6 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int iC = c(i6, bArr, i2);
        int[] iArr = h;
        int i8 = iArr[i7];
        int i9 = iC + 1;
        bArr[iC] = (byte) (i8 >> 16);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >> 8);
        int i11 = i10 + 1;
        bArr[i10] = (byte) i8;
        int i12 = iArr[i5];
        int i13 = i11 + 1;
        bArr[i11] = (byte) (i12 >> 16);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (i12 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) i12;
        return i15;
    }

    private static int l(int i, char[] cArr, int i2) {
        if (i < f4267a) {
            if (i < 1000) {
                return d(i, cArr, i2);
            }
            int i3 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            return n(cArr, i2, i3, i - (i3 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS));
        }
        int i4 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i5 = i - (i4 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int i6 = i4 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int i7 = i4 - (i6 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        int iD = d(i6, cArr, i2);
        int[] iArr = h;
        int i8 = iArr[i7];
        int i9 = iD + 1;
        cArr[iD] = (char) (i8 >> 16);
        int i10 = i9 + 1;
        cArr[i9] = (char) ((i8 >> 8) & 127);
        int i11 = i10 + 1;
        cArr[i10] = (char) (i8 & 127);
        int i12 = iArr[i5];
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 >> 16);
        int i14 = i13 + 1;
        cArr[i13] = (char) ((i12 >> 8) & 127);
        int i15 = i14 + 1;
        cArr[i14] = (char) (i12 & 127);
        return i15;
    }

    private static int m(byte[] bArr, int i, int i2, int i3) {
        int[] iArr = h;
        int i4 = iArr[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                bArr[i] = (byte) (i4 >> 16);
                i++;
            }
            bArr[i] = (byte) (i4 >> 8);
            i++;
        }
        int i5 = i + 1;
        bArr[i] = (byte) i4;
        int i6 = iArr[i3];
        int i7 = i5 + 1;
        bArr[i5] = (byte) (i6 >> 16);
        int i8 = i7 + 1;
        bArr[i7] = (byte) (i6 >> 8);
        int i9 = i8 + 1;
        bArr[i8] = (byte) i6;
        return i9;
    }

    private static int n(char[] cArr, int i, int i2, int i3) {
        int[] iArr = h;
        int i4 = iArr[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                cArr[i] = (char) (i4 >> 16);
                i++;
            }
            cArr[i] = (char) ((i4 >> 8) & 127);
            i++;
        }
        int i5 = i + 1;
        cArr[i] = (char) (i4 & 127);
        int i6 = iArr[i3];
        int i7 = i5 + 1;
        cArr[i5] = (char) (i6 >> 16);
        int i8 = i7 + 1;
        cArr[i7] = (char) ((i6 >> 8) & 127);
        int i9 = i8 + 1;
        cArr[i8] = (char) (i6 & 127);
        return i9;
    }

    public static int o(int i, byte[] bArr, int i2) {
        int i3;
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                return g(bArr, i2);
            }
            bArr[i2] = 45;
            i = -i;
            i2++;
        }
        if (i < f4267a) {
            if (i >= 1000) {
                int i4 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
                return a(i - (i4 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS), bArr, c(i4, bArr, i2));
            }
            if (i >= 10) {
                return c(i, bArr, i2);
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i + 48);
            return i5;
        }
        int i6 = f4268b;
        if (i < i6) {
            int i7 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            int i8 = i - (i7 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
            int i9 = i7 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            return a(i8, bArr, a(i7 - (i9 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS), bArr, c(i9, bArr, i2)));
        }
        int i10 = i - i6;
        if (i10 >= i6) {
            i10 -= i6;
            i3 = i2 + 1;
            bArr[i2] = 50;
        } else {
            i3 = i2 + 1;
            bArr[i2] = 49;
        }
        return e(i10, bArr, i3);
    }

    public static int p(int i, char[] cArr, int i2) {
        int i3;
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                return h(cArr, i2);
            }
            cArr[i2] = '-';
            i = -i;
            i2++;
        }
        if (i < f4267a) {
            if (i >= 1000) {
                int i4 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
                return b(i - (i4 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS), cArr, d(i4, cArr, i2));
            }
            if (i >= 10) {
                return d(i, cArr, i2);
            }
            cArr[i2] = (char) (i + 48);
            return i2 + 1;
        }
        int i5 = f4268b;
        if (i < i5) {
            int i6 = i / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            int i7 = i - (i6 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
            int i8 = i6 / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
            return b(i7, cArr, b(i6 - (i8 * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS), cArr, d(i8, cArr, i2)));
        }
        int i9 = i - i5;
        if (i9 >= i5) {
            i9 -= i5;
            i3 = i2 + 1;
            cArr[i2] = '2';
        } else {
            i3 = i2 + 1;
            cArr[i2] = '1';
        }
        return f(i9, cArr, i3);
    }

    public static int q(long j, byte[] bArr, int i) {
        int iE;
        if (j < 0) {
            if (j > f4270d) {
                return o((int) j, bArr, i);
            }
            if (j == Long.MIN_VALUE) {
                return i(bArr, i);
            }
            bArr[i] = 45;
            j = -j;
            i++;
        } else if (j <= f4271e) {
            return o((int) j, bArr, i);
        }
        long j2 = f4269c;
        long j3 = j / j2;
        long j4 = j - (j3 * j2);
        if (j3 < j2) {
            iE = k((int) j3, bArr, i);
        } else {
            long j5 = j3 / j2;
            int iC = c((int) j5, bArr, i);
            iE = e((int) (j3 - (j2 * j5)), bArr, iC);
        }
        return e((int) j4, bArr, iE);
    }

    public static int r(long j, char[] cArr, int i) {
        int iF;
        if (j < 0) {
            if (j > f4270d) {
                return p((int) j, cArr, i);
            }
            if (j == Long.MIN_VALUE) {
                return j(cArr, i);
            }
            cArr[i] = '-';
            j = -j;
            i++;
        } else if (j <= f4271e) {
            return p((int) j, cArr, i);
        }
        long j2 = f4269c;
        long j3 = j / j2;
        long j4 = j - (j3 * j2);
        if (j3 < j2) {
            iF = l((int) j3, cArr, i);
        } else {
            long j5 = j3 / j2;
            int iD = d((int) j5, cArr, i);
            iF = f((int) (j3 - (j2 * j5)), cArr, iD);
        }
        return f((int) j4, cArr, iF);
    }
}
