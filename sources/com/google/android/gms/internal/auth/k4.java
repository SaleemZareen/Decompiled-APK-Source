package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class k4 extends m4 {
    k4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(j(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(i(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final void c(Object obj, long j, boolean z) {
        if (n4.g) {
            n4.i(obj, j, z);
        } else {
            n4.j(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final void d(Object obj, long j, double d2) {
        n(obj, j, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final void e(Object obj, long j, float f2) {
        m(obj, j, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.auth.m4
    public final boolean f(Object obj, long j) {
        return n4.g ? n4.q(obj, j) : n4.r(obj, j);
    }
}
