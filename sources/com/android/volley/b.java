package com.android.volley;

import android.os.Process;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: CacheDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Thread {
    private static final boolean l = n.f3061b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<i<?>> f3029f;
    private final BlockingQueue<i<?>> g;
    private final com.android.volley.a h;
    private final l i;
    private volatile boolean j = false;
    private final C0111b k = new C0111b(this);

    /* JADX INFO: compiled from: CacheDispatcher.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i f3030f;

        a(i iVar) {
            this.f3030f = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.g.put(this.f3030f);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.volley.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheDispatcher.java */
    private static class C0111b implements i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<i<?>>> f3031a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f3032b;

        C0111b(b bVar) {
            this.f3032b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean d(i<?> iVar) {
            String cacheKey = iVar.getCacheKey();
            if (!this.f3031a.containsKey(cacheKey)) {
                this.f3031a.put(cacheKey, null);
                iVar.setNetworkRequestCompleteListener(this);
                if (n.f3061b) {
                    n.b("new request, sending to network %s", cacheKey);
                }
                return false;
            }
            List<i<?>> arrayList = this.f3031a.get(cacheKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            iVar.addMarker("waiting-for-response");
            arrayList.add(iVar);
            this.f3031a.put(cacheKey, arrayList);
            if (n.f3061b) {
                n.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        }

        @Override // com.android.volley.i.b
        public synchronized void a(i<?> iVar) {
            String cacheKey = iVar.getCacheKey();
            List<i<?>> listRemove = this.f3031a.remove(cacheKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (n.f3061b) {
                    n.e("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                }
                i<?> iVarRemove = listRemove.remove(0);
                this.f3031a.put(cacheKey, listRemove);
                iVarRemove.setNetworkRequestCompleteListener(this);
                try {
                    this.f3032b.g.put(iVarRemove);
                } catch (InterruptedException e2) {
                    n.c("Couldn't add request to queue. %s", e2.toString());
                    Thread.currentThread().interrupt();
                    this.f3032b.e();
                }
            }
        }

        @Override // com.android.volley.i.b
        public void b(i<?> iVar, k<?> kVar) {
            List<i<?>> listRemove;
            com.android.volley.a.C0110a c0110a = kVar.f3057b;
            if (c0110a == null || c0110a.a()) {
                a(iVar);
                return;
            }
            String cacheKey = iVar.getCacheKey();
            synchronized (this) {
                listRemove = this.f3031a.remove(cacheKey);
            }
            if (listRemove != null) {
                if (n.f3061b) {
                    n.e("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
                }
                Iterator<i<?>> it = listRemove.iterator();
                while (it.hasNext()) {
                    this.f3032b.i.b(it.next(), kVar);
                }
            }
        }
    }

    public b(BlockingQueue<i<?>> blockingQueue, BlockingQueue<i<?>> blockingQueue2, com.android.volley.a aVar, l lVar) {
        this.f3029f = blockingQueue;
        this.g = blockingQueue2;
        this.h = aVar;
        this.i = lVar;
    }

    private void c() throws InterruptedException {
        d(this.f3029f.take());
    }

    void d(i<?> iVar) throws InterruptedException {
        iVar.addMarker("cache-queue-take");
        if (iVar.isCanceled()) {
            iVar.finish("cache-discard-canceled");
            return;
        }
        com.android.volley.a.C0110a c0110aB = this.h.b(iVar.getCacheKey());
        if (c0110aB == null) {
            iVar.addMarker("cache-miss");
            if (this.k.d(iVar)) {
                return;
            }
            this.g.put(iVar);
            return;
        }
        if (c0110aB.a()) {
            iVar.addMarker("cache-hit-expired");
            iVar.setCacheEntry(c0110aB);
            if (this.k.d(iVar)) {
                return;
            }
            this.g.put(iVar);
            return;
        }
        iVar.addMarker("cache-hit");
        k<?> networkResponse = iVar.parseNetworkResponse(new h(c0110aB.f3023a, c0110aB.g));
        iVar.addMarker("cache-hit-parsed");
        if (!c0110aB.b()) {
            this.i.b(iVar, networkResponse);
            return;
        }
        iVar.addMarker("cache-hit-refresh-needed");
        iVar.setCacheEntry(c0110aB);
        networkResponse.f3059d = true;
        if (this.k.d(iVar)) {
            this.i.b(iVar, networkResponse);
        } else {
            this.i.c(iVar, networkResponse, new a(iVar));
        }
    }

    public void e() {
        this.j = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (l) {
            n.e("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.h.a();
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.j) {
                    Thread.currentThread().interrupt();
                    return;
                }
                n.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
