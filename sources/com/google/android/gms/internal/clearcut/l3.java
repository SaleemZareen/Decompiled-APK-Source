package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class l3<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5442f;
    private boolean g;
    private Iterator<Map.Entry<K, V>> h;
    private final /* synthetic */ d3 i;

    private l3(d3 d3Var) {
        this.i = d3Var;
        this.f5442f = -1;
    }

    /* synthetic */ l3(d3 d3Var, e3 e3Var) {
        this(d3Var);
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5442f + 1 < this.i.g.size() || (!this.i.h.isEmpty() && e().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.g = true;
        int i = this.f5442f + 1;
        this.f5442f = i;
        return i < this.i.g.size() ? (Map.Entry<K, V>) this.i.g.get(this.f5442f) : e().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.o();
        if (this.f5442f >= this.i.g.size()) {
            e().remove();
            return;
        }
        d3 d3Var = this.i;
        int i = this.f5442f;
        this.f5442f = i - 1;
        d3Var.h(i);
    }
}
