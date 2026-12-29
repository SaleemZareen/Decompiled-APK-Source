package com.google.android.gms.internal.p000firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class a1 extends e1 {
    a1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final byte a(Object obj, long j) {
        return f1.i ? f1.f(obj, j) : f1.g(obj, j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void b(Object obj, long j, byte b2) {
        if (f1.i) {
            f1.h(obj, j, b2);
        } else {
            f1.i(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final boolean c(Object obj, long j) {
        return f1.i ? f1.F(obj, j) : f1.G(obj, j);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.firebase-auth-api.f1.H(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.firebase-auth-api.f1.I(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.firebase-auth-api.f1.H(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.firebase-auth-api.f1.I(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void d(Object obj, long j, boolean z) {
        if (f1.i) {
            f1.H(obj, j, z);
        } else {
            f1.I(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final float e(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void f(Object obj, long j, float f2) {
        k(obj, j, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final double g(Object obj, long j) {
        return Double.longBitsToDouble(l(obj, j));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e1
    public final void h(Object obj, long j, double d2) {
        m(obj, j, Double.doubleToLongBits(d2));
    }
}
