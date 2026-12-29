package com.google.firebase.encoders;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f9065b;

    private b(String str, Map<Class<?>, Object> map) {
        this.f9064a = str;
        this.f9065b = map;
    }

    public static b b(String str) {
        return new b(str, Collections.emptyMap());
    }

    public String a() {
        return this.f9064a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9064a.equals(bVar.f9064a) && this.f9065b.equals(bVar.f9065b);
    }

    public int hashCode() {
        return (this.f9064a.hashCode() * 31) + this.f9065b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f9064a + ", properties=" + this.f9065b.values() + "}";
    }
}
