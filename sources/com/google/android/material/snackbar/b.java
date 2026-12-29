package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f7590e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7591a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f7592b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f7593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f7594d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarManager.java */
    interface InterfaceC0221b {
        void a();

        void b(int i);
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<InterfaceC0221b> f7596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7598c;

        c(int i, InterfaceC0221b interfaceC0221b) {
            this.f7596a = new WeakReference<>(interfaceC0221b);
            this.f7597b = i;
        }

        boolean a(InterfaceC0221b interfaceC0221b) {
            return interfaceC0221b != null && this.f7596a.get() == interfaceC0221b;
        }
    }

    private b() {
    }

    private boolean a(c cVar, int i) {
        InterfaceC0221b interfaceC0221b = cVar.f7596a.get();
        if (interfaceC0221b == null) {
            return false;
        }
        this.f7592b.removeCallbacksAndMessages(cVar);
        interfaceC0221b.b(i);
        return true;
    }

    static b c() {
        if (f7590e == null) {
            f7590e = new b();
        }
        return f7590e;
    }

    private boolean g(InterfaceC0221b interfaceC0221b) {
        c cVar = this.f7593c;
        return cVar != null && cVar.a(interfaceC0221b);
    }

    private boolean h(InterfaceC0221b interfaceC0221b) {
        c cVar = this.f7594d;
        return cVar != null && cVar.a(interfaceC0221b);
    }

    private void m(c cVar) {
        int i = cVar.f7597b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f7592b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f7592b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i);
    }

    private void o() {
        c cVar = this.f7594d;
        if (cVar != null) {
            this.f7593c = cVar;
            this.f7594d = null;
            InterfaceC0221b interfaceC0221b = cVar.f7596a.get();
            if (interfaceC0221b != null) {
                interfaceC0221b.a();
            } else {
                this.f7593c = null;
            }
        }
    }

    public void b(InterfaceC0221b interfaceC0221b, int i) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                a(this.f7593c, i);
            } else if (h(interfaceC0221b)) {
                a(this.f7594d, i);
            }
        }
    }

    void d(c cVar) {
        synchronized (this.f7591a) {
            if (this.f7593c == cVar || this.f7594d == cVar) {
                a(cVar, 2);
            }
        }
    }

    public boolean e(InterfaceC0221b interfaceC0221b) {
        boolean zG;
        synchronized (this.f7591a) {
            zG = g(interfaceC0221b);
        }
        return zG;
    }

    public boolean f(InterfaceC0221b interfaceC0221b) {
        boolean z;
        synchronized (this.f7591a) {
            z = g(interfaceC0221b) || h(interfaceC0221b);
        }
        return z;
    }

    public void i(InterfaceC0221b interfaceC0221b) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                this.f7593c = null;
                if (this.f7594d != null) {
                    o();
                }
            }
        }
    }

    public void j(InterfaceC0221b interfaceC0221b) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                m(this.f7593c);
            }
        }
    }

    public void k(InterfaceC0221b interfaceC0221b) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                c cVar = this.f7593c;
                if (!cVar.f7598c) {
                    cVar.f7598c = true;
                    this.f7592b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void l(InterfaceC0221b interfaceC0221b) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                c cVar = this.f7593c;
                if (cVar.f7598c) {
                    cVar.f7598c = false;
                    m(cVar);
                }
            }
        }
    }

    public void n(int i, InterfaceC0221b interfaceC0221b) {
        synchronized (this.f7591a) {
            if (g(interfaceC0221b)) {
                c cVar = this.f7593c;
                cVar.f7597b = i;
                this.f7592b.removeCallbacksAndMessages(cVar);
                m(this.f7593c);
                return;
            }
            if (h(interfaceC0221b)) {
                this.f7594d.f7597b = i;
            } else {
                this.f7594d = new c(i, interfaceC0221b);
            }
            c cVar2 = this.f7593c;
            if (cVar2 == null || !a(cVar2, 4)) {
                this.f7593c = null;
                o();
            }
        }
    }
}
