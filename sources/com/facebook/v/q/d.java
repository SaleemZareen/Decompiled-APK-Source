package com.facebook.v.q;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import com.facebook.v.m;
import com.facebook.v.r.g.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MetadataViewObserver.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements ViewTreeObserver.OnGlobalFocusChangeListener {
    private static final Map<Integer, d> j = new HashMap();
    private WeakReference<Activity> h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<String> f4094f = new HashSet();
    private final Handler g = new Handler(Looper.getMainLooper());
    private AtomicBoolean i = new AtomicBoolean(false);

    /* JADX INFO: compiled from: MetadataViewObserver.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f4095f;

        a(View view) {
            this.f4095f = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f4095f;
            if (view instanceof EditText) {
                d.this.d(view);
            }
        }
    }

    private d(Activity activity) {
        this.h = new WeakReference<>(activity);
    }

    private View b() {
        Window window;
        Activity activity = this.h.get();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootView();
    }

    private void c(View view) {
        e(new a(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        String strTrim = ((EditText) view).getText().toString().trim();
        if (strTrim.isEmpty() || this.f4094f.contains(strTrim) || strTrim.length() > 100) {
            return;
        }
        this.f4094f.add(strTrim);
        HashMap map = new HashMap();
        List<String> listA = null;
        ArrayList arrayList = null;
        for (c cVar : c.d()) {
            if (b.e(strTrim, cVar.e())) {
                if (listA == null) {
                    listA = b.a(view);
                }
                if (b.d(listA, cVar.b())) {
                    map.put(cVar.c(), strTrim);
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        ViewGroup viewGroupI = f.i(view);
                        if (viewGroupI != null) {
                            for (View view2 : f.b(viewGroupI)) {
                                if (view != view2) {
                                    arrayList.addAll(b.b(view2));
                                }
                            }
                        }
                    }
                    if (b.d(arrayList, cVar.b())) {
                        map.put(cVar.c(), strTrim);
                    }
                }
            }
        }
        m.m(map);
    }

    private void e(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.g.post(runnable);
        }
    }

    private void f() {
        View viewB;
        if (this.i.getAndSet(true) || (viewB = b()) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalFocusChangeListener(this);
        }
    }

    static void g(Activity activity) {
        d dVar;
        int iHashCode = activity.hashCode();
        Map<Integer, d> map = j;
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            dVar = map.get(Integer.valueOf(iHashCode));
        } else {
            dVar = new d(activity);
            map.put(Integer.valueOf(activity.hashCode()), dVar);
        }
        dVar.f();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (view != null) {
            c(view);
        }
        if (view2 != null) {
            c(view2);
        }
    }
}
