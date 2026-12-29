package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class n4<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6603f;
    private boolean g;
    private Iterator<Map.Entry<K, V>> h;
    private final /* synthetic */ f4 i;

    private n4(f4 f4Var) {
        this.i = f4Var;
        this.f6603f = -1;
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6603f + 1 < this.i.g.size() || (!this.i.h.isEmpty() && e().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.g = true;
        int i = this.f6603f + 1;
        this.f6603f = i;
        return i < this.i.g.size() ? (Map.Entry) this.i.g.get(this.f6603f) : e().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.g = false;
        this.i.p();
        if (this.f6603f >= this.i.g.size()) {
            e().remove();
            return;
        }
        f4 f4Var = this.i;
        int i = this.f6603f;
        this.f6603f = i - 1;
        f4Var.k(i);
    }

    /* synthetic */ n4(f4 f4Var, e4 e4Var) {
        this(f4Var);
    }
}
