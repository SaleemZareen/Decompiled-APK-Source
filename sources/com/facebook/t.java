package com.facebook;

import android.os.Handler;

/* JADX INFO: compiled from: RequestProgress.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GraphRequest f4020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f4021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4022c = h.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f4025f;

    /* JADX INFO: compiled from: RequestProgress.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ GraphRequest.i f4026f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;

        a(t tVar, GraphRequest.i iVar, long j, long j2) {
            this.f4026f = iVar;
            this.g = j;
            this.h = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4026f.a(this.g, this.h);
        }
    }

    t(Handler handler, GraphRequest graphRequest) {
        this.f4020a = graphRequest;
        this.f4021b = handler;
    }

    void a(long j) {
        long j2 = this.f4023d + j;
        this.f4023d = j2;
        if (j2 >= this.f4024e + this.f4022c || j2 >= this.f4025f) {
            c();
        }
    }

    void b(long j) {
        this.f4025f += j;
    }

    void c() {
        if (this.f4023d > this.f4024e) {
            GraphRequest.f fVarS = this.f4020a.s();
            long j = this.f4025f;
            if (j <= 0 || !(fVarS instanceof GraphRequest.i)) {
                return;
            }
            long j2 = this.f4023d;
            GraphRequest.i iVar = (GraphRequest.i) fVarS;
            Handler handler = this.f4021b;
            if (handler == null) {
                iVar.a(j2, j);
            } else {
                handler.post(new a(this, iVar, j2, j));
            }
            this.f4024e = this.f4023d;
        }
    }
}
