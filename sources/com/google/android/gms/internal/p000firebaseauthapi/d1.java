package com.google.android.gms.internal.p000firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class d1 extends e1 {
    d1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final byte a(Object obj, long j) {
        return this.f5822a.getByte(obj, j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void b(Object obj, long j, byte b2) {
        this.f5822a.putByte(obj, j, b2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final boolean c(Object obj, long j) {
        return this.f5822a.getBoolean(obj, j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void d(Object obj, long j, boolean z) {
        this.f5822a.putBoolean(obj, j, z);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final float e(Object obj, long j) {
        return this.f5822a.getFloat(obj, j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void f(Object obj, long j, float f2) {
        this.f5822a.putFloat(obj, j, f2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final double g(Object obj, long j) {
        return this.f5822a.getDouble(obj, j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void h(Object obj, long j, double d2) {
        this.f5822a.putDouble(obj, j, d2);
    }
}
