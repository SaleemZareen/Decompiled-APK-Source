package com.google.gson.v;

import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Type, com.google.gson.h<?>> f9635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.v.o.b f9636b = com.google.gson.v.o.b.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class a<T> implements com.google.gson.v.i<T> {
        a(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class b<T> implements com.google.gson.v.i<T> {
        b(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.gson.v.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0289c<T> implements com.google.gson.v.i<T> {
        C0289c(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class d<T> implements com.google.gson.v.i<T> {
        d(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new com.google.gson.v.h();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class e<T> implements com.google.gson.v.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.v.m f9637a = com.google.gson.v.m.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f9638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f9639c;

        e(c cVar, Class cls, Type type) {
            this.f9638b = cls;
            this.f9639c = type;
        }

        @Override // com.google.gson.v.i
        public T a() {
            try {
                return (T) this.f9637a.c(this.f9638b);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f9639c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e2);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class f<T> implements com.google.gson.v.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.h f9640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f9641b;

        f(c cVar, com.google.gson.h hVar, Type type) {
            this.f9640a = hVar;
            this.f9641b = type;
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) this.f9640a.a(this.f9641b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class g<T> implements com.google.gson.v.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.h f9642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f9643b;

        g(c cVar, com.google.gson.h hVar, Type type) {
            this.f9642a = hVar;
            this.f9643b = type;
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) this.f9642a.a(this.f9643b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class h<T> implements com.google.gson.v.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f9644a;

        h(c cVar, Constructor constructor) {
            this.f9644a = constructor;
        }

        @Override // com.google.gson.v.i
        public T a() {
            try {
                return (T) this.f9644a.newInstance(null);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("Failed to invoke " + this.f9644a + " with no args", e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to invoke " + this.f9644a + " with no args", e4.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class i<T> implements com.google.gson.v.i<T> {
        i(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class j<T> implements com.google.gson.v.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f9645a;

        j(c cVar, Type type) {
            this.f9645a = type;
        }

        @Override // com.google.gson.v.i
        public T a() {
            Type type = this.f9645a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f9645a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f9645a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class k<T> implements com.google.gson.v.i<T> {
        k(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class l<T> implements com.google.gson.v.i<T> {
        l(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class m<T> implements com.google.gson.v.i<T> {
        m(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class n<T> implements com.google.gson.v.i<T> {
        n(c cVar) {
        }

        @Override // com.google.gson.v.i
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public c(Map<Type, com.google.gson.h<?>> map) {
        this.f9635a = map;
    }

    private <T> com.google.gson.v.i<T> b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f9636b.b(declaredConstructor);
            }
            return new h(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> com.google.gson.v.i<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i(this);
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new j(this, type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new k(this);
            }
            return Queue.class.isAssignableFrom(cls) ? new l(this) : new m(this);
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new n(this);
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new a(this);
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new b(this);
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(com.google.gson.w.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new d(this) : new C0289c(this);
    }

    private <T> com.google.gson.v.i<T> d(Type type, Class<? super T> cls) {
        return new e(this, cls, type);
    }

    public <T> com.google.gson.v.i<T> a(com.google.gson.w.a<T> aVar) {
        Type typeE = aVar.e();
        Class<? super T> clsC = aVar.c();
        com.google.gson.h<?> hVar = this.f9635a.get(typeE);
        if (hVar != null) {
            return new f(this, hVar, typeE);
        }
        com.google.gson.h<?> hVar2 = this.f9635a.get(clsC);
        if (hVar2 != null) {
            return new g(this, hVar2, typeE);
        }
        com.google.gson.v.i<T> iVarB = b(clsC);
        if (iVarB != null) {
            return iVarB;
        }
        com.google.gson.v.i<T> iVarC = c(typeE, clsC);
        return iVarC != null ? iVarC : d(typeE, clsC);
    }

    public String toString() {
        return this.f9635a.toString();
    }
}
