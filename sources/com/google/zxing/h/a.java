package com.google.zxing.h;

import com.google.zxing.c;
import com.google.zxing.e;
import com.google.zxing.g.b;
import com.google.zxing.h.b.i;
import com.google.zxing.h.b.j;
import com.google.zxing.h.b.k;
import com.google.zxing.h.b.l;
import java.util.Map;

/* JADX INFO: compiled from: DataMatrixWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {
    private static b b(com.google.zxing.k.c.b bVar, int i, int i2) {
        b bVar2;
        int iE = bVar.e();
        int iD = bVar.d();
        int iMax = Math.max(i, iE);
        int iMax2 = Math.max(i2, iD);
        int iMin = Math.min(iMax / iE, iMax2 / iD);
        int i3 = (iMax - (iE * iMin)) / 2;
        int i4 = (iMax2 - (iD * iMin)) / 2;
        if (i2 < iD || i < iE) {
            bVar2 = new b(iE, iD);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new b(i, i2);
        }
        bVar2.c();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = i3;
            int i7 = 0;
            while (i7 < iE) {
                if (bVar.b(i7, i5) == 1) {
                    bVar2.k(i6, i4, iMin, iMin);
                }
                i7++;
                i6 += iMin;
            }
            i5++;
            i4 += iMin;
        }
        return bVar2;
    }

    private static b c(com.google.zxing.h.b.e eVar, k kVar, int i, int i2) {
        int iH = kVar.h();
        int iG = kVar.g();
        com.google.zxing.k.c.b bVar = new com.google.zxing.k.c.b(kVar.j(), kVar.i());
        int i3 = 0;
        for (int i4 = 0; i4 < iG; i4++) {
            if (i4 % kVar.f9935e == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.j(); i6++) {
                    bVar.g(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < iH; i8++) {
                if (i8 % kVar.f9934d == 0) {
                    bVar.g(i7, i3, true);
                    i7++;
                }
                bVar.g(i7, i3, eVar.e(i8, i4));
                i7++;
                int i9 = kVar.f9934d;
                if (i8 % i9 == i9 - 1) {
                    bVar.g(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            int i10 = kVar.f9935e;
            if (i4 % i10 == i10 - 1) {
                int i11 = 0;
                for (int i12 = 0; i12 < kVar.j(); i12++) {
                    bVar.g(i11, i3, true);
                    i11++;
                }
                i3++;
            }
        }
        return b(bVar, i, i2);
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i, int i2, Map<c, ?> map) {
        com.google.zxing.b bVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(aVar)));
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        }
        l lVar = l.FORCE_NONE;
        com.google.zxing.b bVar2 = null;
        if (map != null) {
            l lVar2 = (l) map.get(c.DATA_MATRIX_SHAPE);
            if (lVar2 != null) {
                lVar = lVar2;
            }
            com.google.zxing.b bVar3 = (com.google.zxing.b) map.get(c.MIN_SIZE);
            if (bVar3 == null) {
                bVar3 = null;
            }
            bVar = (com.google.zxing.b) map.get(c.MAX_SIZE);
            if (bVar == null) {
                bVar = null;
            }
            bVar2 = bVar3;
        } else {
            bVar = null;
        }
        String strB = j.b(str, lVar, bVar2, bVar);
        k kVarL = k.l(strB.length(), lVar, bVar2, bVar, true);
        com.google.zxing.h.b.e eVar = new com.google.zxing.h.b.e(i.c(strB, kVarL), kVarL.h(), kVarL.g());
        eVar.h();
        return c(eVar, kVarL, i, i2);
    }
}
