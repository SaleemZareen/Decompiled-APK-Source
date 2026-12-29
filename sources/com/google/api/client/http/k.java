package com.google.api.client.http;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: HttpEncodingStreamingContent.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements b.d.b.a.d.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.d.b.a.d.a0 f7764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f7765b;

    public k(b.d.b.a.d.a0 a0Var, j jVar) {
        b.d.b.a.d.x.d(a0Var);
        this.f7764a = a0Var;
        b.d.b.a.d.x.d(jVar);
        this.f7765b = jVar;
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        this.f7765b.a(this.f7764a, outputStream);
    }
}
