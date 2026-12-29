package com.google.gson.v;

import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Excluder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements t, Cloneable {
    public static final d l = new d();
    private boolean i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f9646f = -1.0d;
    private int g = 136;
    private boolean h = true;
    private List<com.google.gson.b> j = Collections.emptyList();
    private List<com.google.gson.b> k = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Excluder.java */
    class a<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s<T> f9647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.gson.f f9650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.w.a f9651e;

        a(boolean z, boolean z2, com.google.gson.f fVar, com.google.gson.w.a aVar) {
            this.f9648b = z;
            this.f9649c = z2;
            this.f9650d = fVar;
            this.f9651e = aVar;
        }

        private s<T> e() {
            s<T> sVar = this.f9647a;
            if (sVar != null) {
                return sVar;
            }
            s<T> sVarM = this.f9650d.m(d.this, this.f9651e);
            this.f9647a = sVarM;
            return sVarM;
        }

        @Override // com.google.gson.s
        public T b(com.google.gson.stream.a aVar) throws IOException {
            if (!this.f9648b) {
                return e().b(aVar);
            }
            aVar.b0();
            return null;
        }

        @Override // com.google.gson.s
        public void d(com.google.gson.stream.c cVar, T t) throws IOException {
            if (this.f9649c) {
                cVar.p();
            } else {
                e().d(cVar, t);
            }
        }
    }

    private boolean e(Class<?> cls) {
        if (this.f9646f == -1.0d || q((com.google.gson.u.d) cls.getAnnotation(com.google.gson.u.d.class), (com.google.gson.u.e) cls.getAnnotation(com.google.gson.u.e.class))) {
            return (!this.h && k(cls)) || i(cls);
        }
        return true;
    }

    private boolean g(Class<?> cls, boolean z) {
        Iterator<com.google.gson.b> it = (z ? this.j : this.k).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean k(Class<?> cls) {
        return cls.isMemberClass() && !l(cls);
    }

    private boolean l(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean m(com.google.gson.u.d dVar) {
        return dVar == null || dVar.value() <= this.f9646f;
    }

    private boolean p(com.google.gson.u.e eVar) {
        return eVar == null || eVar.value() > this.f9646f;
    }

    private boolean q(com.google.gson.u.d dVar, com.google.gson.u.e eVar) {
        return m(dVar) && p(eVar);
    }

    @Override // com.google.gson.t
    public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
        Class<? super T> clsC = aVar.c();
        boolean zE = e(clsC);
        boolean z = zE || g(clsC, true);
        boolean z2 = zE || g(clsC, false);
        if (z || z2) {
            return new a(z2, z, fVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean d(Class<?> cls, boolean z) {
        return e(cls) || g(cls, z);
    }

    public boolean h(Field field, boolean z) {
        com.google.gson.u.a aVar;
        if ((this.g & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f9646f != -1.0d && !q((com.google.gson.u.d) field.getAnnotation(com.google.gson.u.d.class), (com.google.gson.u.e) field.getAnnotation(com.google.gson.u.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.i && ((aVar = (com.google.gson.u.a) field.getAnnotation(com.google.gson.u.a.class)) == null || (!z ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.h && k(field.getType())) || i(field.getType())) {
            return true;
        }
        List<com.google.gson.b> list = z ? this.j : this.k;
        if (list.isEmpty()) {
            return false;
        }
        com.google.gson.c cVar = new com.google.gson.c(field);
        Iterator<com.google.gson.b> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().b(cVar)) {
                return true;
            }
        }
        return false;
    }
}
