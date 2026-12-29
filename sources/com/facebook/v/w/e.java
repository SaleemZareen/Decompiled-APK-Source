package com.facebook.v.w;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ViewObserver.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final Map<Integer, e> i = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<Activity> f4228f;
    private final Handler g = new Handler(Looper.getMainLooper());
    private AtomicBoolean h = new AtomicBoolean(false);

    /* JADX INFO: compiled from: ViewObserver.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                View viewC = e.this.c();
                Activity activity = (Activity) e.this.f4228f.get();
                if (viewC != null && activity != null) {
                    for (View view : c.a(viewC)) {
                        if (!com.facebook.v.r.g.d.g(view)) {
                            String strJ = com.facebook.v.r.g.f.j(view);
                            if (!strJ.isEmpty() && strJ.length() <= 300) {
                                f.c(view, viewC, activity.getLocalClassName());
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private e(Activity activity) {
        this.f4228f = new WeakReference<>(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View c() {
        Window window;
        Activity activity = this.f4228f.get();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootView();
    }

    private void d() {
        a aVar = new a();
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar.run();
        } else {
            this.g.post(aVar);
        }
    }

    private void e() {
        View viewC;
        if (this.h.getAndSet(true) || (viewC = c()) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = viewC.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            d();
        }
    }

    static void f(Activity activity) {
        int iHashCode = activity.hashCode();
        Map<Integer, e> map = i;
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        e eVar = new e(activity);
        map.put(Integer.valueOf(iHashCode), eVar);
        eVar.e();
    }

    private void g() {
        View viewC;
        if (this.h.getAndSet(false) && (viewC = c()) != null) {
            ViewTreeObserver viewTreeObserver = viewC.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                if (Build.VERSION.SDK_INT < 16) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                } else {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        }
    }

    static void h(Activity activity) {
        int iHashCode = activity.hashCode();
        Map<Integer, e> map = i;
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            e eVar = map.get(Integer.valueOf(iHashCode));
            map.remove(Integer.valueOf(iHashCode));
            eVar.g();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        d();
    }
}
