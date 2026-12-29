package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f5822a;

    e1(Unsafe unsafe) {
        this.f5822a = unsafe;
    }

    public abstract byte a(Object obj, long j);

    public abstract void b(Object obj, long j, byte b2);

    public abstract boolean c(Object obj, long j);

    public abstract void d(Object obj, long j, boolean z);

    public abstract float e(Object obj, long j);

    public abstract void f(Object obj, long j, float f2);

    public abstract double g(Object obj, long j);

    public abstract void h(Object obj, long j, double d2);

    public final long i(Field field) {
        return this.f5822a.objectFieldOffset(field);
    }

    public final int j(Object obj, long j) {
        return this.f5822a.getInt(obj, j);
    }

    public final void k(Object obj, long j, int i) {
        this.f5822a.putInt(obj, j, i);
    }

    public final long l(Object obj, long j) {
        return this.f5822a.getLong(obj, j);
    }

    public final void m(Object obj, long j, long j2) {
        this.f5822a.putLong(obj, j, j2);
    }

    public final Object n(Object obj, long j) {
        return this.f5822a.getObject(obj, j);
    }

    public final void o(Object obj, long j, Object obj2) {
        this.f5822a.putObject(obj, j, obj2);
    }

    public final int p(Class<?> cls) {
        return this.f5822a.arrayBaseOffset(cls);
    }

    public final int q(Class<?> cls) {
        return this.f5822a.arrayIndexScale(cls);
    }
}
