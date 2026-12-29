package com.google.api.client.http;

import java.io.IOException;

/* JADX INFO: compiled from: HttpRequestFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f7784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f7785b;

    q(v vVar, r rVar) {
        this.f7784a = vVar;
        this.f7785b = rVar;
    }

    public p a(h hVar, i iVar) throws IOException {
        return b("PUT", hVar, iVar);
    }

    public p b(String str, h hVar, i iVar) throws IOException {
        p pVarA = this.f7784a.a();
        r rVar = this.f7785b;
        if (rVar != null) {
            rVar.b(pVarA);
        }
        pVarA.v(str);
        if (hVar != null) {
            pVarA.z(hVar);
        }
        if (iVar != null) {
            pVarA.q(iVar);
        }
        return pVarA;
    }

    public r c() {
        return this.f7785b;
    }

    public v d() {
        return this.f7784a;
    }
}
