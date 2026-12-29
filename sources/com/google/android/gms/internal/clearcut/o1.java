package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class o1<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<Map.Entry<K, Object>> f5457f;

    public o1(Iterator<Map.Entry<K, Object>> it) {
        this.f5457f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5457f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f5457f.next();
        return next.getValue() instanceof l1 ? new n1(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5457f.remove();
    }
}
