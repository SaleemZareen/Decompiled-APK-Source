package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class v {
    static int a(int i, byte[] bArr, int i2, int i3, w wVar) throws zzco {
        if ((i >>> 3) == 0) {
            throw zzco.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return g(bArr, i2, wVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return e(bArr, i2, wVar) + wVar.f5516a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzco.b();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = e(bArr, i2, wVar);
            i6 = wVar.f5516a;
            if (i6 == i5) {
                break;
            }
            i2 = a(i6, bArr, i2, i3, wVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzco.d();
        }
        return i2;
    }

    static int b(int i, byte[] bArr, int i2, int i3, j1<?> j1Var, w wVar) {
        f1 f1Var = (f1) j1Var;
        int iE = e(bArr, i2, wVar);
        while (true) {
            f1Var.c(wVar.f5516a);
            if (iE >= i3) {
                break;
            }
            int iE2 = e(bArr, iE, wVar);
            if (i != wVar.f5516a) {
                break;
            }
            iE = e(bArr, iE2, wVar);
        }
        return iE;
    }

    static int c(int i, byte[] bArr, int i2, int i3, s3 s3Var, w wVar) throws IOException {
        if ((i >>> 3) == 0) {
            throw zzco.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iG = g(bArr, i2, wVar);
            s3Var.e(i, Long.valueOf(wVar.f5517b));
            return iG;
        }
        if (i4 == 1) {
            s3Var.e(i, Long.valueOf(k(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iE = e(bArr, i2, wVar);
            int i5 = wVar.f5516a;
            s3Var.e(i, i5 == 0 ? a0.g : a0.n(bArr, iE, i5));
            return iE + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzco.b();
            }
            s3Var.e(i, Integer.valueOf(h(bArr, i2)));
            return i2 + 4;
        }
        s3 s3VarI = s3.i();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iE2 = e(bArr, i2, wVar);
            int i8 = wVar.f5516a;
            i7 = i8;
            if (i8 == i6) {
                i2 = iE2;
                break;
            }
            int iC = c(i7, bArr, iE2, i3, s3VarI, wVar);
            i7 = i8;
            i2 = iC;
        }
        if (i2 > i3 || i7 != i6) {
            throw zzco.d();
        }
        s3Var.e(i, s3VarI);
        return i2;
    }

    static int d(int i, byte[] bArr, int i2, w wVar) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            int i7 = i5 | ((b2 & 127) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i3 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & 127) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i4 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & 127) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i3 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & 127) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                wVar.f5516a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            wVar.f5516a = i7 | i3;
            return i8;
        }
        i4 = b2 << 7;
        wVar.f5516a = i5 | i4;
        return i6;
    }

    static int e(byte[] bArr, int i, w wVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return d(b2, bArr, i2, wVar);
        }
        wVar.f5516a = b2;
        return i2;
    }

    static int f(byte[] bArr, int i, j1<?> j1Var, w wVar) throws IOException {
        f1 f1Var = (f1) j1Var;
        int iE = e(bArr, i, wVar);
        int i2 = wVar.f5516a + iE;
        while (iE < i2) {
            iE = e(bArr, iE, wVar);
            f1Var.c(wVar.f5516a);
        }
        if (iE == i2) {
            return iE;
        }
        throw zzco.a();
    }

    static int g(byte[] bArr, int i, w wVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            wVar.f5517b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        wVar.f5517b = j2;
        return i3;
    }

    static int h(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int i(byte[] bArr, int i, w wVar) {
        int iE = e(bArr, i, wVar);
        int i2 = wVar.f5516a;
        if (i2 == 0) {
            wVar.f5518c = BuildConfig.FLAVOR;
            return iE;
        }
        wVar.f5518c = new String(bArr, iE, i2, g1.f5426a);
        return iE + i2;
    }

    static int j(byte[] bArr, int i, w wVar) throws IOException {
        int iE = e(bArr, i, wVar);
        int i2 = wVar.f5516a;
        if (i2 == 0) {
            wVar.f5518c = BuildConfig.FLAVOR;
            return iE;
        }
        int i3 = iE + i2;
        if (!a4.i(bArr, iE, i3)) {
            throw zzco.e();
        }
        wVar.f5518c = new String(bArr, iE, i2, g1.f5426a);
        return i3;
    }

    static long k(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static double l(byte[] bArr, int i) {
        return Double.longBitsToDouble(k(bArr, i));
    }

    static int m(byte[] bArr, int i, w wVar) {
        int iE = e(bArr, i, wVar);
        int i2 = wVar.f5516a;
        if (i2 == 0) {
            wVar.f5518c = a0.g;
            return iE;
        }
        wVar.f5518c = a0.n(bArr, iE, i2);
        return iE + i2;
    }

    static float n(byte[] bArr, int i) {
        return Float.intBitsToFloat(h(bArr, i));
    }
}
