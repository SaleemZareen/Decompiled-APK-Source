package com.google.gson;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.v.h<String, l> f9623a = new com.google.gson.v.h<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof n) && ((n) obj).f9623a.equals(this.f9623a));
    }

    public int hashCode() {
        return this.f9623a.hashCode();
    }

    public void n(String str, l lVar) {
        if (lVar == null) {
            lVar = m.f9622a;
        }
        this.f9623a.put(str, lVar);
    }

    public Set<Map.Entry<String, l>> o() {
        return this.f9623a.entrySet();
    }
}
