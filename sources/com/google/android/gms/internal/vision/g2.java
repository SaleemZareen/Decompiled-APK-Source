package com.google.android.gms.internal.vision;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f6571a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6572b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6572b = bArr;
        ByteBuffer.wrap(bArr);
        j1.b(bArr, 0, bArr.length, false);
    }

    static int a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int c(boolean z) {
        return z ? 1231 : 1237;
    }

    static <T> T d(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static Object e(Object obj, Object obj2) {
        m3 m3VarE = ((j3) obj).e();
        m3VarE.c0((j3) obj2);
        return m3VarE.zze();
    }

    static <T> T f(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    static boolean g(j3 j3Var) {
        if (!(j3Var instanceof o0)) {
            return false;
        }
        return false;
    }

    public static boolean h(byte[] bArr) {
        return a5.f(bArr);
    }

    public static String i(byte[] bArr) {
        return new String(bArr, f6571a);
    }

    public static int j(byte[] bArr) {
        int length = bArr.length;
        int iA = a(length, bArr, 0, length);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
