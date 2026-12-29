package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o8 extends r8 {
    o8(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final byte a(Object obj, long j) {
        return s8.i ? s8.h(obj, j) : s8.i(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final void b(Object obj, long j, byte b2) {
        if (s8.i) {
            s8.j(obj, j, b2);
        } else {
            s8.k(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final boolean c(Object obj, long j) {
        return s8.i ? s8.J(obj, j) : s8.K(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final void d(Object obj, long j, boolean z) {
        if (s8.i) {
            s8.j(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            s8.k(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final float e(Object obj, long j) {
        return Float.intBitsToFloat(n(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final void f(Object obj, long j, float f2) {
        o(obj, j, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final double g(Object obj, long j) {
        return Double.longBitsToDouble(p(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final void h(Object obj, long j, double d2) {
        q(obj, j, Double.doubleToLongBits(d2));
    }
}
