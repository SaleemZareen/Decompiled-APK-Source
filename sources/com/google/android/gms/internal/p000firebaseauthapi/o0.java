package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements Iterator<Map.Entry> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6014f = -1;
    private boolean g;
    private Iterator<Map.Entry> h;
    final /* synthetic */ q0 i;

    /* synthetic */ o0(q0 q0Var, j0 j0Var) {
        this.i = q0Var;
    }

    private final Iterator<Map.Entry> e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6014f + 1 >= this.i.g.size()) {
            return !this.i.h.isEmpty() && e().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Map.Entry next() {
        this.g = true;
        int i = this.f6014f + 1;
        this.f6014f = i;
        return (Map.Entry) (i < this.i.g.size() ? this.i.g.get(this.f6014f) : e().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.m();
        if (this.f6014f >= this.i.g.size()) {
            e().remove();
            return;
        }
        q0 q0Var = this.i;
        int i = this.f6014f;
        this.f6014f = i - 1;
        q0Var.k(i);
    }
}
