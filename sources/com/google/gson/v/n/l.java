package com.google.gson.v.n;

import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;

/* JADX INFO: compiled from: TreeTypeAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<T> extends s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q<T> f9699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.gson.k<T> f9700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.gson.f f9701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.gson.w.a<T> f9702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f9703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l<T>.b f9704f = new b();
    private s<T> g;

    /* JADX INFO: compiled from: TreeTypeAdapter.java */
    private final class b implements p, com.google.gson.j {
        private b(l lVar) {
        }
    }

    public l(q<T> qVar, com.google.gson.k<T> kVar, com.google.gson.f fVar, com.google.gson.w.a<T> aVar, t tVar) {
        this.f9699a = qVar;
        this.f9700b = kVar;
        this.f9701c = fVar;
        this.f9702d = aVar;
        this.f9703e = tVar;
    }

    private s<T> e() {
        s<T> sVar = this.g;
        if (sVar != null) {
            return sVar;
        }
        s<T> sVarM = this.f9701c.m(this.f9703e, this.f9702d);
        this.g = sVarM;
        return sVarM;
    }

    @Override // com.google.gson.s
    public T b(com.google.gson.stream.a aVar) throws IOException {
        if (this.f9700b == null) {
            return e().b(aVar);
        }
        com.google.gson.l lVarA = com.google.gson.v.l.a(aVar);
        if (lVarA.f()) {
            return null;
        }
        return this.f9700b.a(lVarA, this.f9702d.e(), this.f9704f);
    }

    @Override // com.google.gson.s
    public void d(com.google.gson.stream.c cVar, T t) throws IOException {
        q<T> qVar = this.f9699a;
        if (qVar == null) {
            e().d(cVar, t);
        } else if (t == null) {
            cVar.p();
        } else {
            com.google.gson.v.l.b(qVar.a(t, this.f9702d.e(), this.f9704f), cVar);
        }
    }
}
