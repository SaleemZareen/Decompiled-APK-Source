package a.o.b;

import a.h.k.i;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncTaskLoader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends b<D> {
    private final Executor i;
    volatile a<D>.RunnableC0027a j;
    volatile a<D>.RunnableC0027a k;
    long l;
    long m;
    Handler n;

    /* JADX INFO: renamed from: a.o.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTaskLoader.java */
    final class RunnableC0027a extends c<Void, Void, D> implements Runnable {
        private final CountDownLatch o = new CountDownLatch(1);
        boolean p;

        RunnableC0027a() {
        }

        @Override // a.o.b.c
        protected void h(D d2) {
            try {
                a.this.B(this, d2);
            } finally {
                this.o.countDown();
            }
        }

        @Override // a.o.b.c
        protected void i(D d2) {
            try {
                a.this.C(this, d2);
            } finally {
                this.o.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // a.o.b.c
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D b(Void... voidArr) {
            try {
                return (D) a.this.G();
            } catch (OperationCanceledException e2) {
                if (f()) {
                    return null;
                }
                throw e2;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.p = false;
            a.this.D();
        }
    }

    public a(Context context) {
        this(context, c.m);
    }

    public void A() {
    }

    void B(a<D>.RunnableC0027a runnableC0027a, D d2) {
        F(d2);
        if (this.k == runnableC0027a) {
            v();
            this.m = SystemClock.uptimeMillis();
            this.k = null;
            f();
            D();
        }
    }

    void C(a<D>.RunnableC0027a runnableC0027a, D d2) {
        if (this.j != runnableC0027a) {
            B(runnableC0027a, d2);
            return;
        }
        if (j()) {
            F(d2);
            return;
        }
        d();
        this.m = SystemClock.uptimeMillis();
        this.j = null;
        g(d2);
    }

    void D() {
        if (this.k != null || this.j == null) {
            return;
        }
        if (this.j.p) {
            this.j.p = false;
            this.n.removeCallbacks(this.j);
        }
        if (this.l <= 0 || SystemClock.uptimeMillis() >= this.m + this.l) {
            this.j.c(this.i, null);
        } else {
            this.j.p = true;
            this.n.postAtTime(this.j, this.m + this.l);
        }
    }

    public abstract D E();

    public void F(D d2) {
    }

    protected D G() {
        return E();
    }

    @Override // a.o.b.b
    @Deprecated
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.h(str, fileDescriptor, printWriter, strArr);
        if (this.j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.j);
            printWriter.print(" waiting=");
            printWriter.println(this.j.p);
        }
        if (this.k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.k);
            printWriter.print(" waiting=");
            printWriter.println(this.k.p);
        }
        if (this.l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            i.c(this.l, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            i.b(this.m, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // a.o.b.b
    protected boolean n() {
        if (this.j == null) {
            return false;
        }
        if (!this.f593d) {
            this.g = true;
        }
        if (this.k != null) {
            if (this.j.p) {
                this.j.p = false;
                this.n.removeCallbacks(this.j);
            }
            this.j = null;
            return false;
        }
        if (this.j.p) {
            this.j.p = false;
            this.n.removeCallbacks(this.j);
            this.j = null;
            return false;
        }
        boolean zA = this.j.a(false);
        if (zA) {
            this.k = this.j;
            A();
        }
        this.j = null;
        return zA;
    }

    @Override // a.o.b.b
    protected void p() {
        super.p();
        c();
        this.j = new RunnableC0027a();
        D();
    }

    private a(Context context, Executor executor) {
        super(context);
        this.m = -10000L;
        this.i = executor;
    }
}
