package com.fasterxml.jackson.core.io;

import java.math.BigDecimal;

/* JADX INFO: compiled from: NumberInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f4265a = String.valueOf(Long.MIN_VALUE).substring(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f4266b = String.valueOf(Long.MAX_VALUE);

    private static NumberFormatException a(String str) {
        return new NumberFormatException("Value \"" + str + "\" can not be represented as BigDecimal");
    }

    public static boolean b(char[] cArr, int i, int i2, boolean z) {
        String str = z ? f4265a : f4266b;
        int length = str.length();
        if (i2 < length) {
            return true;
        }
        if (i2 > length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int iCharAt = cArr[i + i3] - str.charAt(i3);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static BigDecimal c(String str) throws NumberFormatException {
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException unused) {
            throw a(str);
        }
    }

    public static BigDecimal d(char[] cArr) throws NumberFormatException {
        return e(cArr, 0, cArr.length);
    }

    public static BigDecimal e(char[] cArr, int i, int i2) throws NumberFormatException {
        try {
            return new BigDecimal(cArr, i, i2);
        } catch (NumberFormatException unused) {
            throw a(new String(cArr, i, i2));
        }
    }

    public static double f(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    public static int g(char[] cArr, int i, int i2) {
        int i3 = cArr[i] - '0';
        if (i2 > 4) {
            int i4 = i + 1;
            int i5 = ((i3 * 10) + (cArr[i4] - '0')) * 10;
            int i6 = i4 + 1;
            int i7 = (i5 + (cArr[i6] - '0')) * 10;
            int i8 = i6 + 1;
            int i9 = (i7 + (cArr[i8] - '0')) * 10;
            i = i8 + 1;
            i3 = i9 + (cArr[i] - '0');
            i2 -= 4;
            if (i2 > 4) {
                int i10 = i + 1;
                int i11 = ((i3 * 10) + (cArr[i10] - '0')) * 10;
                int i12 = i10 + 1;
                int i13 = (i11 + (cArr[i12] - '0')) * 10;
                int i14 = i12 + 1;
                return ((i13 + (cArr[i14] - '0')) * 10) + (cArr[i14 + 1] - '0');
            }
        }
        if (i2 <= 1) {
            return i3;
        }
        int i15 = i + 1;
        int i16 = (i3 * 10) + (cArr[i15] - '0');
        if (i2 <= 2) {
            return i16;
        }
        int i17 = i15 + 1;
        int i18 = (i16 * 10) + (cArr[i17] - '0');
        return i2 > 3 ? (i18 * 10) + (cArr[i17 + 1] - '0') : i18;
    }

    public static long h(char[] cArr, int i, int i2) {
        int i3 = i2 - 9;
        return (((long) g(cArr, i, i3)) * 1000000000) + ((long) g(cArr, i + i3, 9));
    }
}
