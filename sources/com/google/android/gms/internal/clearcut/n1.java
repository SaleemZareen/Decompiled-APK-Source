package com.google.android.gms.internal.clearcut;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class n1<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map.Entry<K, l1> f5452f;

    private n1(Map.Entry<K, l1> entry) {
        this.f5452f = entry;
    }

    public final l1 a() {
        return this.f5452f.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f5452f.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f5452f.getValue() == null) {
            return null;
        }
        l1.e();
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof i2) {
            return this.f5452f.getValue().c((i2) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
