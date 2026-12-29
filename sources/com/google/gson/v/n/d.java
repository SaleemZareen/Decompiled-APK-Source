package com.google.gson.v.n;

import com.google.gson.q;
import com.google.gson.s;
import com.google.gson.t;

/* JADX INFO: compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.gson.v.c f9677f;

    public d(com.google.gson.v.c cVar) {
        this.f9677f = cVar;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(com.google.gson.f fVar, com.google.gson.w.a<T> aVar) {
        com.google.gson.u.b bVar = (com.google.gson.u.b) aVar.c().getAnnotation(com.google.gson.u.b.class);
        if (bVar == null) {
            return null;
        }
        return (s<T>) b(this.f9677f, fVar, aVar, bVar);
    }

    s<?> b(com.google.gson.v.c cVar, com.google.gson.f fVar, com.google.gson.w.a<?> aVar, com.google.gson.u.b bVar) {
        s<?> lVar;
        Object objA = cVar.a(com.google.gson.w.a.a(bVar.value())).a();
        if (objA instanceof s) {
            lVar = (s) objA;
        } else if (objA instanceof t) {
            lVar = ((t) objA).a(fVar, aVar);
        } else {
            boolean z = objA instanceof q;
            if (!z && !(objA instanceof com.google.gson.k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            lVar = new l<>(z ? (q) objA : null, objA instanceof com.google.gson.k ? (com.google.gson.k) objA : null, fVar, aVar, null);
        }
        return (lVar == null || !bVar.nullSafe()) ? lVar : lVar.a();
    }
}
