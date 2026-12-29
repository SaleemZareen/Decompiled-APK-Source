package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProgressNoopOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class q extends OutputStream implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<GraphRequest, t> f4006f = new HashMap();
    private final Handler g;
    private GraphRequest h;
    private t i;
    private int j;

    q(Handler handler) {
        this.g = handler;
    }

    @Override // com.facebook.s
    public void a(GraphRequest graphRequest) {
        this.h = graphRequest;
        this.i = graphRequest != null ? this.f4006f.get(graphRequest) : null;
    }

    void b(long j) {
        if (this.i == null) {
            t tVar = new t(this.g, this.h);
            this.i = tVar;
            this.f4006f.put(this.h, tVar);
        }
        this.i.b(j);
        this.j = (int) (((long) this.j) + j);
    }

    int d() {
        return this.j;
    }

    Map<GraphRequest, t> f() {
        return this.f4006f;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        b(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        b(i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        b(1L);
    }
}
