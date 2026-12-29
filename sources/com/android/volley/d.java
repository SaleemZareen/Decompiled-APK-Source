package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutorDelivery.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f3037a;

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f3038a;

        a(d dVar, Handler handler) {
            this.f3038a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f3038a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: ExecutorDelivery.java */
    private static class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i f3039f;
        private final k g;
        private final Runnable h;

        public b(i iVar, k kVar, Runnable runnable) {
            this.f3039f = iVar;
            this.g = kVar;
            this.h = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3039f.isCanceled()) {
                this.f3039f.finish("canceled-at-delivery");
                return;
            }
            if (this.g.b()) {
                this.f3039f.deliverResponse(this.g.f3056a);
            } else {
                this.f3039f.deliverError(this.g.f3058c);
            }
            if (this.g.f3059d) {
                this.f3039f.addMarker("intermediate-response");
            } else {
                this.f3039f.finish("done");
            }
            Runnable runnable = this.h;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public d(Handler handler) {
        this.f3037a = new a(this, handler);
    }

    @Override // com.android.volley.l
    public void a(i<?> iVar, VolleyError volleyError) {
        iVar.addMarker("post-error");
        this.f3037a.execute(new b(iVar, k.a(volleyError), null));
    }

    @Override // com.android.volley.l
    public void b(i<?> iVar, k<?> kVar) {
        c(iVar, kVar, null);
    }

    @Override // com.android.volley.l
    public void c(i<?> iVar, k<?> kVar, Runnable runnable) {
        iVar.markDelivered();
        iVar.addMarker("post-response");
        this.f3037a.execute(new b(iVar, kVar, runnable));
    }
}
