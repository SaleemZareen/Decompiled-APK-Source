package com.facebook.v;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: PersistedEvents.java */
/* JADX INFO: loaded from: classes.dex */
class n implements Serializable {
    private static final long serialVersionUID = 20160629001L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<com.facebook.v.a, List<c>> f4075f;

    /* JADX INFO: compiled from: PersistedEvents.java */
    static class b implements Serializable {
        private static final long serialVersionUID = 20160629001L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final HashMap<com.facebook.v.a, List<c>> f4076f;

        private Object readResolve() {
            return new n(this.f4076f);
        }

        private b(HashMap<com.facebook.v.a, List<c>> map) {
            this.f4076f = map;
        }
    }

    public n() {
        this.f4075f = new HashMap<>();
    }

    private Object writeReplace() {
        return new b(this.f4075f);
    }

    public void a(com.facebook.v.a aVar, List<c> list) {
        if (this.f4075f.containsKey(aVar)) {
            this.f4075f.get(aVar).addAll(list);
        } else {
            this.f4075f.put(aVar, list);
        }
    }

    public boolean b(com.facebook.v.a aVar) {
        return this.f4075f.containsKey(aVar);
    }

    public List<c> c(com.facebook.v.a aVar) {
        return this.f4075f.get(aVar);
    }

    public Set<com.facebook.v.a> d() {
        return this.f4075f.keySet();
    }

    public n(HashMap<com.facebook.v.a, List<c>> map) {
        HashMap<com.facebook.v.a, List<c>> map2 = new HashMap<>();
        this.f4075f = map2;
        map2.putAll(map);
    }
}
