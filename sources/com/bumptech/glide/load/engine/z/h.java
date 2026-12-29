package com.bumptech.glide.load.engine.z;

import com.bumptech.glide.load.engine.z.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: classes.dex */
class h<K extends m, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f3316a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f3317b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f3318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f3319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f3320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f3321d;

        a() {
            this(null);
        }

        public void a(V v) {
            if (this.f3319b == null) {
                this.f3319b = new ArrayList();
            }
            this.f3319b.add(v);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f3319b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f3319b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k) {
            this.f3321d = this;
            this.f3320c = this;
            this.f3318a = k;
        }
    }

    h() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f3316a;
        aVar.f3321d = aVar2;
        aVar.f3320c = aVar2.f3320c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f3316a;
        aVar.f3321d = aVar2.f3321d;
        aVar.f3320c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f3321d;
        aVar2.f3320c = aVar.f3320c;
        aVar.f3320c.f3321d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f3320c.f3321d = aVar;
        aVar.f3321d.f3320c = aVar;
    }

    public V a(K k) {
        a<K, V> aVar = this.f3317b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f3317b.put(k, aVar);
        } else {
            k.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k, V v) {
        a<K, V> aVar = this.f3317b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            c(aVar);
            this.f3317b.put(k, aVar);
        } else {
            k.a();
        }
        aVar.a(v);
    }

    public V f() {
        for (a aVar = this.f3316a.f3321d; !aVar.equals(this.f3316a); aVar = aVar.f3321d) {
            V v = (V) aVar.b();
            if (v != null) {
                return v;
            }
            e(aVar);
            this.f3317b.remove(aVar.f3318a);
            ((m) aVar.f3318a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f3316a.f3320c; !aVar.equals(this.f3316a); aVar = aVar.f3320c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f3318a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
