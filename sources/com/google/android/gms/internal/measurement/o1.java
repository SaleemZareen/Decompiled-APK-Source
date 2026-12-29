package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends c6<p1, o1> implements i7 {
    private o1() {
        super(p1.zzj);
    }

    /* synthetic */ o1(g1 g1Var) {
        super(p1.zzj);
    }

    public final o1 A(int i, s1 s1Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.I((p1) this.g, i, s1Var.p());
        return this;
    }

    public final o1 B(t1 t1Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.J((p1) this.g, t1Var);
        return this;
    }

    public final o1 C(s1 s1Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.J((p1) this.g, s1Var.p());
        return this;
    }

    public final o1 F(Iterable<? extends t1> iterable) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.K((p1) this.g, iterable);
        return this;
    }

    public final o1 G() {
        if (this.h) {
            s();
            this.h = false;
        }
        ((p1) this.g).zze = f6.o();
        return this;
    }

    public final o1 H(int i) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.M((p1) this.g, i);
        return this;
    }

    public final String J() {
        return ((p1) this.g).z();
    }

    public final o1 K(String str) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.N((p1) this.g, str);
        return this;
    }

    public final long L() {
        return ((p1) this.g).B();
    }

    public final o1 N(long j) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.O((p1) this.g, j);
        return this;
    }

    public final long O() {
        return ((p1) this.g).D();
    }

    public final o1 P(long j) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.P((p1) this.g, j);
        return this;
    }

    public final List<t1> v() {
        return Collections.unmodifiableList(((p1) this.g).w());
    }

    public final int w() {
        return ((p1) this.g).x();
    }

    public final t1 y(int i) {
        return ((p1) this.g).y(i);
    }

    public final o1 z(int i, t1 t1Var) {
        if (this.h) {
            s();
            this.h = false;
        }
        p1.I((p1) this.g, i, t1Var);
        return this;
    }
}
