package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n<K, V> extends LinkedHashMap<K, V> {
    private static final n g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5990f;

    static {
        n nVar = new n();
        g = nVar;
        nVar.f5990f = false;
    }

    private n() {
        this.f5990f = true;
    }

    public static <K, V> n<K, V> a() {
        return g;
    }

    private static int h(Object obj) {
        if (obj instanceof byte[]) {
            return hn.g((byte[]) obj);
        }
        if (obj instanceof en) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private final void i() {
        if (!this.f5990f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(n<K, V> nVar) {
        i();
        if (nVar.isEmpty()) {
            return;
        }
        putAll(nVar);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        super.clear();
    }

    public final n<K, V> d() {
        return isEmpty() ? new n<>() : new n<>(this);
    }

    public final void e() {
        this.f5990f = false;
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
        return this.f5990f;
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
        hn.a(k);
        hn.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        i();
        for (K k : map.keySet()) {
            hn.a(k);
            hn.a(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        i();
        return (V) super.remove(obj);
    }

    private n(Map<K, V> map) {
        super(map);
        this.f5990f = true;
    }
}
