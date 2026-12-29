package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends c6<f2, e2> implements i7 {
    private e2() {
        super(f2.zzg);
    }

    /* synthetic */ e2(g1 g1Var) {
        super(f2.zzg);
    }

    public final e2 v(int i) {
        if (this.h) {
            s();
            this.h = false;
        }
        f2.D((f2) this.g, i);
        return this;
    }

    public final e2 w(Iterable<? extends Long> iterable) {
        if (this.h) {
            s();
            this.h = false;
        }
        f2.E((f2) this.g, iterable);
        return this;
    }
}
