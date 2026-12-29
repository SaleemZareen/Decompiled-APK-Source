package com.fasterxml.jackson.core.io;

/* JADX INFO: compiled from: JsonStringEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.fasterxml.jackson.core.o.c f4262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final char[] f4263b = {'\\', 0, '0', '0', 0, 0};

    static {
        a.d();
        a.c();
    }

    private static int a(int i, int i2) {
        if (i2 >= 56320 && i2 <= 57343) {
            return ((i - 55296) << 10) + 65536 + (i2 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
    }

    private static void b(int i) {
        throw new IllegalArgumentException(l.d(i));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0 A[SYNTHETIC] */
    public byte[] c(String str) {
        int i;
        int i2;
        com.fasterxml.jackson.core.o.c cVar = this.f4262a;
        if (cVar == null) {
            cVar = new com.fasterxml.jackson.core.o.c(null);
            this.f4262a = cVar;
        }
        int length = str.length();
        byte[] bArrH = cVar.h();
        int length2 = bArrH.length;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = str.charAt(i3);
            while (cCharAt <= 127) {
                if (i4 >= length2) {
                    bArrH = cVar.f();
                    length2 = bArrH.length;
                    i4 = 0;
                }
                int i6 = i4 + 1;
                bArrH[i4] = (byte) cCharAt;
                if (i5 >= length) {
                    i4 = i6;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i5);
                i5++;
                cCharAt = cCharAt2;
                i4 = i6;
            }
            if (i4 >= length2) {
                bArrH = cVar.f();
                length2 = bArrH.length;
                i4 = 0;
            }
            if (cCharAt < 2048) {
                i = i4 + 1;
                bArrH[i4] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i7 = i4 + 1;
                    bArrH[i4] = (byte) ((cCharAt >> '\f') | 224);
                    if (i7 >= length2) {
                        bArrH = cVar.f();
                        length2 = bArrH.length;
                        i7 = 0;
                    }
                    bArrH[i7] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i = i7 + 1;
                } else {
                    if (cCharAt > 56319) {
                        b(cCharAt);
                        throw null;
                    }
                    if (i5 >= length) {
                        b(cCharAt);
                        throw null;
                    }
                    int i8 = i5 + 1;
                    int iA = a(cCharAt, str.charAt(i5));
                    if (iA > 1114111) {
                        b(iA);
                        throw null;
                    }
                    int i9 = i4 + 1;
                    bArrH[i4] = (byte) ((iA >> 18) | 240);
                    if (i9 >= length2) {
                        bArrH = cVar.f();
                        length2 = bArrH.length;
                        i9 = 0;
                    }
                    int i10 = i9 + 1;
                    bArrH[i9] = (byte) (((iA >> 12) & 63) | 128);
                    if (i10 >= length2) {
                        bArrH = cVar.f();
                        length2 = bArrH.length;
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    bArrH[i10] = (byte) (((iA >> 6) & 63) | 128);
                    i2 = iA;
                    i3 = i8;
                    i = i11;
                }
                if (i >= length2) {
                    bArrH = cVar.f();
                    length2 = bArrH.length;
                    i = 0;
                }
                bArrH[i] = (byte) ((i2 & 63) | 128);
                i4 = i + 1;
            }
            i2 = cCharAt;
            i3 = i5;
            if (i >= length2) {
                bArrH = cVar.f();
                length2 = bArrH.length;
                i = 0;
            }
            bArrH[i] = (byte) ((i2 & 63) | 128);
            i4 = i + 1;
        }
        return this.f4262a.d(i4);
    }
}
