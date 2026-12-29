package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class v3 implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5354f = -1;
    private boolean g;
    private Iterator h;
    final /* synthetic */ z3 i;

    /* synthetic */ v3(z3 z3Var, u3 u3Var) {
        this.i = z3Var;
    }

    private final Iterator e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5354f + 1 >= this.i.g.size()) {
            return !this.i.h.isEmpty() && e().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.g = true;
        int i = this.f5354f + 1;
        this.f5354f = i;
        return i < this.i.g.size() ? (Map.Entry) this.i.g.get(this.f5354f) : (Map.Entry) e().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.n();
        if (this.f5354f >= this.i.g.size()) {
            e().remove();
            return;
        }
        z3 z3Var = this.i;
        int i = this.f5354f;
        this.f5354f = i - 1;
        z3Var.l(i);
    }
}
