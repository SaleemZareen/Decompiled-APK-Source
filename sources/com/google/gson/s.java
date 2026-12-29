package com.google.gson;

import java.io.IOException;

/* JADX INFO: compiled from: TypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class s<T> {

    /* JADX INFO: compiled from: TypeAdapter.java */
    class a extends s<T> {
        a() {
        }

        @Override // com.google.gson.s
        public T b(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.M() != com.google.gson.stream.b.NULL) {
                return (T) s.this.b(aVar);
            }
            aVar.E();
            return null;
        }

        @Override // com.google.gson.s
        public void d(com.google.gson.stream.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.p();
            } else {
                s.this.d(cVar, t);
            }
        }
    }

    public final s<T> a() {
        return new a();
    }

    public abstract T b(com.google.gson.stream.a aVar) throws IOException;

    public final l c(T t) {
        try {
            com.google.gson.v.n.f fVar = new com.google.gson.v.n.f();
            d(fVar, t);
            return fVar.T();
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    public abstract void d(com.google.gson.stream.c cVar, T t) throws IOException;
}
