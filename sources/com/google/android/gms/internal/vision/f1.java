package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzii f6566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6567b;

    private f1(int i) {
        byte[] bArr = new byte[i];
        this.f6567b = bArr;
        this.f6566a = zzii.f(bArr);
    }

    public final x0 a() {
        this.f6566a.N();
        return new h1(this.f6567b);
    }

    public final zzii b() {
        return this.f6566a;
    }

    /* synthetic */ f1(int i, w0 w0Var) {
        this(i);
    }
}
