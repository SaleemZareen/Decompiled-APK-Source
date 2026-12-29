package com.facebook;

import android.os.Handler;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ProgressOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
class r extends FilterOutputStream implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<GraphRequest, t> f4007f;
    private final j g;
    private final long h;
    private long i;
    private long j;
    private long k;
    private t l;

    /* JADX INFO: compiled from: ProgressOutputStream.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j.b f4008f;

        a(j.b bVar) {
            this.f4008f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4008f.b(r.this.g, r.this.i, r.this.k);
        }
    }

    r(OutputStream outputStream, j jVar, Map<GraphRequest, t> map, long j) {
        super(outputStream);
        this.g = jVar;
        this.f4007f = map;
        this.k = j;
        this.h = h.q();
    }

    private void g(long j) {
        t tVar = this.l;
        if (tVar != null) {
            tVar.a(j);
        }
        long j2 = this.i + j;
        this.i = j2;
        if (j2 >= this.j + this.h || j2 >= this.k) {
            h();
        }
    }

    private void h() {
        if (this.i > this.j) {
            for (j.a aVar : this.g.r()) {
                if (aVar instanceof j.b) {
                    Handler handlerQ = this.g.q();
                    j.b bVar = (j.b) aVar;
                    if (handlerQ == null) {
                        bVar.b(this.g, this.i, this.k);
                    } else {
                        handlerQ.post(new a(bVar));
                    }
                }
            }
            this.j = this.i;
        }
    }

    @Override // com.facebook.s
    public void a(GraphRequest graphRequest) {
        this.l = graphRequest != null ? this.f4007f.get(graphRequest) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator<t> it = this.f4007f.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        h();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
        g(bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        g(i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        g(1L);
    }
}
