package com.google.firebase.components;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends com.google.firebase.components.a implements com.google.firebase.k.a {
    private static final com.google.firebase.o.b<Set<Object>> g = m.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<d<?>, com.google.firebase.o.b<?>> f8068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.o.b<?>> f8069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, u<?>> f8070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.google.firebase.o.b<i>> f8071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f8072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Boolean> f8073f;

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f8074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<com.google.firebase.o.b<i>> f8075b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<d<?>> f8076c = new ArrayList();

        b(Executor executor) {
            this.f8074a = executor;
        }

        static /* synthetic */ i e(i iVar) {
            return iVar;
        }

        public b a(d<?> dVar) {
            this.f8076c.add(dVar);
            return this;
        }

        public b b(i iVar) {
            this.f8075b.add(o.a(iVar));
            return this;
        }

        public b c(Collection<com.google.firebase.o.b<i>> collection) {
            this.f8075b.addAll(collection);
            return this;
        }

        public n d() {
            return new n(this.f8074a, this.f8075b, this.f8076c);
        }
    }

    public static b e(Executor executor) {
        return new b(executor);
    }

    private void f(List<d<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<com.google.firebase.o.b<i>> it = this.f8071d.iterator();
            while (it.hasNext()) {
                try {
                    i iVar = it.next().get();
                    if (iVar != null) {
                        list.addAll(iVar.getComponents());
                        it.remove();
                    }
                } catch (InvalidRegistrarException e2) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            if (this.f8068a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f8068a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (d<?> dVar : list) {
                this.f8068a.put(dVar, new t(j.a(this, dVar)));
            }
            arrayList.addAll(o(list));
            arrayList.addAll(p());
            n();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        m();
    }

    private void g(Map<d<?>, com.google.firebase.o.b<?>> map, boolean z) {
        for (Map.Entry<d<?>, com.google.firebase.o.b<?>> entry : map.entrySet()) {
            d<?> key = entry.getKey();
            com.google.firebase.o.b<?> value = entry.getValue();
            if (key.i() || (key.j() && z)) {
                value.get();
            }
        }
        this.f8072e.c();
    }

    private static <T> List<T> i(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void m() {
        Boolean bool = this.f8073f.get();
        if (bool != null) {
            g(this.f8068a, bool.booleanValue());
        }
    }

    private void n() {
        for (d<?> dVar : this.f8068a.keySet()) {
            for (q qVar : dVar.c()) {
                if (qVar.f() && !this.f8070c.containsKey(qVar.b())) {
                    this.f8070c.put(qVar.b(), u.b(Collections.emptySet()));
                } else if (this.f8069b.containsKey(qVar.b())) {
                    continue;
                } else {
                    if (qVar.e()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", dVar, qVar.b()));
                    }
                    if (!qVar.f()) {
                        this.f8069b.put(qVar.b(), x.a());
                    }
                }
            }
        }
    }

    private List<Runnable> o(List<d<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (d<?> dVar : list) {
            if (dVar.k()) {
                com.google.firebase.o.b<?> bVar = this.f8068a.get(dVar);
                for (Class<? super Object> cls : dVar.e()) {
                    if (this.f8069b.containsKey(cls)) {
                        arrayList.add(k.a((x) this.f8069b.get(cls), bVar));
                    } else {
                        this.f8069b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> p() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<d<?>, com.google.firebase.o.b<?>> entry : this.f8068a.entrySet()) {
            d<?> key = entry.getKey();
            if (!key.k()) {
                com.google.firebase.o.b<?> value = entry.getValue();
                for (Class<? super Object> cls : key.e()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f8070c.containsKey(entry2.getKey())) {
                u<?> uVar = this.f8070c.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(l.a(uVar, (com.google.firebase.o.b) it.next()));
                }
            } else {
                this.f8070c.put((Class) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.e
    public synchronized <T> com.google.firebase.o.b<T> c(Class<T> cls) {
        y.c(cls, "Null interface requested.");
        return (com.google.firebase.o.b) this.f8069b.get(cls);
    }

    @Override // com.google.firebase.components.e
    public synchronized <T> com.google.firebase.o.b<Set<T>> d(Class<T> cls) {
        u<?> uVar = this.f8070c.get(cls);
        if (uVar != null) {
            return uVar;
        }
        return (com.google.firebase.o.b<Set<T>>) g;
    }

    public void h(boolean z) {
        HashMap map;
        if (this.f8073f.compareAndSet(null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.f8068a);
            }
            g(map, z);
        }
    }

    private n(Executor executor, Iterable<com.google.firebase.o.b<i>> iterable, Collection<d<?>> collection) {
        this.f8068a = new HashMap();
        this.f8069b = new HashMap();
        this.f8070c = new HashMap();
        this.f8073f = new AtomicReference<>();
        s sVar = new s(executor);
        this.f8072e = sVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(d.n(sVar, s.class, com.google.firebase.m.d.class, com.google.firebase.m.c.class));
        arrayList.add(d.n(this, com.google.firebase.k.a.class, new Class[0]));
        for (d<?> dVar : collection) {
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        this.f8071d = i(iterable);
        f(arrayList);
    }
}
