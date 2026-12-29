package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzjr f5582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5583b;

    private f3(int i) {
        byte[] bArr = new byte[i];
        this.f5583b = bArr;
        this.f5582a = zzjr.I(bArr);
    }

    public final a3 a() {
        this.f5582a.Y();
        return new h3(this.f5583b);
    }

    public final zzjr b() {
        return this.f5582a;
    }

    /* synthetic */ f3(int i, b3 b3Var) {
        this(i);
    }
}
