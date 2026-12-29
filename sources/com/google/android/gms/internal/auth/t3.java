package com.google.android.gms.internal.auth;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class t3 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Comparable f5345f;
    private Object g;
    final /* synthetic */ z3 h;

    t3(z3 z3Var, Comparable comparable, Object obj) {
        this.h = z3Var;
        this.f5345f = comparable;
        this.g = obj;
    }

    private static final boolean g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f5345f;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f5345f.compareTo(((t3) obj).f5345f);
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
        return g(this.f5345f, entry.getKey()) && g(this.g, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f5345f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5345f;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.g;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.h.n();
        Object obj2 = this.g;
        this.g = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f5345f) + "=" + String.valueOf(this.g);
    }
}
