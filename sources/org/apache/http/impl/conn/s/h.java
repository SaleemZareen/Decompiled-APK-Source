package org.apache.http.impl.conn.s;

import java.util.Date;
import java.util.concurrent.locks.Condition;

/* JADX INFO: compiled from: WaitingThread.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Condition f12770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f12771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12772c;

    public h(Condition condition, f fVar) {
        org.apache.http.j0.a.i(condition, "Condition");
        this.f12770a = condition;
    }

    public boolean a(Date date) throws InterruptedException {
        boolean zAwaitUntil;
        if (this.f12771b != null) {
            throw new IllegalStateException("A thread is already waiting on this object.\ncaller: " + Thread.currentThread() + "\nwaiter: " + this.f12771b);
        }
        if (this.f12772c) {
            throw new InterruptedException("Operation interrupted");
        }
        this.f12771b = Thread.currentThread();
        try {
            if (date != null) {
                zAwaitUntil = this.f12770a.awaitUntil(date);
            } else {
                this.f12770a.await();
                zAwaitUntil = true;
            }
            if (this.f12772c) {
                throw new InterruptedException("Operation interrupted");
            }
            this.f12771b = null;
            return zAwaitUntil;
        } catch (Throwable th) {
            this.f12771b = null;
            throw th;
        }
    }

    public void b() {
        this.f12772c = true;
        this.f12770a.signalAll();
    }

    public void c() {
        if (this.f12771b == null) {
            throw new IllegalStateException("Nobody waiting on this object.");
        }
        this.f12770a.signalAll();
    }
}
