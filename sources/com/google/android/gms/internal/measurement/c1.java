package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends c6<d1, c1> implements i7 {
    private c1() {
        super(d1.zzn);
    }

    /* synthetic */ c1(z0 z0Var) {
        super(d1.zzn);
    }

    public final c1 A() {
        if (this.h) {
            s();
            this.h = false;
        }
        ((d1) this.g).zzj = f6.o();
        return this;
    }

    public final int v() {
        return ((d1) this.g).B();
    }

    public final b1 w(int i) {
        return ((d1) this.g).C(i);
    }

    public final c1 y(int i, a1 a1Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        d1.I((d1) this.g, i, a1Var.p());
        return this;
    }

    public final List<j0> z() {
        return Collections.unmodifiableList(((d1) this.g).D());
    }
}
