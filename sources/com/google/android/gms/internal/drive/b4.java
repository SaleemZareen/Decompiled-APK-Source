package com.google.android.gms.internal.drive;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f5573a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5574b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5574b = bArr;
        ByteBuffer.wrap(bArr);
        i3.a(bArr, 0, bArr.length, false);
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
        e5 e5VarH = ((d5) obj).h();
        e5VarH.D((d5) obj2);
        return e5VarH.r0();
    }

    static <T> T e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static boolean f(byte[] bArr) {
        return q6.g(bArr);
    }

    public static int g(boolean z) {
        return z ? 1231 : 1237;
    }

    public static String h(byte[] bArr) {
        return new String(bArr, f5573a);
    }

    static boolean i(d5 d5Var) {
        return false;
    }

    public static int j(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
