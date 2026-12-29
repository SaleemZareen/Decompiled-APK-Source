package androidx.core.os;

import android.os.Build;
import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0063a f1532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f1533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1534d;

    /* JADX INFO: renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface InterfaceC0063a {
        void a();
    }

    private void e() {
        while (this.f1534d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (this.f1531a) {
                return;
            }
            this.f1531a = true;
            this.f1534d = true;
            InterfaceC0063a interfaceC0063a = this.f1532b;
            Object obj = this.f1533c;
            if (interfaceC0063a != null) {
                try {
                    interfaceC0063a.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1534d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f1534d = false;
                notifyAll();
            }
        }
    }

    public Object b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f1533c == null) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.f1533c = cancellationSignal;
                if (this.f1531a) {
                    cancellationSignal.cancel();
                }
            }
            obj = this.f1533c;
        }
        return obj;
    }

    public boolean c() {
        boolean z;
        synchronized (this) {
            z = this.f1531a;
        }
        return z;
    }

    public void d(InterfaceC0063a interfaceC0063a) {
        synchronized (this) {
            e();
            if (this.f1532b == interfaceC0063a) {
                return;
            }
            this.f1532b = interfaceC0063a;
            if (this.f1531a && interfaceC0063a != null) {
                interfaceC0063a.a();
            }
        }
    }
}
