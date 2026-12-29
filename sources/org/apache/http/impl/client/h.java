package org.apache.http.impl.client;

import com.google.firebase.perf.network.FirebasePerfHttpClient;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;

/* JADX INFO: compiled from: CloseableHttpClient.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements HttpClient, Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.commons.logging.a f12695f = org.apache.commons.logging.h.n(getClass());

    private static org.apache.http.l a(org.apache.http.client.p.n nVar) throws ClientProtocolException {
        URI uriS = nVar.s();
        if (!uriS.isAbsolute()) {
            return null;
        }
        org.apache.http.l lVarA = org.apache.http.client.s.d.a(uriS);
        if (lVarA != null) {
            return lVarA;
        }
        throw new ClientProtocolException("URI does not specify a valid host name: " + uriS);
    }

    protected abstract org.apache.http.client.p.c b(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws IOException;

    @Override // org.apache.http.client.HttpClient
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public org.apache.http.client.p.c execute(org.apache.http.l lVar, org.apache.http.o oVar) throws IOException {
        return b(lVar, oVar, null);
    }

    @Override // org.apache.http.client.HttpClient
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public org.apache.http.client.p.c execute(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws IOException {
        return b(lVar, oVar, eVar);
    }

    @Override // org.apache.http.client.HttpClient
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public org.apache.http.client.p.c execute(org.apache.http.client.p.n nVar) throws IOException {
        return execute(nVar, null);
    }

    @Override // org.apache.http.client.HttpClient
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public org.apache.http.client.p.c execute(org.apache.http.client.p.n nVar, org.apache.http.i0.e eVar) throws IOException {
        org.apache.http.j0.a.i(nVar, "HTTP request");
        return b(a(nVar), nVar, eVar);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(org.apache.http.client.p.n nVar, org.apache.http.client.l<? extends T> lVar) throws IOException {
        return (T) FirebasePerfHttpClient.execute(this, nVar, lVar, (org.apache.http.i0.e) null);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(org.apache.http.client.p.n nVar, org.apache.http.client.l<? extends T> lVar, org.apache.http.i0.e eVar) throws IOException {
        return (T) FirebasePerfHttpClient.execute(this, a(nVar), nVar, lVar, eVar);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.client.l<? extends T> lVar2) throws IOException {
        return (T) FirebasePerfHttpClient.execute(this, lVar, oVar, lVar2, null);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.client.l<? extends T> lVar2, org.apache.http.i0.e eVar) throws IOException {
        org.apache.http.j0.a.i(lVar2, "Response handler");
        org.apache.http.client.p.c cVarExecute = execute(lVar, oVar, eVar);
        try {
            try {
                T tA = lVar2.a(cVarExecute);
                org.apache.http.j0.g.a(cVarExecute.c());
                cVarExecute.close();
                return tA;
            } catch (ClientProtocolException e2) {
                try {
                    org.apache.http.j0.g.a(cVarExecute.c());
                } catch (Exception e3) {
                    this.f12695f.j("Error consuming content after an exception.", e3);
                }
                throw e2;
            }
        } catch (Throwable th) {
            cVarExecute.close();
            throw th;
        }
    }
}
