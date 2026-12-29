package com.google.android.gms.internal.vision;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class q2<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map.Entry<K, o2> f6621f;

    private q2(Map.Entry<K, o2> entry) {
        this.f6621f = entry;
    }

    public final o2 a() {
        return this.f6621f.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f6621f.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f6621f.getValue() == null) {
            return null;
        }
        o2.e();
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof j3) {
            return this.f6621f.getValue().a((j3) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
