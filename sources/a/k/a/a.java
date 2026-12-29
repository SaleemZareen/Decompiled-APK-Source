package a.k.a;

import a.e.g;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimationHandler.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    public static final ThreadLocal<a> g = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f535d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<b, Long> f532a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f533b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0021a f534c = new C0021a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f536e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f537f = false;

    /* JADX INFO: renamed from: a.k.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimationHandler.java */
    class C0021a {
        C0021a() {
        }

        void a() {
            a.this.f536e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f536e);
            if (a.this.f533b.size() > 0) {
                a.this.e().a();
            }
        }
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    interface b {
        boolean a(long j);
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0021a f539a;

        c(C0021a c0021a) {
            this.f539a = c0021a;
        }

        abstract void a();
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    private static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f542d;

        /* JADX INFO: renamed from: a.k.a.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimationHandler.java */
        class RunnableC0022a implements Runnable {
            RunnableC0022a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f542d = SystemClock.uptimeMillis();
                d.this.f539a.a();
            }
        }

        d(C0021a c0021a) {
            super(c0021a);
            this.f542d = -1L;
            this.f540b = new RunnableC0022a();
            this.f541c = new Handler(Looper.myLooper());
        }

        @Override // a.k.a.a.c
        void a() {
            this.f541c.postDelayed(this.f540b, Math.max(10 - (SystemClock.uptimeMillis() - this.f542d), 0L));
        }
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    private static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Choreographer f544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Choreographer.FrameCallback f545c;

        /* JADX INFO: renamed from: a.k.a.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimationHandler.java */
        class ChoreographerFrameCallbackC0023a implements Choreographer.FrameCallback {
            ChoreographerFrameCallbackC0023a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                e.this.f539a.a();
            }
        }

        e(C0021a c0021a) {
            super(c0021a);
            this.f544b = Choreographer.getInstance();
            this.f545c = new ChoreographerFrameCallbackC0023a();
        }

        @Override // a.k.a.a.c
        void a() {
            this.f544b.postFrameCallback(this.f545c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f537f) {
            for (int size = this.f533b.size() - 1; size >= 0; size--) {
                if (this.f533b.get(size) == null) {
                    this.f533b.remove(size);
                }
            }
            this.f537f = false;
        }
    }

    public static a d() {
        ThreadLocal<a> threadLocal = g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    private boolean f(b bVar, long j) {
        Long l = this.f532a.get(bVar);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f532a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j) {
        if (this.f533b.size() == 0) {
            e().a();
        }
        if (!this.f533b.contains(bVar)) {
            this.f533b.add(bVar);
        }
        if (j > 0) {
            this.f532a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    void c(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f533b.size(); i++) {
            b bVar = this.f533b.get(i);
            if (bVar != null && f(bVar, jUptimeMillis)) {
                bVar.a(j);
            }
        }
        b();
    }

    c e() {
        if (this.f535d == null) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f535d = new e(this.f534c);
            } else {
                this.f535d = new d(this.f534c);
            }
        }
        return this.f535d;
    }

    public void g(b bVar) {
        this.f532a.remove(bVar);
        int iIndexOf = this.f533b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f533b.set(iIndexOf, null);
            this.f537f = true;
        }
    }
}
