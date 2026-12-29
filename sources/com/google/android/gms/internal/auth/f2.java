package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f5258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5259b;

    static {
        Charset.forName("US-ASCII");
        f5258a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5259b = bArr;
        ByteBuffer.wrap(bArr);
        int i = p1.f5333a;
        try {
            new n1(bArr, 0, 0, false, null).c(0);
        } catch (zzfa e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int a(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iD = d(length, bArr, 0, length);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public static int c(long j) {
        return (int) (j ^ (j >>> 32));
    }

    static int d(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static Object e(Object obj) {
        Objects.requireNonNull(obj);
        return obj;
    }

    static Object f(Object obj, String str) {
        Objects.requireNonNull(obj, str);
        return obj;
    }

    static Object g(Object obj, Object obj2) {
        z2 z2VarZzd = ((a3) obj).zzd();
        z2VarZzd.M((a3) obj2);
        return z2VarZzd.zzg();
    }

    public static String h(byte[] bArr) {
        return new String(bArr, f5258a);
    }

    public static boolean i(byte[] bArr) {
        return r4.c(bArr);
    }
}
