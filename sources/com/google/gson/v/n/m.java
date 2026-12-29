package com.google.gson.v.n;

import com.google.gson.s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class m<T> extends s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f9705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s<T> f9706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f9707c;

    m(com.google.gson.f fVar, s<T> sVar, Type type) {
        this.f9705a = fVar;
        this.f9706b = sVar;
        this.f9707c = type;
    }

    private Type e(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }

    @Override // com.google.gson.s
    public T b(com.google.gson.stream.a aVar) throws IOException {
        return this.f9706b.b(aVar);
    }

    @Override // com.google.gson.s
    public void d(com.google.gson.stream.c cVar, T t) throws IOException {
        s<T> sVarK = this.f9706b;
        Type typeE = e(this.f9707c, t);
        if (typeE != this.f9707c) {
            sVarK = this.f9705a.k(com.google.gson.w.a.b(typeE));
            if (sVarK instanceof i.b) {
                s<T> sVar = this.f9706b;
                if (!(sVar instanceof i.b)) {
                    sVarK = sVar;
                }
            }
        }
        sVarK.d(cVar, t);
    }
}
