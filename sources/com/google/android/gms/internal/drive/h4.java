package com.google.android.gms.internal.drive;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class h4<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map.Entry<K, f4> f5588f;

    private h4(Map.Entry<K, f4> entry) {
        this.f5588f = entry;
    }

    public final f4 a() {
        return this.f5588f.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f5588f.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f5588f.getValue() == null) {
            return null;
        }
        f4.e();
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof d5) {
            return this.f5588f.getValue().d((d5) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
