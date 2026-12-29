package com.google.api.client.http.g0;

import b.d.b.a.c.c;
import b.d.b.a.c.d;
import b.d.b.a.d.x;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: JsonHttpContent.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.google.api.client.http.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f7761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f7762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7763e;

    public a(c cVar, Object obj) {
        super("application/json; charset=UTF-8");
        x.d(cVar);
        this.f7762d = cVar;
        x.d(obj);
        this.f7761c = obj;
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        d dVarA = this.f7762d.a(outputStream, g());
        if (this.f7763e != null) {
            dVarA.q();
            dVarA.h(this.f7763e);
        }
        dVarA.c(this.f7761c);
        if (this.f7763e != null) {
            dVarA.g();
        }
        dVarA.b();
    }

    public a i(String str) {
        this.f7763e = str;
        return this;
    }
}
