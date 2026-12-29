package com.google.firebase.database.r;

import com.google.firebase.database.tubesock.WebSocketException;
import java.io.EOFException;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: WebsocketConnection.java */
/* JADX INFO: loaded from: classes.dex */
class m {
    private static long l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f8696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8697b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8698c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8699d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.firebase.database.r.n.b f8700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f8701f;
    private ScheduledFuture<?> g;
    private ScheduledFuture<?> h;
    private final com.google.firebase.database.r.d i;
    private final ScheduledExecutorService j;
    private final com.google.firebase.database.t.c k;

    /* JADX INFO: compiled from: WebsocketConnection.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.l();
        }
    }

    /* JADX INFO: compiled from: WebsocketConnection.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.this.f8696a != null) {
                m.this.f8696a.c("0");
                m.this.u();
            }
        }
    }

    /* JADX INFO: compiled from: WebsocketConnection.java */
    public interface c {
        void a(Map<String, Object> map);

        void b(boolean z);
    }

    /* JADX INFO: compiled from: WebsocketConnection.java */
    private interface d {
        void c(String str);

        void close();

        void d();
    }

    /* JADX INFO: compiled from: WebsocketConnection.java */
    private class e implements d, com.google.firebase.database.tubesock.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.firebase.database.tubesock.c f8704a;

        /* JADX INFO: compiled from: WebsocketConnection.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                m.this.h.cancel(false);
                m.this.f8697b = true;
                if (m.this.k.f()) {
                    m.this.k.b("websocket opened", new Object[0]);
                }
                m.this.u();
            }
        }

        /* JADX INFO: compiled from: WebsocketConnection.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f8707f;

            b(String str) {
                this.f8707f = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.this.o(this.f8707f);
            }
        }

        /* JADX INFO: compiled from: WebsocketConnection.java */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (m.this.k.f()) {
                    m.this.k.b("closed", new Object[0]);
                }
                m.this.s();
            }
        }

        /* JADX INFO: compiled from: WebsocketConnection.java */
        class d implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ WebSocketException f8709f;

            d(WebSocketException webSocketException) {
                this.f8709f = webSocketException;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f8709f.getCause() == null || !(this.f8709f.getCause() instanceof EOFException)) {
                    m.this.k.a("WebSocket error.", this.f8709f, new Object[0]);
                } else {
                    m.this.k.b("WebSocket reached EOF.", new Object[0]);
                }
                m.this.s();
            }
        }

        /* synthetic */ e(m mVar, com.google.firebase.database.tubesock.c cVar, a aVar) {
            this(cVar);
        }

        private void g() {
            this.f8704a.c();
            try {
                this.f8704a.b();
            } catch (InterruptedException e2) {
                m.this.k.c("Interrupted while shutting down websocket threads", e2);
            }
        }

        @Override // com.google.firebase.database.tubesock.d
        public void a() {
            m.this.j.execute(new c());
        }

        @Override // com.google.firebase.database.tubesock.d
        public void b() {
            m.this.j.execute(new a());
        }

        @Override // com.google.firebase.database.r.m.d
        public void c(String str) {
            this.f8704a.p(str);
        }

        @Override // com.google.firebase.database.r.m.d
        public void close() {
            this.f8704a.c();
        }

        @Override // com.google.firebase.database.r.m.d
        public void d() {
            try {
                this.f8704a.e();
            } catch (WebSocketException e2) {
                if (m.this.k.f()) {
                    m.this.k.a("Error connecting", e2, new Object[0]);
                }
                g();
            }
        }

        @Override // com.google.firebase.database.tubesock.d
        public void e(com.google.firebase.database.tubesock.f fVar) {
            String strA = fVar.a();
            if (m.this.k.f()) {
                m.this.k.b("ws message: " + strA, new Object[0]);
            }
            m.this.j.execute(new b(strA));
        }

        @Override // com.google.firebase.database.tubesock.d
        public void f(WebSocketException webSocketException) {
            m.this.j.execute(new d(webSocketException));
        }

        private e(com.google.firebase.database.tubesock.c cVar) {
            this.f8704a = cVar;
            cVar.r(this);
        }
    }

    public m(com.google.firebase.database.r.d dVar, f fVar, String str, c cVar, String str2) {
        this.i = dVar;
        this.j = dVar.d();
        this.f8701f = cVar;
        long j = l;
        l = 1 + j;
        this.k = new com.google.firebase.database.t.c(dVar.e(), "WebSocket", "ws_" + j);
        this.f8696a = m(fVar, str, str2);
    }

    private void j(String str) {
        this.f8700e.a(str);
        long j = this.f8699d - 1;
        this.f8699d = j;
        if (j == 0) {
            try {
                this.f8700e.h();
                Map<String, Object> mapA = com.google.firebase.database.v.b.a(this.f8700e.toString());
                this.f8700e = null;
                if (this.k.f()) {
                    this.k.b("handleIncomingFrame complete frame: " + mapA, new Object[0]);
                }
                this.f8701f.a(mapA);
            } catch (IOException e2) {
                this.k.c("Error parsing frame: " + this.f8700e.toString(), e2);
                k();
                w();
            } catch (ClassCastException e3) {
                this.k.c("Error parsing frame (cast error): " + this.f8700e.toString(), e3);
                k();
                w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.f8697b || this.f8698c) {
            return;
        }
        if (this.k.f()) {
            this.k.b("timed out on connect", new Object[0]);
        }
        this.f8696a.close();
    }

    private d m(f fVar, String str, String str2) {
        if (str == null) {
            str = fVar.b();
        }
        URI uriA = f.a(str, fVar.d(), fVar.c(), str2);
        HashMap map = new HashMap();
        map.put("User-Agent", this.i.g());
        map.put("X-Firebase-GMPID", this.i.a());
        return new e(this, new com.google.firebase.database.tubesock.c(this.i, uriA, null, map), null);
    }

    private String n(String str) {
        if (str.length() <= 6) {
            try {
                int i = Integer.parseInt(str);
                if (i <= 0) {
                    return null;
                }
                p(i);
                return null;
            } catch (NumberFormatException unused) {
            }
        }
        p(1);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        if (this.f8698c) {
            return;
        }
        u();
        if (q()) {
            j(str);
            return;
        }
        String strN = n(str);
        if (strN != null) {
            j(strN);
        }
    }

    private void p(int i) {
        this.f8699d = i;
        this.f8700e = new com.google.firebase.database.r.n.b();
        if (this.k.f()) {
            this.k.b("HandleNewFrameCount: " + this.f8699d, new Object[0]);
        }
    }

    private boolean q() {
        return this.f8700e != null;
    }

    private Runnable r() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (!this.f8698c) {
            if (this.k.f()) {
                this.k.b("closing itself", new Object[0]);
            }
            w();
        }
        this.f8696a = null;
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f8698c) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (this.k.f()) {
                this.k.b("Reset keepAlive. Remaining: " + this.g.getDelay(TimeUnit.MILLISECONDS), new Object[0]);
            }
        } else if (this.k.f()) {
            this.k.b("Reset keepAlive", new Object[0]);
        }
        this.g = this.j.schedule(r(), 45000L, TimeUnit.MILLISECONDS);
    }

    private void w() {
        this.f8698c = true;
        this.f8701f.b(this.f8697b);
    }

    private static String[] x(String str, int i) {
        int i2 = 0;
        if (str.length() <= i) {
            return new String[]{str};
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < str.length()) {
            int i3 = i2 + i;
            arrayList.add(str.substring(i2, Math.min(i3, str.length())));
            i2 = i3;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void k() {
        if (this.k.f()) {
            this.k.b("websocket is being closed", new Object[0]);
        }
        this.f8698c = true;
        this.f8696a.close();
        ScheduledFuture<?> scheduledFuture = this.h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture2 = this.g;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
    }

    public void t() {
        this.f8696a.d();
        this.h = this.j.schedule(new a(), 30000L, TimeUnit.MILLISECONDS);
    }

    public void v(Map<String, Object> map) {
        u();
        try {
            String[] strArrX = x(com.google.firebase.database.v.b.c(map), 16384);
            if (strArrX.length > 1) {
                this.f8696a.c(BuildConfig.FLAVOR + strArrX.length);
            }
            for (String str : strArrX) {
                this.f8696a.c(str);
            }
        } catch (IOException e2) {
            this.k.c("Failed to serialize message: " + map.toString(), e2);
            w();
        }
    }

    public void y() {
    }
}
