package org.apache.http.impl.client;

import java.util.Collection;

/* JADX INFO: compiled from: ProxyAuthenticationStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class s extends c {
    static {
        new s();
    }

    public s() {
        super(407, "Proxy-Authenticate");
    }

    @Override // org.apache.http.impl.client.c
    Collection<String> f(org.apache.http.client.n.a aVar) {
        return aVar.l();
    }
}
