package com.google.android.gms.internal.clearcut;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class k3<K, V> implements Comparable<k3>, Map.Entry<K, V> {

    /* JADX INFO: Incorrect field signature: TK; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Comparable f5435f;
    private V g;
    private final /* synthetic */ d3 h;

    /* JADX WARN: Multi-variable type inference failed */
    k3(d3 d3Var, K k, V v) {
        this.h = d3Var;
        this.f5435f = k;
        this.g = v;
    }

    k3(d3 d3Var, Map.Entry<K, V> entry) {
        this(d3Var, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(k3 k3Var) {
        return ((Comparable) getKey()).compareTo((Comparable) k3Var.getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.f5435f, entry.getKey()) && a(this.g, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f5435f;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5435f;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.g;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.h.o();
        V v2 = this.g;
        this.g = v;
        return v2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5435f);
        String strValueOf2 = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
