package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class c6<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5577f;
    private boolean g;
    private Iterator<Map.Entry<K, V>> h;
    private final /* synthetic */ u5 i;

    private c6(u5 u5Var) {
        this.i = u5Var;
        this.f5577f = -1;
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5577f + 1 < this.i.g.size() || (!this.i.h.isEmpty() && e().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.g = true;
        int i = this.f5577f + 1;
        this.f5577f = i;
        return i < this.i.g.size() ? (Map.Entry) this.i.g.get(this.f5577f) : e().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.p();
        if (this.f5577f >= this.i.g.size()) {
            e().remove();
            return;
        }
        u5 u5Var = this.i;
        int i = this.f5577f;
        this.f5577f = i - 1;
        u5Var.h(i);
    }

    /* synthetic */ c6(u5 u5Var, v5 v5Var) {
        this(u5Var);
    }
}
