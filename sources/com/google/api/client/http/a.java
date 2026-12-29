package com.google.api.client.http;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: AbstractHttpContent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f7727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7728b;

    protected a(String str) {
        this(str == null ? null : new o(str));
    }

    public static long f(i iVar) throws IOException {
        if (iVar.e()) {
            return b.d.b.a.d.n.a(iVar);
        }
        return -1L;
    }

    protected long b() throws IOException {
        return f(this);
    }

    @Override // com.google.api.client.http.i
    public String c() {
        o oVar = this.f7727a;
        if (oVar == null) {
            return null;
        }
        return oVar.a();
    }

    @Override // com.google.api.client.http.i
    public long d() throws IOException {
        if (this.f7728b == -1) {
            this.f7728b = b();
        }
        return this.f7728b;
    }

    @Override // com.google.api.client.http.i
    public boolean e() {
        return true;
    }

    protected final Charset g() {
        o oVar = this.f7727a;
        return (oVar == null || oVar.e() == null) ? b.d.b.a.d.g.f2757a : this.f7727a.e();
    }

    public final o h() {
        return this.f7727a;
    }

    protected a(o oVar) {
        this.f7728b = -1L;
        this.f7727a = oVar;
    }
}
