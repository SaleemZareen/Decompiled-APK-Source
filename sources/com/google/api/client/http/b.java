package com.google.api.client.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: AbstractInputStreamContent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7734b = true;

    public b(String str) {
        h(str);
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        b.d.b.a.d.n.c(f(), outputStream, this.f7734b);
        outputStream.flush();
    }

    public final boolean b() {
        return this.f7734b;
    }

    @Override // com.google.api.client.http.i
    public String c() {
        return this.f7733a;
    }

    public abstract InputStream f() throws IOException;

    public b g(boolean z) {
        this.f7734b = z;
        return this;
    }

    public b h(String str) {
        this.f7733a = str;
        return this;
    }
}
