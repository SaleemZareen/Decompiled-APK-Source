package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.client.l;
import org.apache.http.q;

/* JADX INFO: compiled from: InstrumentApacheHttpResponseHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> implements l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l<? extends T> f9481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timer f9482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.f.a f9483c;

    public f(l<? extends T> lVar, Timer timer, com.google.firebase.perf.f.a aVar) {
        this.f9481a = lVar;
        this.f9482b = timer;
        this.f9483c = aVar;
    }

    @Override // org.apache.http.client.l
    public T a(q qVar) throws IOException {
        this.f9483c.r(this.f9482b.b());
        this.f9483c.k(qVar.C().c());
        Long lA = h.a(qVar);
        if (lA != null) {
            this.f9483c.p(lA.longValue());
        }
        String strB = h.b(qVar);
        if (strB != null) {
            this.f9483c.o(strB);
        }
        this.f9483c.b();
        return this.f9481a.a(qVar);
    }
}
