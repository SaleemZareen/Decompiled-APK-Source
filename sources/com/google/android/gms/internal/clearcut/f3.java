package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class f3<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5423f;
    private Iterator<Map.Entry<K, V>> g;
    private final /* synthetic */ d3 h;

    private f3(d3 d3Var) {
        this.h = d3Var;
        this.f5423f = d3Var.g.size();
    }

    /* synthetic */ f3(d3 d3Var, e3 e3Var) {
        this(d3Var);
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.g == null) {
            this.g = this.h.k.entrySet().iterator();
        }
        return this.g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f5423f;
        return (i > 0 && i <= this.h.g.size()) || e().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, V> next;
        if (e().hasNext()) {
            next = e().next();
        } else {
            List list = this.h.g;
            int i = this.f5423f - 1;
            this.f5423f = i;
            next = (Map.Entry<K, V>) list.get(i);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
