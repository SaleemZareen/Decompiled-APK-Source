package c.a.a.a.b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import c.a.a.b.h;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f2860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2861b;

    /* JADX INFO: compiled from: HandlerScheduler.java */
    private static final class a extends h.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Handler f2862f;
        private final boolean g;
        private volatile boolean h;

        a(Handler handler, boolean z) {
            this.f2862f = handler;
            this.g = z;
        }

        @Override // c.a.a.b.h.b
        @SuppressLint({"NewApi"})
        public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.h) {
                return c.a.a.c.b.a();
            }
            Runnable runnableR = c.a.a.f.a.r(runnable);
            Handler handler = this.f2862f;
            b bVar = new b(handler, runnableR);
            Message messageObtain = Message.obtain(handler, bVar);
            messageObtain.obj = this;
            if (this.g) {
                messageObtain.setAsynchronous(true);
            }
            this.f2862f.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.h) {
                return bVar;
            }
            this.f2862f.removeCallbacks(bVar);
            return c.a.a.c.b.a();
        }

        @Override // c.a.a.c.c
        public void g() {
            this.h = true;
            this.f2862f.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: compiled from: HandlerScheduler.java */
    private static final class b implements Runnable, c.a.a.c.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Handler f2863f;
        private final Runnable g;

        b(Handler handler, Runnable runnable) {
            this.f2863f = handler;
            this.g = runnable;
        }

        @Override // c.a.a.c.c
        public void g() {
            this.f2863f.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.g.run();
            } catch (Throwable th) {
                c.a.a.f.a.o(th);
            }
        }
    }

    c(Handler handler, boolean z) {
        this.f2860a = handler;
        this.f2861b = z;
    }

    @Override // c.a.a.b.h
    public h.b a() {
        return new a(this.f2860a, this.f2861b);
    }

    @Override // c.a.a.b.h
    @SuppressLint({"NewApi"})
    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        Runnable runnableR = c.a.a.f.a.r(runnable);
        Handler handler = this.f2860a;
        b bVar = new b(handler, runnableR);
        Message messageObtain = Message.obtain(handler, bVar);
        if (this.f2861b) {
            messageObtain.setAsynchronous(true);
        }
        this.f2860a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
