package org.apache.http.impl.client;

import java.util.Collection;

/* JADX INFO: compiled from: TargetAuthenticationStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class w extends c {
    static {
        new w();
    }

    public w() {
        super(401, "WWW-Authenticate");
    }

    @Override // org.apache.http.impl.client.c
    Collection<String> f(org.apache.http.client.n.a aVar) {
        return aVar.p();
    }
}
