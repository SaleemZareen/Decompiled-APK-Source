package com.google.firebase.components;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes.dex */
final class z extends com.google.firebase.components.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<?>> f8101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<?>> f8102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<?>> f8103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<Class<?>> f8104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<Class<?>> f8105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f8106f;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements com.google.firebase.m.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.m.c f8107a;

        public a(Set<Class<?>> set, com.google.firebase.m.c cVar) {
            this.f8107a = cVar;
        }
    }

    z(d<?> dVar, e eVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : dVar.c()) {
            if (qVar.d()) {
                if (qVar.f()) {
                    hashSet4.add(qVar.b());
                } else {
                    hashSet.add(qVar.b());
                }
            } else if (qVar.c()) {
                hashSet3.add(qVar.b());
            } else if (qVar.f()) {
                hashSet5.add(qVar.b());
            } else {
                hashSet2.add(qVar.b());
            }
        }
        if (!dVar.f().isEmpty()) {
            hashSet.add(com.google.firebase.m.c.class);
        }
        this.f8101a = Collections.unmodifiableSet(hashSet);
        this.f8102b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.f8103c = Collections.unmodifiableSet(hashSet4);
        this.f8104d = Collections.unmodifiableSet(hashSet5);
        this.f8105e = dVar.f();
        this.f8106f = eVar;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.e
    public <T> T a(Class<T> cls) {
        if (!this.f8101a.contains(cls)) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.f8106f.a(cls);
        return !cls.equals(com.google.firebase.m.c.class) ? t : (T) new a(this.f8105e, (com.google.firebase.m.c) t);
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.e
    public <T> Set<T> b(Class<T> cls) {
        if (this.f8103c.contains(cls)) {
            return this.f8106f.b(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // com.google.firebase.components.e
    public <T> com.google.firebase.o.b<T> c(Class<T> cls) {
        if (this.f8102b.contains(cls)) {
            return this.f8106f.c(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.e
    public <T> com.google.firebase.o.b<Set<T>> d(Class<T> cls) {
        if (this.f8104d.contains(cls)) {
            return this.f8106f.d(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }
}
