package com.google.zxing.f;

import com.google.zxing.e;
import com.google.zxing.f.b.c;
import com.google.zxing.g.b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {
    private static b b(String str, com.google.zxing.a aVar, int i, int i2, Charset charset, int i3, int i4) {
        if (aVar == com.google.zxing.a.AZTEC) {
            return c(c.d(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(aVar)));
    }

    private static b c(com.google.zxing.f.b.a aVar, int i, int i2) {
        b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iH = bVarA.h();
        int iG = bVarA.g();
        int iMax = Math.max(i, iH);
        int iMax2 = Math.max(i2, iG);
        int iMin = Math.min(iMax / iH, iMax2 / iG);
        int i3 = (iMax - (iH * iMin)) / 2;
        int i4 = (iMax2 - (iG * iMin)) / 2;
        b bVar = new b(iMax, iMax2);
        int i5 = 0;
        while (i5 < iG) {
            int i6 = i3;
            int i7 = 0;
            while (i7 < iH) {
                if (bVarA.e(i7, i5)) {
                    bVar.k(i6, i4, iMin, iMin);
                }
                i7++;
                i6 += iMin;
            }
            i5++;
            i4 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i, int i2, Map<com.google.zxing.c, ?> map) {
        Charset charset;
        int i3;
        int i4;
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        if (map != null) {
            com.google.zxing.c cVar = com.google.zxing.c.CHARACTER_SET;
            if (map.containsKey(cVar)) {
                charsetForName = Charset.forName(map.get(cVar).toString());
            }
            com.google.zxing.c cVar2 = com.google.zxing.c.ERROR_CORRECTION;
            int i5 = map.containsKey(cVar2) ? Integer.parseInt(map.get(cVar2).toString()) : 33;
            com.google.zxing.c cVar3 = com.google.zxing.c.AZTEC_LAYERS;
            if (map.containsKey(cVar3)) {
                charset = charsetForName;
                i3 = i5;
                i4 = Integer.parseInt(map.get(cVar3).toString());
            } else {
                charset = charsetForName;
                i3 = i5;
            }
            return b(str, aVar, i, i2, charset, i3, i4);
        }
        charset = charsetForName;
        i3 = 33;
        i4 = 0;
        return b(str, aVar, i, i2, charset, i3, i4);
    }
}
