package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class w5<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5689f;
    private Iterator<Map.Entry<K, V>> g;
    private final /* synthetic */ u5 h;

    private w5(u5 u5Var) {
        this.h = u5Var;
        this.f5689f = u5Var.g.size();
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.g == null) {
            this.g = this.h.k.entrySet().iterator();
        }
        return this.g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f5689f;
        return (i > 0 && i <= this.h.g.size()) || e().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (e().hasNext()) {
            return e().next();
        }
        List list = this.h.g;
        int i = this.f5689f - 1;
        this.f5689f = i;
        return (Map.Entry) list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* synthetic */ w5(u5 u5Var, v5 v5Var) {
        this(u5Var);
    }
}
