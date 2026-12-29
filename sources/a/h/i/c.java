package a.h.i;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: SelfDestructiveThread.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f375c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f378f;
    private final int g;
    private final String h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f373a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler.Callback f377e = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f376d = 0;

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                c.this.a();
                return true;
            }
            if (i != 1) {
                return true;
            }
            c.this.b((Runnable) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Callable f380f;
        final /* synthetic */ Handler g;
        final /* synthetic */ d h;

        /* JADX INFO: compiled from: SelfDestructiveThread.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Object f381f;

            a(Object obj) {
                this.f381f = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.h.a(this.f381f);
            }
        }

        b(c cVar, Callable callable, Handler handler, d dVar) {
            this.f380f = callable;
            this.g = handler;
            this.h = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f380f.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.g.post(new a(objCall));
        }
    }

    /* JADX INFO: renamed from: a.h.i.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    class RunnableC0009c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AtomicReference f382f;
        final /* synthetic */ Callable g;
        final /* synthetic */ ReentrantLock h;
        final /* synthetic */ AtomicBoolean i;
        final /* synthetic */ Condition j;

        RunnableC0009c(c cVar, AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f382f = atomicReference;
            this.g = callable;
            this.h = reentrantLock;
            this.i = atomicBoolean;
            this.j = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f382f.set(this.g.call());
            } catch (Exception unused) {
            }
            this.h.lock();
            try {
                this.i.set(false);
                this.j.signal();
            } finally {
                this.h.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: SelfDestructiveThread.java */
    public interface d<T> {
        void a(T t);
    }

    public c(String str, int i, int i2) {
        this.h = str;
        this.g = i;
        this.f378f = i2;
    }

    private void c(Runnable runnable) {
        synchronized (this.f373a) {
            if (this.f374b == null) {
                HandlerThread handlerThread = new HandlerThread(this.h, this.g);
                this.f374b = handlerThread;
                handlerThread.start();
                this.f375c = new Handler(this.f374b.getLooper(), this.f377e);
                this.f376d++;
            }
            this.f375c.removeMessages(0);
            Handler handler = this.f375c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    void a() {
        synchronized (this.f373a) {
            if (this.f375c.hasMessages(1)) {
                return;
            }
            this.f374b.quit();
            this.f374b = null;
            this.f375c = null;
        }
    }

    void b(Runnable runnable) {
        runnable.run();
        synchronized (this.f373a) {
            this.f375c.removeMessages(0);
            Handler handler = this.f375c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f378f);
        }
    }

    public <T> void d(Callable<T> callable, d<T> dVar) {
        c(new b(this, callable, new Handler(), dVar));
    }

    public <T> T e(Callable<T> callable, int i) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        c(new RunnableC0009c(this, atomicReference, callable, reentrantLock, atomicBoolean, conditionNewCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                T t = (T) atomicReference.get();
                reentrantLock.unlock();
                return t;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    T t2 = (T) atomicReference.get();
                    reentrantLock.unlock();
                    return t2;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
