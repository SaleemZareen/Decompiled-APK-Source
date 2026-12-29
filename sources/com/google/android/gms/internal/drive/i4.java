package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class i4<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<Map.Entry<K, Object>> f5603f;

    public i4(Iterator<Map.Entry<K, Object>> it) {
        this.f5603f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5603f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f5603f.next();
        return next.getValue() instanceof f4 ? new h4(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5603f.remove();
    }
}
