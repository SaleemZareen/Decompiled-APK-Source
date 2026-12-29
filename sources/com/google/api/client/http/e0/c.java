package com.google.api.client.http.e0;

import com.google.api.client.http.v;
import java.net.ProxySelector;
import org.apache.http.client.HttpClient;
import org.apache.http.client.p.h;
import org.apache.http.client.p.j;
import org.apache.http.client.p.m;
import org.apache.http.conn.s.i;
import org.apache.http.conn.ssl.f;
import org.apache.http.impl.client.k;
import org.apache.http.impl.client.l;
import org.apache.http.impl.conn.o;
import org.apache.http.impl.conn.s.g;
import org.apache.http.t;

/* JADX INFO: compiled from: ApacheHttpTransport.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpClient f7747c;

    public c() {
        this(g());
    }

    public static k g() {
        return h(f.l(), i(), ProxySelector.getDefault());
    }

    static k h(f fVar, org.apache.http.g0.e eVar, ProxySelector proxySelector) {
        i iVar = new i();
        iVar.d(new org.apache.http.conn.s.e("http", org.apache.http.conn.s.d.i(), 80));
        iVar.d(new org.apache.http.conn.s.e("https", fVar, 443));
        k kVar = new k(new g(eVar, iVar), eVar);
        kVar.m0(new l(0, false));
        if (proxySelector != null) {
            kVar.n0(new o(iVar, proxySelector));
        }
        return kVar;
    }

    static org.apache.http.g0.e i() {
        org.apache.http.g0.b bVar = new org.apache.http.g0.b();
        org.apache.http.g0.c.j(bVar, false);
        org.apache.http.g0.c.i(bVar, 8192);
        org.apache.http.conn.q.a.d(bVar, 200);
        org.apache.http.conn.q.a.c(bVar, new org.apache.http.conn.q.c(20));
        return bVar;
    }

    @Override // com.google.api.client.http.v
    public boolean e(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.api.client.http.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b(String str, String str2) {
        org.apache.http.client.p.l iVar;
        if (str.equals("DELETE")) {
            iVar = new org.apache.http.client.p.e(str2);
        } else if (str.equals("GET")) {
            iVar = new org.apache.http.client.p.g(str2);
        } else if (str.equals("HEAD")) {
            iVar = new h(str2);
        } else if (str.equals("POST")) {
            iVar = new j(str2);
        } else if (str.equals("PUT")) {
            iVar = new org.apache.http.client.p.k(str2);
        } else if (str.equals("TRACE")) {
            iVar = new m(str2);
        } else {
            iVar = str.equals("OPTIONS") ? new org.apache.http.client.p.i(str2) : new e(str, str2);
        }
        return new a(this.f7747c, iVar);
    }

    public c(HttpClient httpClient) {
        this.f7747c = httpClient;
        org.apache.http.g0.e params = httpClient.getParams();
        params = params == null ? g().getParams() : params;
        org.apache.http.g0.f.e(params, t.k);
        params.i("http.protocol.handle-redirects", false);
    }
}
