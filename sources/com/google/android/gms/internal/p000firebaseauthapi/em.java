package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f5843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    fm f5844b;

    /* synthetic */ em(cm cmVar) {
    }

    static em l(byte[] bArr, int i, int i2, boolean z) {
        dm dmVar = new dm(bArr, 0, i2, z, null);
        try {
            dmVar.h(i2);
            return dmVar;
        } catch (zzzw e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int m(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long n(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract int a() throws IOException;

    public abstract void b(int i) throws zzzw;

    public abstract boolean c(int i) throws IOException;

    public abstract boolean d() throws IOException;

    public abstract String e() throws IOException;

    public abstract String f() throws IOException;

    public abstract bm g() throws IOException;

    public abstract int h(int i) throws zzzw;

    public abstract void i(int i);

    public abstract boolean j() throws IOException;

    public abstract int k();
}
