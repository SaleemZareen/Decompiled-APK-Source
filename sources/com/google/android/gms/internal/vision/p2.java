package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class p2<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<Map.Entry<K, Object>> f6614f;

    public p2(Iterator<Map.Entry<K, Object>> it) {
        this.f6614f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6614f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f6614f.next();
        return next.getValue() instanceof o2 ? new q2(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6614f.remove();
    }
}
