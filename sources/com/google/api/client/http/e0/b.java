package com.google.api.client.http.e0;

import com.google.api.client.http.z;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.p.l;
import org.apache.http.j;
import org.apache.http.q;
import org.apache.http.y;

/* JADX INFO: compiled from: ApacheHttpResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f7744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f7745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.apache.http.d[] f7746c;

    b(l lVar, q qVar) {
        this.f7744a = lVar;
        this.f7745b = qVar;
        this.f7746c = qVar.w();
    }

    @Override // com.google.api.client.http.z
    public void a() {
        this.f7744a.G();
    }

    @Override // com.google.api.client.http.z
    public InputStream b() throws IOException {
        j jVarC = this.f7745b.c();
        if (jVarC == null) {
            return null;
        }
        return jVarC.m();
    }

    @Override // com.google.api.client.http.z
    public String c() {
        org.apache.http.d dVarD;
        j jVarC = this.f7745b.c();
        if (jVarC == null || (dVarD = jVarC.d()) == null) {
            return null;
        }
        return dVarD.getValue();
    }

    @Override // com.google.api.client.http.z
    public String d() {
        org.apache.http.d dVarK;
        j jVarC = this.f7745b.c();
        if (jVarC == null || (dVarK = jVarC.k()) == null) {
            return null;
        }
        return dVarK.getValue();
    }

    @Override // com.google.api.client.http.z
    public int e() {
        return this.f7746c.length;
    }

    @Override // com.google.api.client.http.z
    public String f(int i) {
        return this.f7746c[i].getName();
    }

    @Override // com.google.api.client.http.z
    public String g(int i) {
        return this.f7746c[i].getValue();
    }

    @Override // com.google.api.client.http.z
    public String h() {
        y yVarC = this.f7745b.C();
        if (yVarC == null) {
            return null;
        }
        return yVarC.d();
    }

    @Override // com.google.api.client.http.z
    public int i() {
        y yVarC = this.f7745b.C();
        if (yVarC == null) {
            return 0;
        }
        return yVarC.c();
    }

    @Override // com.google.api.client.http.z
    public String j() {
        y yVarC = this.f7745b.C();
        if (yVarC == null) {
            return null;
        }
        return yVarC.toString();
    }
}
