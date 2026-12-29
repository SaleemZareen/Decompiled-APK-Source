package com.google.android.gms.internal.clearcut;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f5426a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5427b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5427b = bArr;
        ByteBuffer.wrap(bArr);
        j0.b(bArr, 0, bArr.length, false);
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iC = c(length, bArr, 0, length);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    static int c(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static Object d(Object obj, Object obj2) {
        j2 j2VarH = ((i2) obj).h();
        j2VarH.S1((i2) obj2);
        return j2VarH.R1();
    }

    static <T> T e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static int f(boolean z) {
        return z ? 1231 : 1237;
    }

    public static boolean g(byte[] bArr) {
        return a4.h(bArr);
    }

    public static String h(byte[] bArr) {
        return new String(bArr, f5426a);
    }

    static boolean i(i2 i2Var) {
        return false;
    }

    public static int j(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
