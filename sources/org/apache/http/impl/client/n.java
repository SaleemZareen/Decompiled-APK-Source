package org.apache.http.impl.client;

import java.net.URI;
import org.apache.http.ProtocolException;

/* JADX INFO: compiled from: DefaultRedirectStrategyAdaptor.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class n implements org.apache.http.client.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.client.i f12703a;

    @Override // org.apache.http.client.j
    public org.apache.http.client.p.n a(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws ProtocolException {
        URI uriB = this.f12703a.b(qVar, eVar);
        return oVar.l().e().equalsIgnoreCase("HEAD") ? new org.apache.http.client.p.h(uriB) : new org.apache.http.client.p.g(uriB);
    }

    @Override // org.apache.http.client.j
    public boolean b(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws ProtocolException {
        return this.f12703a.a(qVar, eVar);
    }

    public org.apache.http.client.i c() {
        return this.f12703a;
    }
}
