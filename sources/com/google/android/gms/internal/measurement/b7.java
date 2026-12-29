package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class b7<K, V> extends LinkedHashMap<K, V> {
    private static final b7 g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6291f;

    static {
        b7 b7Var = new b7();
        g = b7Var;
        b7Var.f6291f = false;
    }

    private b7() {
        this.f6291f = true;
    }

    public static <K, V> b7<K, V> a() {
        return g;
    }

    private static int h(Object obj) {
        if (obj instanceof byte[]) {
            return n6.g((byte[]) obj);
        }
        if (obj instanceof h6) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private final void i() {
        if (!this.f6291f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(b7<K, V> b7Var) {
        i();
        if (b7Var.isEmpty()) {
            return;
        }
        putAll(b7Var);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        super.clear();
    }

    public final b7<K, V> d() {
        return isEmpty() ? new b7<>() : new b7<>(this);
    }

    public final void e() {
        this.f6291f = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            V value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return this.f6291f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iH = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iH += h(entry.getValue()) ^ h(entry.getKey());
        }
        return iH;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        i();
        n6.a(k);
        n6.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        i();
        for (K k : map.keySet()) {
            n6.a(k);
            n6.a(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        i();
        return (V) super.remove(obj);
    }

    private b7(Map<K, V> map) {
        super(map);
        this.f6291f = true;
    }
}
