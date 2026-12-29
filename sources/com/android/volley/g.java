package com.android.volley;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: NetworkDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends Thread {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<i<?>> f3042f;
    private final f g;
    private final a h;
    private final l i;
    private volatile boolean j = false;

    public g(BlockingQueue<i<?>> blockingQueue, f fVar, a aVar, l lVar) {
        this.f3042f = blockingQueue;
        this.g = fVar;
        this.h = aVar;
        this.i = lVar;
    }

    @TargetApi(14)
    private void a(i<?> iVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(iVar.getTrafficStatsTag());
        }
    }

    private void b(i<?> iVar, VolleyError volleyError) {
        this.i.a(iVar, iVar.parseNetworkError(volleyError));
    }

    private void c() throws InterruptedException {
        d(this.f3042f.take());
    }

    void d(i<?> iVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            iVar.addMarker("network-queue-take");
            if (iVar.isCanceled()) {
                iVar.finish("network-discard-cancelled");
                iVar.notifyListenerResponseNotUsable();
                return;
            }
            a(iVar);
            h hVarA = this.g.a(iVar);
            iVar.addMarker("network-http-complete");
            if (hVarA.f3047e && iVar.hasHadResponseDelivered()) {
                iVar.finish("not-modified");
                iVar.notifyListenerResponseNotUsable();
                return;
            }
            k<?> networkResponse = iVar.parseNetworkResponse(hVarA);
            iVar.addMarker("network-parse-complete");
            if (iVar.shouldCache() && networkResponse.f3057b != null) {
                this.h.c(iVar.getCacheKey(), networkResponse.f3057b);
                iVar.addMarker("network-cache-written");
            }
            iVar.markDelivered();
            this.i.b(iVar, networkResponse);
            iVar.notifyListenerResponseReceived(networkResponse);
        } catch (VolleyError e2) {
            e2.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            b(iVar, e2);
            iVar.notifyListenerResponseNotUsable();
        } catch (Exception e3) {
            n.d(e3, "Unhandled exception %s", e3.toString());
            VolleyError volleyError = new VolleyError(e3);
            volleyError.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.i.a(iVar, volleyError);
            iVar.notifyListenerResponseNotUsable();
        }
    }

    public void e() {
        this.j = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.j) {
                    Thread.currentThread().interrupt();
                    return;
                }
                n.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
