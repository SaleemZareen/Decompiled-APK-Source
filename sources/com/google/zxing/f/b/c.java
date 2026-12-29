package com.google.zxing.f.b;

import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9899a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(com.google.zxing.g.a aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int i3 = aVar.i() / i;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                i5 |= aVar.h((i4 * i) + i6) ? 1 << ((i - i6) - 1) : 0;
            }
            iArr[i4] = i5;
        }
        return iArr;
    }

    private static void b(com.google.zxing.g.b bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.i(i5, i4);
                    bVar.i(i5, i6);
                    bVar.i(i4, i5);
                    bVar.i(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.i(i7, i7);
        int i8 = i7 + 1;
        bVar.i(i8, i7);
        bVar.i(i7, i8);
        int i9 = i + i2;
        bVar.i(i9, i7);
        bVar.i(i9, i8);
        bVar.i(i9, i9 - 1);
    }

    private static void c(com.google.zxing.g.b bVar, boolean z, int i, com.google.zxing.g.a aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.h(i3)) {
                    bVar.i(i4, i2 - 5);
                }
                if (aVar.h(i3 + 7)) {
                    bVar.i(i2 + 5, i4);
                }
                if (aVar.h(20 - i3)) {
                    bVar.i(i4, i2 + 5);
                }
                if (aVar.h(27 - i3)) {
                    bVar.i(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.h(i3)) {
                bVar.i(i5, i2 - 7);
            }
            if (aVar.h(i3 + 10)) {
                bVar.i(i2 + 7, i5);
            }
            if (aVar.h(29 - i3)) {
                bVar.i(i5, i2 + 7);
            }
            if (aVar.h(39 - i3)) {
                bVar.i(i2 - 7, i5);
            }
            i3++;
        }
    }

    public static a d(byte[] bArr, int i, int i2) {
        com.google.zxing.g.a aVarH;
        int i3;
        boolean z;
        int iAbs;
        int i4;
        int i5;
        com.google.zxing.g.a aVarA = new d(bArr).a();
        int i6 = ((aVarA.i() * i) / 100) + 11;
        int i7 = aVarA.i() + i6;
        int i8 = 0;
        int i9 = 1;
        if (i2 != 0) {
            z = i2 < 0;
            iAbs = Math.abs(i2);
            if (iAbs > (z ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
            i4 = i(iAbs, z);
            i3 = f9899a[iAbs];
            int i10 = i4 - (i4 % i3);
            aVarH = h(aVarA, i3);
            if (aVarH.i() + i6 > i10) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z && aVarH.i() > (i3 << 6)) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
        } else {
            com.google.zxing.g.a aVarH2 = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z2 = i11 <= 3;
                int i13 = z2 ? i11 + 1 : i11;
                int i14 = i(i13, z2);
                if (i7 <= i14) {
                    if (aVarH2 == null || i12 != f9899a[i13]) {
                        int i15 = f9899a[i13];
                        i12 = i15;
                        aVarH2 = h(aVarA, i15);
                    }
                    int i16 = i14 - (i14 % i12);
                    if ((!z2 || aVarH2.i() <= (i12 << 6)) && aVarH2.i() + i6 <= i16) {
                        aVarH = aVarH2;
                        i3 = i12;
                        z = z2;
                        iAbs = i13;
                        i4 = i14;
                        break;
                    }
                }
                i11++;
                i8 = 0;
                i9 = 1;
            }
        }
        com.google.zxing.g.a aVarE = e(aVarH, i4, i3);
        int i17 = aVarH.i() / i3;
        com.google.zxing.g.a aVarF = f(z, iAbs, i17);
        int i18 = (z ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i18];
        int i19 = 2;
        if (z) {
            for (int i20 = 0; i20 < i18; i20++) {
                iArr[i20] = i20;
            }
            i5 = i18;
        } else {
            int i21 = i18 / 2;
            i5 = i18 + 1 + (((i21 - 1) / 15) * 2);
            int i22 = i5 / 2;
            for (int i23 = 0; i23 < i21; i23++) {
                int i24 = (i23 / 15) + i23;
                iArr[(i21 - i23) - i9] = (i22 - i24) - 1;
                iArr[i21 + i23] = i24 + i22 + i9;
            }
        }
        com.google.zxing.g.b bVar = new com.google.zxing.g.b(i5);
        int i25 = 0;
        int i26 = 0;
        while (i25 < iAbs) {
            int i27 = ((iAbs - i25) << i19) + (z ? 9 : 12);
            int i28 = 0;
            while (i28 < i27) {
                int i29 = i28 << 1;
                while (i8 < i19) {
                    if (aVarE.h(i26 + i29 + i8)) {
                        int i30 = i25 << 1;
                        bVar.i(iArr[i30 + i8], iArr[i30 + i28]);
                    }
                    if (aVarE.h((i27 << 1) + i26 + i29 + i8)) {
                        int i31 = i25 << 1;
                        bVar.i(iArr[i31 + i28], iArr[((i18 - 1) - i31) - i8]);
                    }
                    if (aVarE.h((i27 << 2) + i26 + i29 + i8)) {
                        int i32 = (i18 - 1) - (i25 << 1);
                        bVar.i(iArr[i32 - i8], iArr[i32 - i28]);
                    }
                    if (aVarE.h((i27 * 6) + i26 + i29 + i8)) {
                        int i33 = i25 << 1;
                        bVar.i(iArr[((i18 - 1) - i33) - i28], iArr[i33 + i8]);
                    }
                    i8++;
                    i19 = 2;
                }
                i28++;
                i8 = 0;
                i19 = 2;
            }
            i26 += i27 << 3;
            i25++;
            i8 = 0;
            i19 = 2;
        }
        c(bVar, z, i5, aVarF);
        if (z) {
            b(bVar, i5 / 2, 5);
        } else {
            int i34 = i5 / 2;
            b(bVar, i34, 7);
            int i35 = 0;
            int i36 = 0;
            while (i36 < (i18 / 2) - 1) {
                for (int i37 = i34 & 1; i37 < i5; i37 += 2) {
                    int i38 = i34 - i35;
                    bVar.i(i38, i37);
                    int i39 = i34 + i35;
                    bVar.i(i39, i37);
                    bVar.i(i37, i38);
                    bVar.i(i37, i39);
                }
                i36 += 15;
                i35 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z);
        aVar.f(i5);
        aVar.d(iAbs);
        aVar.b(i17);
        aVar.e(bVar);
        return aVar;
    }

    private static com.google.zxing.g.a e(com.google.zxing.g.a aVar, int i, int i2) {
        int i3 = aVar.i() / i2;
        com.google.zxing.common.reedsolomon.c cVar = new com.google.zxing.common.reedsolomon.c(g(i2));
        int i4 = i / i2;
        int[] iArrA = a(aVar, i2, i4);
        cVar.b(iArrA, i4 - i3);
        com.google.zxing.g.a aVar2 = new com.google.zxing.g.a();
        aVar2.d(0, i % i2);
        for (int i5 : iArrA) {
            aVar2.d(i5, i2);
        }
        return aVar2;
    }

    static com.google.zxing.g.a f(boolean z, int i, int i2) {
        com.google.zxing.g.a aVar = new com.google.zxing.g.a();
        if (z) {
            aVar.d(i - 1, 2);
            aVar.d(i2 - 1, 6);
            return e(aVar, 28, 4);
        }
        aVar.d(i - 1, 5);
        aVar.d(i2 - 1, 11);
        return e(aVar, 40, 4);
    }

    private static com.google.zxing.common.reedsolomon.a g(int i) {
        if (i == 4) {
            return com.google.zxing.common.reedsolomon.a.j;
        }
        if (i == 6) {
            return com.google.zxing.common.reedsolomon.a.i;
        }
        if (i == 8) {
            return com.google.zxing.common.reedsolomon.a.l;
        }
        if (i == 10) {
            return com.google.zxing.common.reedsolomon.a.h;
        }
        if (i == 12) {
            return com.google.zxing.common.reedsolomon.a.g;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    static com.google.zxing.g.a h(com.google.zxing.g.a aVar, int i) {
        com.google.zxing.g.a aVar2 = new com.google.zxing.g.a();
        int i2 = aVar.i();
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || aVar.h(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                aVar2.d(i8, i);
            } else {
                if (i8 == 0) {
                    aVar2.d(i5 | 1, i);
                } else {
                    aVar2.d(i5, i);
                }
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return aVar2;
    }

    private static int i(int i, boolean z) {
        return ((z ? 88 : R.styleable.AppCompatTheme_tooltipForegroundColor) + (i << 4)) * i;
    }
}
