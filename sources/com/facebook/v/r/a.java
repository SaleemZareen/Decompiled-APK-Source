package com.facebook.v.r;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.h;
import com.facebook.v.g;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: CodelessLoggingEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: com.facebook.v.r.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CodelessLoggingEventListener.java */
    static class RunnableC0151a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4096f;
        final /* synthetic */ Bundle g;

        RunnableC0151a(String str, Bundle bundle) {
            this.f4096f = str;
            this.g = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.h(h.e()).g(this.f4096f, this.g);
        }
    }

    /* JADX INFO: compiled from: CodelessLoggingEventListener.java */
    public static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.facebook.v.r.g.a f4097f;
        private WeakReference<View> g;
        private WeakReference<View> h;
        private View.OnClickListener i;
        private boolean j;

        /* synthetic */ b(com.facebook.v.r.g.a aVar, View view, View view2, RunnableC0151a runnableC0151a) {
            this(aVar, view, view2);
        }

        public boolean a() {
            return this.j;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.i;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            if (this.h.get() == null || this.g.get() == null) {
                return;
            }
            a.d(this.f4097f, this.h.get(), this.g.get());
        }

        private b(com.facebook.v.r.g.a aVar, View view, View view2) {
            this.j = false;
            if (aVar == null || view == null || view2 == null) {
                return;
            }
            this.i = com.facebook.v.r.g.f.f(view2);
            this.f4097f = aVar;
            this.g = new WeakReference<>(view2);
            this.h = new WeakReference<>(view);
            this.j = true;
        }
    }

    /* JADX INFO: compiled from: CodelessLoggingEventListener.java */
    public static class c implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.facebook.v.r.g.a f4098f;
        private WeakReference<AdapterView> g;
        private WeakReference<View> h;
        private AdapterView.OnItemClickListener i;
        private boolean j;

        /* synthetic */ c(com.facebook.v.r.g.a aVar, View view, AdapterView adapterView, RunnableC0151a runnableC0151a) {
            this(aVar, view, adapterView);
        }

        public boolean a() {
            return this.j;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AdapterView.OnItemClickListener onItemClickListener = this.i;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
            if (this.h.get() == null || this.g.get() == null) {
                return;
            }
            a.d(this.f4098f, this.h.get(), this.g.get());
        }

        private c(com.facebook.v.r.g.a aVar, View view, AdapterView adapterView) {
            this.j = false;
            if (aVar == null || view == null || adapterView == null) {
                return;
            }
            this.i = adapterView.getOnItemClickListener();
            this.f4098f = aVar;
            this.g = new WeakReference<>(adapterView);
            this.h = new WeakReference<>(view);
            this.j = true;
        }
    }

    public static b b(com.facebook.v.r.g.a aVar, View view, View view2) {
        return new b(aVar, view, view2, null);
    }

    public static c c(com.facebook.v.r.g.a aVar, View view, AdapterView adapterView) {
        return new c(aVar, view, adapterView, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(com.facebook.v.r.g.a aVar, View view, View view2) {
        String strB = aVar.b();
        Bundle bundleF = com.facebook.v.r.c.f(aVar, view, view2);
        if (bundleF.containsKey("_valueToSum")) {
            bundleF.putDouble("_valueToSum", com.facebook.v.t.b.f(bundleF.getString("_valueToSum")));
        }
        bundleF.putString("_is_fb_codeless", "1");
        h.m().execute(new RunnableC0151a(strB, bundleF));
    }
}
