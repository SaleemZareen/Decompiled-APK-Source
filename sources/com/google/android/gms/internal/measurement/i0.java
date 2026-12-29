package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends c6<j0, i0> implements i7 {
    private i0() {
        super(j0.zzj);
    }

    /* synthetic */ i0(h0 h0Var) {
        super(j0.zzj);
    }

    public final l0 A(int i) {
        return ((j0) this.g).D(i);
    }

    public final i0 B(int i, k0 k0Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        j0.G((j0) this.g, i, k0Var.p());
        return this;
    }

    public final int v() {
        return ((j0) this.g).z();
    }

    public final u0 w(int i) {
        return ((j0) this.g).A(i);
    }

    public final i0 y(int i, t0 t0Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        j0.F((j0) this.g, i, t0Var.p());
        return this;
    }

    public final int z() {
        return ((j0) this.g).C();
    }
}
