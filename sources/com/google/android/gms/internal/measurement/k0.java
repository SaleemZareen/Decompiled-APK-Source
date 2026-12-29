package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends c6<l0, k0> implements i7 {
    private k0() {
        super(l0.zzm);
    }

    /* synthetic */ k0(h0 h0Var) {
        super(l0.zzm);
    }

    public final k0 A(int i, n0 n0Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        l0.L((l0) this.g, i, n0Var);
        return this;
    }

    public final String v() {
        return ((l0) this.g).y();
    }

    public final k0 w(String str) {
        if (this.h) {
            s();
            this.h = false;
        }
        l0.K((l0) this.g, str);
        return this;
    }

    public final int y() {
        return ((l0) this.g).A();
    }

    public final n0 z(int i) {
        return ((l0) this.g).B(i);
    }
}
