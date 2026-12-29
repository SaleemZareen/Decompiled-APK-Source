package com.google.gson.v.n;

import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.gson.v.c f9672f;

    /* JADX INFO: compiled from: CollectionTypeAdapterFactory.java */
    private static final class a<E> extends s<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s<E> f9673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.gson.v.i<? extends Collection<E>> f9674b;

        public a(com.google.gson.f fVar, Type type, s<E> sVar, com.google.gson.v.i<? extends Collection<E>> iVar) {
            this.f9673a = new m(fVar, sVar, type);
            this.f9674b = iVar;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() == com.google.gson.stream.b.NULL) {
                aVar.E();
                return null;
            }
            Collection<E> collectionA = this.f9674b.a();
            aVar.a();
            while (aVar.m()) {
                collectionA.add(this.f9673a.b(aVar));
            }
            aVar.h();
            return collectionA;
        }

        @Override // com.google.gson.s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(com.google.gson.stream.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.p();
                return;
            }
            cVar.d();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f9673a.d(cVar, it.next());
            }
            cVar.h();
        }
    }

    public b(com.google.gson.v.c cVar) {
        this.f9672f = cVar;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
        Type typeE = aVar.e();
        Class<? super T> clsC = aVar.c();
        if (!Collection.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type typeH = com.google.gson.v.b.h(typeE, clsC);
        return new a(fVar, typeH, fVar.k(com.google.gson.w.a.b(typeH)), this.f9672f.a(aVar));
    }
}
