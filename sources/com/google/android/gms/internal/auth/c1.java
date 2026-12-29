package com.google.android.gms.internal.auth;

import java.io.IOException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class c1 {
    static int a(byte[] bArr, int i, b1 b1Var) throws zzfa {
        int iJ = j(bArr, i, b1Var);
        int i2 = b1Var.f5242a;
        if (i2 < 0) {
            throw zzfa.c();
        }
        if (i2 > bArr.length - iJ) {
            throw zzfa.f();
        }
        if (i2 == 0) {
            b1Var.f5244c = l1.g;
            return iJ;
        }
        b1Var.f5244c = l1.q(bArr, iJ, i2);
        return iJ + i2;
    }

    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(m3 m3Var, byte[] bArr, int i, int i2, int i3, b1 b1Var) throws IOException {
        d3 d3Var = (d3) m3Var;
        Object objZzd = d3Var.zzd();
        int iP = d3Var.p(objZzd, bArr, i, i2, i3, b1Var);
        d3Var.a(objZzd);
        b1Var.f5244c = objZzd;
        return iP;
    }

    static int d(m3 m3Var, byte[] bArr, int i, int i2, b1 b1Var) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, b1Var);
            i3 = b1Var.f5242a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzfa.f();
        }
        Object objZzd = m3Var.zzd();
        int i5 = i3 + i4;
        m3Var.c(objZzd, bArr, i4, i5, b1Var);
        m3Var.a(objZzd);
        b1Var.f5244c = objZzd;
        return i5;
    }

    static int e(m3 m3Var, int i, byte[] bArr, int i2, int i3, e2 e2Var, b1 b1Var) throws IOException {
        int iD = d(m3Var, bArr, i2, i3, b1Var);
        e2Var.add(b1Var.f5244c);
        while (iD < i3) {
            int iJ = j(bArr, iD, b1Var);
            if (i != b1Var.f5242a) {
                break;
            }
            iD = d(m3Var, bArr, iJ, i3, b1Var);
            e2Var.add(b1Var.f5244c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i, e2 e2Var, b1 b1Var) throws IOException {
        c2 c2Var = (c2) e2Var;
        int iJ = j(bArr, i, b1Var);
        int i2 = b1Var.f5242a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, b1Var);
            c2Var.c(b1Var.f5242a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw zzfa.f();
    }

    static int g(byte[] bArr, int i, b1 b1Var) throws zzfa {
        int iJ = j(bArr, i, b1Var);
        int i2 = b1Var.f5242a;
        if (i2 < 0) {
            throw zzfa.c();
        }
        if (i2 == 0) {
            b1Var.f5244c = BuildConfig.FLAVOR;
            return iJ;
        }
        b1Var.f5244c = new String(bArr, iJ, i2, f2.f5258a);
        return iJ + i2;
    }

    static int h(byte[] bArr, int i, b1 b1Var) throws zzfa {
        int iJ = j(bArr, i, b1Var);
        int i2 = b1Var.f5242a;
        if (i2 < 0) {
            throw zzfa.c();
        }
        if (i2 == 0) {
            b1Var.f5244c = BuildConfig.FLAVOR;
            return iJ;
        }
        b1Var.f5244c = r4.b(bArr, iJ, i2);
        return iJ + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, d4 d4Var, b1 b1Var) throws zzfa {
        if ((i >>> 3) == 0) {
            throw zzfa.a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, b1Var);
            d4Var.f(i, Long.valueOf(b1Var.f5243b));
            return iM;
        }
        if (i4 == 1) {
            d4Var.f(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, b1Var);
            int i5 = b1Var.f5242a;
            if (i5 < 0) {
                throw zzfa.c();
            }
            if (i5 > bArr.length - iJ) {
                throw zzfa.f();
            }
            if (i5 == 0) {
                d4Var.f(i, l1.g);
            } else {
                d4Var.f(i, l1.q(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzfa.a();
            }
            d4Var.f(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        d4 d4VarC = d4.c();
        int i7 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, b1Var);
            int i8 = b1Var.f5242a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iJ2;
                break;
            }
            i7 = i8;
            i2 = i(i8, bArr, iJ2, i3, d4VarC, b1Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzfa.d();
        }
        d4Var.f(i, d4VarC);
        return i2;
    }

    static int j(byte[] bArr, int i, b1 b1Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return k(b2, bArr, i2, b1Var);
        }
        b1Var.f5242a = b2;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, b1 b1Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            b1Var.f5242a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            b1Var.f5242a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            b1Var.f5242a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            b1Var.f5242a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                b1Var.f5242a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, e2 e2Var, b1 b1Var) {
        c2 c2Var = (c2) e2Var;
        int iJ = j(bArr, i2, b1Var);
        c2Var.c(b1Var.f5242a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, b1Var);
            if (i != b1Var.f5242a) {
                break;
            }
            iJ = j(bArr, iJ2, b1Var);
            c2Var.c(b1Var.f5242a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, b1 b1Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            b1Var.f5243b = j;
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
        b1Var.f5243b = j2;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }
}
