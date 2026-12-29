package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class hn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f5899a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5900b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5900b = bArr;
        ByteBuffer.wrap(bArr);
        em.l(bArr, 0, 0, false);
    }

    static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    static <T> T b(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    public static boolean c(byte[] bArr) {
        return l1.a(bArr);
    }

    public static String d(byte[] bArr) {
        return new String(bArr, f5899a);
    }

    public static int e(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int f(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int g(byte[] bArr) {
        int length = bArr.length;
        int iH = h(length, bArr, 0, length);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    static int h(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static Object i(Object obj, Object obj2) {
        s sVarP = ((t) obj).p();
        sVarP.I((t) obj2);
        return sVarP.f();
    }
}
