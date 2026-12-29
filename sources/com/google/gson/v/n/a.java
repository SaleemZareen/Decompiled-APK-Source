package com.google.gson.v.n;

import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayTypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends s<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f9669c = new C0291a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<E> f9670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s<E> f9671b;

    /* JADX INFO: renamed from: com.google.gson.v.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayTypeAdapter.java */
    static class C0291a implements t {
        C0291a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
            Type typeE = aVar.e();
            if (!(typeE instanceof GenericArrayType) && (!(typeE instanceof Class) || !((Class) typeE).isArray())) {
                return null;
            }
            Type typeG = com.google.gson.v.b.g(typeE);
            return new a(fVar, fVar.k(com.google.gson.w.a.b(typeG)), com.google.gson.v.b.k(typeG));
        }
    }

    public a(com.google.gson.f fVar, s<E> sVar, Class<E> cls) {
        this.f9671b = new m(fVar, sVar, cls);
        this.f9670a = cls;
    }

    @Override // com.google.gson.s
    public Object b(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.M() == com.google.gson.stream.b.NULL) {
            aVar.E();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.m()) {
            arrayList.add(this.f9671b.b(aVar));
        }
        aVar.h();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f9670a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.s
    public void d(com.google.gson.stream.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.p();
            return;
        }
        cVar.d();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f9671b.d(cVar, (E) Array.get(obj, i));
        }
        cVar.h();
    }
}
