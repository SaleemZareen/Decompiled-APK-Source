package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class t0<T, B> {
    t0() {
    }

    abstract boolean a(f0 f0Var);

    abstract void b(B b2, int i, long j);

    abstract void c(B b2, int i, int i2);

    abstract void d(B b2, int i, long j);

    abstract void e(B b2, int i, bm bmVar);

    abstract void f(B b2, int i, T t);

    abstract B g();

    abstract T h(B b2);

    abstract void i(Object obj, T t);

    abstract T j(Object obj);

    abstract B k(Object obj);

    abstract void l(Object obj, B b2);

    abstract void m(Object obj);

    final boolean n(B b2, f0 f0Var) throws IOException {
        int iZzc = f0Var.zzc();
        int i = iZzc >>> 3;
        int i2 = iZzc & 7;
        if (i2 == 0) {
            b(b2, i, f0Var.zzh());
            return true;
        }
        if (i2 == 1) {
            d(b2, i, f0Var.b());
            return true;
        }
        if (i2 == 2) {
            e(b2, i, f0Var.i());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzzw.g();
            }
            c(b2, i, f0Var.c());
            return true;
        }
        B bG = g();
        int i3 = 4 | (i << 3);
        while (f0Var.zzb() != Integer.MAX_VALUE && n(bG, f0Var)) {
        }
        if (i3 != f0Var.zzc()) {
            throw zzzw.f();
        }
        h(bG);
        f(b2, i, bG);
        return true;
    }

    abstract T o(T t, T t2);

    abstract int p(T t);

    abstract int q(T t);

    abstract void r(T t, lm lmVar) throws IOException;
}
