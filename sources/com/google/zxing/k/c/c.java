package com.google.zxing.k.c;

import com.google.zxing.WriterException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9998a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: compiled from: Encoder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9999a;

        static {
            int[] iArr = new int[com.google.zxing.k.b.b.values().length];
            f9999a = iArr;
            try {
                iArr[com.google.zxing.k.b.b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9999a[com.google.zxing.k.b.b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9999a[com.google.zxing.k.b.b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9999a[com.google.zxing.k.b.b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, com.google.zxing.g.a aVar, String str2) throws WriterException {
        try {
            for (byte b2 : str.getBytes(str2)) {
                aVar.d(b2, 8);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new WriterException(e2);
        }
    }

    static void b(CharSequence charSequence, com.google.zxing.g.a aVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iP = p(charSequence.charAt(i));
            if (iP == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iP2 = p(charSequence.charAt(i2));
                if (iP2 == -1) {
                    throw new WriterException();
                }
                aVar.d((iP * 45) + iP2, 11);
                i += 2;
            } else {
                aVar.d(iP, 6);
                i = i2;
            }
        }
    }

    static void c(String str, com.google.zxing.k.b.b bVar, com.google.zxing.g.a aVar, String str2) throws WriterException {
        int i = a.f9999a[bVar.ordinal()];
        if (i == 1) {
            h(str, aVar);
            return;
        }
        if (i == 2) {
            b(str, aVar);
        } else if (i == 3) {
            a(str, aVar, str2);
        } else {
            if (i != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(bVar)));
            }
            e(str, aVar);
        }
    }

    private static void d(com.google.zxing.g.c cVar, com.google.zxing.g.a aVar) {
        aVar.d(com.google.zxing.k.b.b.ECI.a(), 4);
        aVar.d(cVar.g(), 8);
    }

    static void e(String str, com.google.zxing.g.a aVar) throws WriterException {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 >= 33088 && i3 <= 40956) {
                    i = i3 - i4;
                } else if (i3 < 57408 || i3 > 60351) {
                    i = -1;
                } else {
                    i4 = 49472;
                    i = i3 - i4;
                }
                if (i == -1) {
                    throw new WriterException("Invalid byte sequence");
                }
                aVar.d(((i >> 8) * 192) + (i & 255), 13);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new WriterException(e2);
        }
    }

    static void f(int i, com.google.zxing.k.b.c cVar, com.google.zxing.k.b.b bVar, com.google.zxing.g.a aVar) throws WriterException {
        int iG = bVar.g(cVar);
        int i2 = 1 << iG;
        if (i < i2) {
            aVar.d(i, iG);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    static void g(com.google.zxing.k.b.b bVar, com.google.zxing.g.a aVar) {
        aVar.d(bVar.a(), 4);
    }

    static void h(CharSequence charSequence, com.google.zxing.g.a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.d((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.d((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.d(iCharAt, 4);
                }
            }
        }
    }

    private static int i(com.google.zxing.k.b.b bVar, com.google.zxing.g.a aVar, com.google.zxing.g.a aVar2, com.google.zxing.k.b.c cVar) {
        return aVar.i() + bVar.g(cVar) + aVar2.i();
    }

    private static int j(b bVar) {
        return d.a(bVar) + d.c(bVar) + d.d(bVar) + d.e(bVar);
    }

    private static int k(com.google.zxing.g.a aVar, com.google.zxing.k.b.a aVar2, com.google.zxing.k.b.c cVar, b bVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.a(aVar, aVar2, cVar, i3, bVar);
            int iJ = j(bVar);
            if (iJ < i) {
                i2 = i3;
                i = iJ;
            }
        }
        return i2;
    }

    private static com.google.zxing.k.b.b l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && s(str)) {
            return com.google.zxing.k.b.b.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return com.google.zxing.k.b.b.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return com.google.zxing.k.b.b.ALPHANUMERIC;
        }
        return z2 ? com.google.zxing.k.b.b.NUMERIC : com.google.zxing.k.b.b.BYTE;
    }

    private static com.google.zxing.k.b.c m(int i, com.google.zxing.k.b.a aVar) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            com.google.zxing.k.b.c cVarE = com.google.zxing.k.b.c.e(i2);
            if (v(i, cVarE, aVar)) {
                return cVarE;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    public static f n(String str, com.google.zxing.k.b.a aVar, Map<com.google.zxing.c, ?> map) throws WriterException {
        com.google.zxing.k.b.c cVarT;
        com.google.zxing.g.c cVarA;
        boolean z = map != null && map.containsKey(com.google.zxing.c.CHARACTER_SET);
        String string = z ? map.get(com.google.zxing.c.CHARACTER_SET).toString() : "ISO-8859-1";
        com.google.zxing.k.b.b bVarL = l(str, string);
        com.google.zxing.g.a aVar2 = new com.google.zxing.g.a();
        com.google.zxing.k.b.b bVar = com.google.zxing.k.b.b.BYTE;
        if (bVarL == bVar && z && (cVarA = com.google.zxing.g.c.a(string)) != null) {
            d(cVarA, aVar2);
        }
        if ((map != null && map.containsKey(com.google.zxing.c.GS1_FORMAT)) && Boolean.valueOf(map.get(com.google.zxing.c.GS1_FORMAT).toString()).booleanValue()) {
            g(com.google.zxing.k.b.b.FNC1_FIRST_POSITION, aVar2);
        }
        g(bVarL, aVar2);
        com.google.zxing.g.a aVar3 = new com.google.zxing.g.a();
        c(str, bVarL, aVar3, string);
        if (map != null) {
            com.google.zxing.c cVar = com.google.zxing.c.QR_VERSION;
            if (map.containsKey(cVar)) {
                cVarT = com.google.zxing.k.b.c.e(Integer.parseInt(map.get(cVar).toString()));
                if (!v(i(bVarL, aVar2, aVar3, cVarT), cVarT, aVar)) {
                    throw new WriterException("Data too big for requested version");
                }
            } else {
                cVarT = t(aVar, bVarL, aVar2, aVar3);
            }
        } else {
            cVarT = t(aVar, bVarL, aVar2, aVar3);
        }
        com.google.zxing.g.a aVar4 = new com.google.zxing.g.a();
        aVar4.c(aVar2);
        f(bVarL == bVar ? aVar3.k() : str.length(), cVarT, bVarL, aVar4);
        aVar4.c(aVar3);
        com.google.zxing.k.b.c.b bVarC = cVarT.c(aVar);
        int iD = cVarT.d() - bVarC.d();
        u(iD, aVar4);
        com.google.zxing.g.a aVarR = r(aVar4, cVarT.d(), iD, bVarC.c());
        f fVar = new f();
        fVar.c(aVar);
        fVar.f(bVarL);
        fVar.g(cVarT);
        int iB = cVarT.b();
        b bVar2 = new b(iB, iB);
        int iK = k(aVarR, aVar, cVarT, bVar2);
        fVar.d(iK);
        e.a(aVarR, aVar, cVarT, iK, bVar2);
        fVar.e(bVar2);
        return fVar;
    }

    static byte[] o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new com.google.zxing.common.reedsolomon.c(com.google.zxing.common.reedsolomon.a.k).b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static int p(int i) {
        int[] iArr = f9998a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    static void q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 >= i3) {
            throw new WriterException("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    static com.google.zxing.g.a r(com.google.zxing.g.a aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.k() != i2) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            q(i, i2, i3, i5, iArr, iArr2);
            int i6 = iArr[0];
            byte[] bArr = new byte[i6];
            aVar.m(i4 << 3, bArr, 0, i6);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new com.google.zxing.k.c.a(bArr, bArrO));
            iMax = Math.max(iMax, i6);
            iMax2 = Math.max(iMax2, bArrO.length);
            i4 += iArr[0];
        }
        if (i2 != i4) {
            throw new WriterException("Data bytes does not match offset");
        }
        com.google.zxing.g.a aVar2 = new com.google.zxing.g.a();
        for (int i7 = 0; i7 < iMax; i7++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((com.google.zxing.k.c.a) it.next()).a();
                if (i7 < bArrA.length) {
                    aVar2.d(bArrA[i7], 8);
                }
            }
        }
        for (int i8 = 0; i8 < iMax2; i8++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((com.google.zxing.k.c.a) it2.next()).b();
                if (i8 < bArrB.length) {
                    aVar2.d(bArrB[i8], 8);
                }
            }
        }
        if (i == aVar2.k()) {
            return aVar2;
        }
        throw new WriterException("Interleaving error: " + i + " and " + aVar2.k() + " differ.");
    }

    private static boolean s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static com.google.zxing.k.b.c t(com.google.zxing.k.b.a aVar, com.google.zxing.k.b.b bVar, com.google.zxing.g.a aVar2, com.google.zxing.g.a aVar3) throws WriterException {
        return m(i(bVar, aVar2, aVar3, m(i(bVar, aVar2, aVar3, com.google.zxing.k.b.c.e(1)), aVar)), aVar);
    }

    static void u(int i, com.google.zxing.g.a aVar) throws WriterException {
        int i2 = i << 3;
        if (aVar.i() > i2) {
            throw new WriterException("data bits cannot fit in the QR Code" + aVar.i() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && aVar.i() < i2; i3++) {
            aVar.a(false);
        }
        int i4 = aVar.i() & 7;
        if (i4 > 0) {
            while (i4 < 8) {
                aVar.a(false);
                i4++;
            }
        }
        int iK = i - aVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            aVar.d((i5 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.i() != i2) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    private static boolean v(int i, com.google.zxing.k.b.c cVar, com.google.zxing.k.b.a aVar) {
        return cVar.d() - cVar.c(aVar).d() >= (i + 7) / 8;
    }
}
