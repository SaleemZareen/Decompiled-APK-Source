package com.google.android.gms.internal.drive;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class b6<K, V> implements Comparable<b6>, Map.Entry<K, V> {

    /* JADX INFO: Incorrect field signature: TK; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Comparable f5575f;
    private V g;
    private final /* synthetic */ u5 h;

    b6(u5 u5Var, Map.Entry<K, V> entry) {
        this(u5Var, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(b6 b6Var) {
        return ((Comparable) getKey()).compareTo((Comparable) b6Var.getKey());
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
        return a(this.f5575f, entry.getKey()) && a(this.g, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f5575f;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5575f;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.g;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.h.p();
        V v2 = this.g;
        this.g = v;
        return v2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5575f);
        String strValueOf2 = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    b6(u5 u5Var, K k, V v) {
        this.h = u5Var;
        this.f5575f = k;
        this.g = v;
    }
}
