package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class m2<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f5972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d9 f5974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ha f5975d;

    m2(P p, byte[] bArr, d9 d9Var, ha haVar, int i) {
        this.f5972a = p;
        this.f5973b = Arrays.copyOf(bArr, bArr.length);
        this.f5974c = d9Var;
        this.f5975d = haVar;
    }

    public final P a() {
        return this.f5972a;
    }

    public final d9 b() {
        return this.f5974c;
    }

    public final ha c() {
        return this.f5975d;
    }

    public final byte[] d() {
        byte[] bArr = this.f5973b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
