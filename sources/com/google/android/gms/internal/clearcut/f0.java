package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbn f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5420b;

    private f0(int i) {
        byte[] bArr = new byte[i];
        this.f5420b = bArr;
        this.f5419a = zzbn.S(bArr);
    }

    /* synthetic */ f0(int i, b0 b0Var) {
        this(i);
    }

    public final a0 a() {
        if (this.f5419a.u() == 0) {
            return new h0(this.f5420b);
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public final zzbn b() {
        return this.f5419a;
    }
}
