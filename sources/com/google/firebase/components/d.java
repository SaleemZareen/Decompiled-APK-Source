package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<? super T>> f8047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<q> f8048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<T> f8051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Class<?>> f8052f;

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<? super T>> f8053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<q> f8054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private h<T> f8057e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Set<Class<?>> f8058f;

        static /* synthetic */ b a(b bVar) {
            bVar.g();
            return bVar;
        }

        private b<T> g() {
            this.f8056d = 1;
            return this;
        }

        private b<T> h(int i) {
            y.d(this.f8055c == 0, "Instantiation type has already been set.");
            this.f8055c = i;
            return this;
        }

        private void i(Class<?> cls) {
            y.a(!this.f8053a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            y.c(qVar, "Null dependency");
            i(qVar.b());
            this.f8054b.add(qVar);
            return this;
        }

        public b<T> c() {
            h(1);
            return this;
        }

        public d<T> d() {
            y.d(this.f8057e != null, "Missing required property: factory.");
            return new d<>(new HashSet(this.f8053a), new HashSet(this.f8054b), this.f8055c, this.f8056d, this.f8057e, this.f8058f);
        }

        public b<T> e() {
            h(2);
            return this;
        }

        public b<T> f(h<T> hVar) {
            y.c(hVar, "Null factory");
            this.f8057e = hVar;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            HashSet hashSet = new HashSet();
            this.f8053a = hashSet;
            this.f8054b = new HashSet();
            this.f8055c = 0;
            this.f8056d = 0;
            this.f8058f = new HashSet();
            y.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                y.c(cls2, "Null interface");
            }
            Collections.addAll(this.f8053a, clsArr);
        }
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> b(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> d<T> g(T t, Class<T> cls) {
        b bVarH = h(cls);
        bVarH.f(c.b(t));
        return bVarH.d();
    }

    public static <T> b<T> h(Class<T> cls) {
        b<T> bVarA = a(cls);
        b.a(bVarA);
        return bVarA;
    }

    static /* synthetic */ Object l(Object obj, e eVar) {
        return obj;
    }

    static /* synthetic */ Object m(Object obj, e eVar) {
        return obj;
    }

    @SafeVarargs
    public static <T> d<T> n(T t, Class<T> cls, Class<? super T>... clsArr) {
        b bVarB = b(cls, clsArr);
        bVarB.f(com.google.firebase.components.b.b(t));
        return bVarB.d();
    }

    public Set<q> c() {
        return this.f8048b;
    }

    public h<T> d() {
        return this.f8051e;
    }

    public Set<Class<? super T>> e() {
        return this.f8047a;
    }

    public Set<Class<?>> f() {
        return this.f8052f;
    }

    public boolean i() {
        return this.f8049c == 1;
    }

    public boolean j() {
        return this.f8049c == 2;
    }

    public boolean k() {
        return this.f8050d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f8047a.toArray()) + ">{" + this.f8049c + ", type=" + this.f8050d + ", deps=" + Arrays.toString(this.f8048b.toArray()) + "}";
    }

    private d(Set<Class<? super T>> set, Set<q> set2, int i, int i2, h<T> hVar, Set<Class<?>> set3) {
        this.f8047a = Collections.unmodifiableSet(set);
        this.f8048b = Collections.unmodifiableSet(set2);
        this.f8049c = i;
        this.f8050d = i2;
        this.f8051e = hVar;
        this.f8052f = Collections.unmodifiableSet(set3);
    }
}
