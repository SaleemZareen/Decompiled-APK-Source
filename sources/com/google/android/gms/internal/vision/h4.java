package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class h4<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6573f;
    private Iterator<Map.Entry<K, V>> g;
    private final /* synthetic */ f4 h;

    private h4(f4 f4Var) {
        this.h = f4Var;
        this.f6573f = f4Var.g.size();
    }

    private final Iterator<Map.Entry<K, V>> e() {
        if (this.g == null) {
            this.g = this.h.k.entrySet().iterator();
        }
        return this.g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f6573f;
        return (i > 0 && i <= this.h.g.size()) || e().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (e().hasNext()) {
            return e().next();
        }
        List list = this.h.g;
        int i = this.f6573f - 1;
        this.f6573f = i;
        return (Map.Entry) list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* synthetic */ h4(f4 f4Var, e4 e4Var) {
        this(f4Var);
    }
}
