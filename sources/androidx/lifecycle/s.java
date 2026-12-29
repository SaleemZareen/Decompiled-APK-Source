package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: ProcessLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements k {
    private static final s n = new s();
    private Handler j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1752f = 0;
    private int g = 0;
    private boolean h = true;
    private boolean i = true;
    private final l k = new l(this);
    private Runnable l = new a();
    t.a m = new b();

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.f();
            s.this.g();
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class b implements t.a {
        b() {
        }

        @Override // androidx.lifecycle.t.a
        public void d() {
            s.this.c();
        }

        @Override // androidx.lifecycle.t.a
        public void h() {
            s.this.b();
        }

        @Override // androidx.lifecycle.t.a
        public void i() {
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    class c extends androidx.lifecycle.c {
        c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            t.f(activity).h(s.this.m);
        }

        @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            s.this.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            s.this.d();
        }
    }

    private s() {
    }

    static void h(Context context) {
        n.e(context);
    }

    void a() {
        int i = this.g - 1;
        this.g = i;
        if (i == 0) {
            this.j.postDelayed(this.l, 700L);
        }
    }

    void b() {
        int i = this.g + 1;
        this.g = i;
        if (i == 1) {
            if (!this.h) {
                this.j.removeCallbacks(this.l);
            } else {
                this.k.i(g.a.ON_RESUME);
                this.h = false;
            }
        }
    }

    void c() {
        int i = this.f1752f + 1;
        this.f1752f = i;
        if (i == 1 && this.i) {
            this.k.i(g.a.ON_START);
            this.i = false;
        }
    }

    void d() {
        this.f1752f--;
        g();
    }

    void e(Context context) {
        this.j = new Handler();
        this.k.i(g.a.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c());
    }

    void f() {
        if (this.g == 0) {
            this.h = true;
            this.k.i(g.a.ON_PAUSE);
        }
    }

    void g() {
        if (this.f1752f == 0 && this.h) {
            this.k.i(g.a.ON_STOP);
            this.i = true;
        }
    }

    @Override // androidx.lifecycle.k
    public g getLifecycle() {
        return this.k;
    }
}
