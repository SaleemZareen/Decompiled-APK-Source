package org.apache.http.client.p;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.f0.q;

/* JADX INFO: compiled from: AbstractExecutionAwareRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends org.apache.http.f0.a implements org.apache.http.client.p.a, Cloneable, org.apache.http.o {
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicReference<org.apache.http.a0.a> i = new AtomicReference<>(null);

    /* JADX INFO: compiled from: AbstractExecutionAwareRequest.java */
    class a implements org.apache.http.a0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ org.apache.http.conn.e f12481a;

        a(b bVar, org.apache.http.conn.e eVar) {
            this.f12481a = eVar;
        }

        @Override // org.apache.http.a0.a
        public boolean cancel() {
            this.f12481a.a();
            return true;
        }
    }

    /* JADX INFO: renamed from: org.apache.http.client.p.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractExecutionAwareRequest.java */
    class C0359b implements org.apache.http.a0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ org.apache.http.conn.g f12482a;

        C0359b(b bVar, org.apache.http.conn.g gVar) {
            this.f12482a = gVar;
        }

        @Override // org.apache.http.a0.a
        public boolean cancel() {
            try {
                this.f12482a.f();
                return true;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    protected b() {
    }

    @Override // org.apache.http.client.p.a
    @Deprecated
    public void F(org.apache.http.conn.e eVar) {
        H(new a(this, eVar));
    }

    public void G() {
        org.apache.http.a0.a andSet;
        if (!this.h.compareAndSet(false, true) || (andSet = this.i.getAndSet(null)) == null) {
            return;
        }
        andSet.cancel();
    }

    public void H(org.apache.http.a0.a aVar) {
        if (this.h.get()) {
            return;
        }
        this.i.set(aVar);
    }

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        bVar.f12594f = (q) org.apache.http.client.s.a.a(this.f12594f);
        bVar.g = (org.apache.http.g0.e) org.apache.http.client.s.a.a(this.g);
        return bVar;
    }

    public boolean i() {
        return this.h.get();
    }

    @Override // org.apache.http.client.p.a
    @Deprecated
    public void u(org.apache.http.conn.g gVar) {
        H(new C0359b(this, gVar));
    }
}
